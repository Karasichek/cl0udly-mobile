#!/bin/sh
# Minimal bootstrap for cl0udly's Ubuntu (also works on any Ubuntu 22.04+ / 24.04).
# Installs: dash, git, curl, lua5.4, busybox (static) and Node.js LTS from the distro repo.
#
# Node.js: there is no "nodejs-lts" package in Ubuntu — the repo ships the LTS line
# (18.x on 24.04), which is much lighter than NodeSource's current build and needs no
# extra repo or PPA. Pass WITH_NPM=1 if you also want npm.
#
#   sh tools/bootstrap.sh
#   curl -fsSL https://raw.githubusercontent.com/mistqkw/cl0udly-mobile/main/tools/bootstrap.sh | sh
#   WITH_NPM=1 sh tools/bootstrap.sh
#   PKGS="git lua5.4" sh tools/bootstrap.sh      # override the whole list
set -eu

SUDO=""
if [ "$(id -u)" -ne 0 ]; then
  if command -v sudo >/dev/null 2>&1; then
    SUDO="sudo"
  else
    echo "Run as root (or install sudo first)." >&2
    exit 1
  fi
fi

export DEBIAN_FRONTEND=noninteractive
export TZ="${TZ:-Etc/UTC}"

# Termux/Alpine-style names -> Debian/Ubuntu package names.
resolve() {
  case "$1" in
    nodejs-lts|nodejs|node) echo nodejs ;;
    lua54|lua5.4|lua) echo lua5.4 ;;
    busybox) echo busybox-static ;;
    *) echo "$1" ;;
  esac
}

WANT="${PKGS:-dash git nodejs-lts lua54 curl busybox}"
if [ "${WITH_NPM:-0}" = 1 ]; then
  WANT="$WANT npm"
fi

PKGS=""
for w in $WANT; do
  PKGS="$PKGS $(resolve "$w")"
done
# TLS roots, otherwise git/curl over https fail inside a fresh rootfs.
PKGS="$PKGS ca-certificates"

# Inside proot apt cannot drop privileges to the _apt user.
APT="apt-get -o APT::Sandbox::User=root"

echo "==> apt-get update"
$SUDO $APT update -qq

echo "==> installing:$PKGS"
# busybox-static is one self-contained binary; fall back to the normal package if it is unavailable.
if ! $SUDO $APT install -y --no-install-recommends $PKGS; then
  echo "!! retrying with the non-static busybox"
  FALLBACK=""
  for p in $PKGS; do
    if [ "$p" = busybox-static ]; then p=busybox; fi
    FALLBACK="$FALLBACK $p"
  done
  $SUDO $APT install -y --no-install-recommends $FALLBACK
fi

# The package only ships lua5.4; people type `lua`.
if [ -x /usr/bin/lua5.4 ] && ! command -v lua >/dev/null 2>&1; then
  $SUDO mkdir -p /usr/local/bin
  $SUDO ln -sf /usr/bin/lua5.4 /usr/local/bin/lua
fi

echo "==> installed"
ver() { dpkg-query -W -f='${Version}' "$1" 2>/dev/null || true; }
for p in dash git curl lua5.4 nodejs npm busybox-static busybox; do
  v=$(ver "$p")
  if [ -n "$v" ]; then printf '  %-14s %s\n' "$p" "$v"; fi
done

echo "==> check"
{ node --version && lua5.4 -v && busybox | head -n 1; } 2>&1 | sed 's/^/  /' || true
echo "==> done"
