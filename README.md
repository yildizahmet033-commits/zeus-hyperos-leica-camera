# HyperOS Leica Camera for Xiaomi 12 Pro (zeus)

> **Using this in your ROM or module?** Credit **Ahmet033** and link to this repository:
> https://github.com/yildizahmet033-commits/zeus-hyperos-leica-camera
> This covers the patches, scripts and device work done here. The camera app itself belongs to Xiaomi.

HyperOS Camera 6.7 with the Leica styles, patched to run on AOSP based Android 17 ROMs on zeus.
Shipped as a root module, or as a plain APK for ROMs that already include it.

[Türkçe](README.tr.md)

<img src="screenshots/01-ayarlar-foto-en.jpg" width="200"> <img src="screenshots/02-genel-monet-en.jpg" width="200">

## What works

Leica Authentic / Vibrant styles and filters, Leica watermark, 0.6x ultra wide, 2x / 5x tele,
up to 60x zoom, 1080p 60 fps, portrait (front and rear), beautify, Ultra HD 50 MP, night mode,
pro mode, video bokeh, film effects, Monet colors (off by default).

## Install

From [Releases](../../releases):

- **Module** (`zeus-hyperos-leica-camera-aosp-*.zip`): for AOSP ROMs with KernelSU / BakaSU.
  Remove the cupid Leica module first if you have it, install from the root manager, reboot.
- **APK**: only for ROMs that already ship this camera, or stock HyperOS. It will not open on a ROM
  without the camera libraries.

To uninstall, remove the module and reboot.

## Known issues

- Beautify is not shown in the live preview, but it is applied to the photo.
- Video filters and front video beauty do not work.
- Rear video bokeh can look slightly choppy.
- The watermark is only added to rear camera photos.

Tested on Evolution X with BakaSU, SELinux enforcing. Magisk and APatch were not tested.

## How it works

The camera expects HyperOS, so on AOSP it needs a few fixes: stub framework classes, reading all
vendor tags, `zoomRatio` instead of crop regions, the supported beautify type, the portrait capture
stream, the GPU Leica renderer and a focal length fallback for the watermark. The module also raises
the camx digital zoom limit to 60x with a bind mount. The patches are in [`patcher`](patcher).

## Credits

Joshabys and joaovti (cupid Leica module, the base of this one), Joshaby (GPU style and watermark
patches), MICKY (the 6.7 zeus port and testing), backslashxx (mountify), KyoKusanaghi, EnOt15P,
TonyC, Dmitry Chusovitin, Zeus Lover, JesusFreke (smali).

HyperOS Camera and its libraries belong to Xiaomi. Not affiliated with Xiaomi. Use at your own risk.
