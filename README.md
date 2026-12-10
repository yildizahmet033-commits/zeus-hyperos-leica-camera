# HyperOS Leica Camera for Xiaomi 12 Pro (zeus)

**[English](#english) · [Türkçe](#türkçe)**

HyperOS Camera 6.7 (v2.0 and later; v1.x used 6.2) with Leica looks, patched to work on **AOSP-based Android 17 ROMs** for the **Xiaomi 12 Pro (zeus)**, packaged as a root module.

by **Ahmet033**

---

## English

### Features

| Feature | Status |
|---|---|
| Leica Authentic style (Photo, Pro) and Leica Portrait style, processed on the GPU | ✅ (new in v1.1) |
| Leica Vibrant and Leica filters (VIV / NAT / BW) | ✅ |
| Leica watermark with focal length, aperture, shutter speed and ISO (rear cameras) | ✅ (new in v1.1) |
| Photo and video (picture + sound) | ✅ |
| 0.6x ultra-wide (photo and video) | ✅ |
| 2x / 5x telephoto switching | ✅ |
| Up to 60x zoom | ✅ |
| 1080p 60 FPS video | ✅ |
| Portrait (bokeh), front and rear | ✅ (1x / 3.2x and front portrait fixed in v2.0) |
| Beautify (Smooth / Slender / Big eyes) | ✅ * |
| Ultra HD (50 MP), bright and low light | ✅ (fixed in v1.2) |
| Video bokeh: rear 720p30, front 1080p30 | ✅ (rear fixed in v1.2) |
| Monet (wallpaper) colors, off by default | ✅ (new in v1.3) |
| Turkish and English (Chinese as in the original) | ✅ (new in v1.3) |
| Pro mode | ✅ (zoom buttons fixed in v2.1) |
| Night mode photos (single normal capture, no multi-frame SuperNight) | ✅ (fixed in v1.5) |
| Video recording from other apps (camera intent) | ✅ (fixed in v2.0) |

\* The beautify effect is not visible in the live preview, but it is applied to the captured photo.

### Screenshots

| <img src="screenshots/01-ayarlar-foto-en.jpg" width="200"> | <img src="screenshots/02-genel-monet-en.jpg" width="200"> | <img src="screenshots/03-genel-monet-tr.jpg" width="200"> | <img src="screenshots/04-odak-uzakligi-tr.jpg" width="200"> |
| --- | --- | --- | --- |
| Settings (English) | Monet switch | Turkish UI | 24 / 28 / 35 mm |
| <img src="screenshots/05-hizli-menu-tr.jpg" width="200"> | <img src="screenshots/06-modlar-tr.jpg" width="200"> |
| Quick menu | More modes |

### What's new in v2.2

- **Front camera 9:16 and Wide** no longer fail to open the camera. The app asked for a 3264x1836 stream that the zeus HAL does not offer; it now uses the closest supported size (3200x1800).

Checked on the phone with v2.2 (EvolutionX 17, 6.6 kernel): front camera 3:4, 9:16, Full and Wide, rear camera 3:4, 9:16 and Full, closing and reopening the app in front 9:16. The APK was tested as an update over the camera built into the ROM; the module zip itself was not flashed.

### What's new in v2.1

- **Flash in Portrait mode** (rear camera). It is in the top menu (down arrow). The zeus HAL reports no portrait flash, so the app hid it.
- **Pro mode zoom buttons fixed** in 50MP and 12.5MP. After 5x, the 1x label moved onto the 5x button and 5x stopped working. Reported by MICKY.
- **Launcher icon** is now a proper adaptive icon (no square inside a white circle).

### What's new in v2.0

- **Based on HyperOS Camera 6.7** (MICKY's zeus port, `6.7.000500.0`), with all v1.x fixes moved over and checked again on the phone.
- **Leica Authentic works again** on 6.7 (the GPU Leica renderer is enabled for zeus).
- **Portrait 1x / 3.2x were swapped** (1x showed the tele view). Fixed.
- **Front portrait** no longer hangs and is saved at full resolution with a blurred background.
- **Video from other apps** (apps that ask the camera to record a video) no longer fails to open the camera.
- **Night mode**, **0 mm focal length**, the **zoom button cycle** (0.65x→0.8x, 1x→1.2x→1.5x, 3.2x→2.6x, 5x→10x→20x), **Ultra HD in low light**, **rear video bokeh 720p30** and **Fastshot removal** were fixed again for 6.7.
- **Monet colors** switch is back (Settings > General, off by default).

Checked on the phone with v2.0: photo and filters, 0.6x / 2x / 3.2x / 5x, 1080p 60 FPS video, Ultra HD (also 0.6x and switching to 5x), portrait front and rear, beautify on photos, rear and front video bokeh, Night, Monet, 10 minutes of 1080p 60 FPS recording without the camera closing.

**Known issues:** beautify is not visible in the live preview (the zeus HAL does not run its realtime beauty pipeline; the photo is fine); video filters and front video beauty still do not work (same as 6.2); rear video bokeh repeats about 9% of the frames, so it can look a little choppy (6.2 was worse); "Display parameters (photo)" became "Pro mode settings" in 6.7 and Xiaomi removed focus peaking and exposure feedback from it.

### What's new in v1.5

- **Night mode photos no longer close the camera** ("Can't connect to the camera"). The zeus HAL has no SuperNight processing, so Night now takes a normal photo. Expect about the same result as Photo mode. Tested with the rear cameras; the front camera was not tested in Night.

### What's new in v1.4

- The zoom bubble and the photo info now show the same focal length (0.6x 16 mm, 3.2x 77 mm, 5x 120 mm, 10x 240 mm, 20x 480 mm). Reported by MICKY.

**Known issues:** video filters are not applied (the HAL ignores the filter ids of this camera version); front video beauty, Ultra HD at 0.6x; at 0.8x the bubble shows 21 mm instead of 19 mm.

### What's new in v1.3

- **Focal lengths are no longer 0 mm.** The zeus HAL does not report them, so the 1x button showed "0 mm" and the default focal length list started with 0mm. The lens value is used instead (14 / 24 / 47 mm, front 25). The list is now 24 / 28 / 35 mm. The 1x button shows 29 / 36 mm instead of 28 / 35, because the app rounds the zoom to 1.2x / 1.5x.
- **Dynamic colors (Monet)** switch in Settings > General, made by Joshaby. Off by default here, so the Leica red stays.
- **Turkish.** The camera follows the phone language: Turkish on Turkish phones, otherwise English (Chinese stays). About 1600 strings are Xiaomi's own Turkish from older cameras, the rest was translated for this module. A few names and formatted texts stay English.

### What's new in v1.2

- **Ultra HD photos are no longer green and tiled in low light.** This was our own bug: the v1.0 / v1.1 portrait fix always used the 8192x6144 stream, also when the HAL delivers a 4096x3072 (binned) frame. Sorry about that. Portrait still works.
- **Rear video bokeh no longer crashes the camera service.** The HAL node only has room for 1280x720, but the app raised the quality to 1080p30. Rear bokeh now records at 720p30; front bokeh keeps 1080p30.
- **Fastshot was removed** (mode and settings entry). The mode cannot open the camera, and the entry crashed the app because it opens a HyperOS-only Settings page.

### What's new in v1.1

- **Leica Authentic is now really applied.** In v1.0 the Authentic button was there, but on zeus the style had no effect: Authentic and Vibrant photos of the same scene measured the same. Sorry about that. The camera now uses its own GPU Leica renderer (color table + vignette) in Photo, Pro and Portrait (Leica Portrait).
- **The watermark is no longer missing the exposure line.** The zeus HAL does not report a 35 mm focal length, so the whole line stayed empty. It is now calculated from the lens and the zoom: 0.6x = 16 mm, 1x = 24 mm, 2x = 48 mm, 5x = 120 mm, 60x = 1440 mm. The same value is written to EXIF when the watermark is on.
- The installer stops on ROMs that already have this camera built in (`system/priv-app/LeicaMiuiCamera`).

### Tested on

- Xiaomi 12 Pro (zeus)
- Evolution X 12.4, Android 17 (vendor OS3.0.4.0.VLBMIXM)
- BakaSU (KernelSU based) root, SELinux enforcing

Magisk and APatch were **not** tested. Other AOSP-based Android 17 ROMs with the same zeus vendor should work but were not tested.

### Install

There are two files in [Releases](../../releases). Use **one** of them:

| File | Who should use it | How |
|---|---|---|
| `zeus-hyperos-leica-camera-aosp-v2.2.zip` (module) | **Most users.** AOSP-based ROMs (EvolutionX, crDroid, Axion, ...) with root (KernelSU / BakaSU). Brings the camera **and** the libraries it needs. | See below |
| `HyperOS-Leica-Camera-6.7-zeus-v2.2.apk` (APK only) | ROMs that **already have this camera built in** (from v2.0 or later, signed with the same key), or users updating a ROM's camera. No root needed. | Install it like a normal app (or `adb install -r`). It updates the camera; settings are kept. |
| `HyperOS-Leica-Camera-6.7-zeus-v2.2.apk` (APK only) | **Stock HyperOS ROM** (reported working by a user on stock HyperOS 3, Android 15). No root, no module needed: the camera libraries are already in the ROM. | Install it like a normal app. If it fails with a signature error, remove the old camera update first. |

**Module:**

1. If you have the Xiaomi 12 (cupid) Leica module (`cupid-miuicamera`) installed, **remove it first** and reboot.
2. Download `zeus-hyperos-leica-camera-aosp-v2.2.zip`.
3. Install it from your root manager (KernelSU / BakaSU). If v2.0 or v2.1 is installed, just install v2.2 over it (or use the update button in the root manager).
4. Reboot.

The installer clears Android's package cache automatically, which is needed for the system to pick up the new camera. The first launch resets the camera app's own settings once (the app signature changes). Photos and videos are not affected.

**APK only:** do **not** use it on a ROM without the camera libraries (a plain AOSP ROM); the camera will not open there. If the install fails with a signature error, your ROM's camera is signed with another key: use the module instead.

### Uninstall

Remove the module from your root manager and reboot. The package cache is cleared automatically, and the ROM's own camera comes back.

### Known limitations

- The beautify effect is not visible in the live preview, but it is applied to the captured photo.
- Front portrait photos are saved without the extra raw data the HyperOS gallery uses for editing the blur later.
- The camera app puts the watermark on rear camera photos only.
- Leica Authentic has separate color tables for food, people, night, plants and sunrise / sunset. Only the general and plants tables were seen working in tests; the others were not triggered.
- The module zip of v2.0 was not flashed as is: its camera APK was tested on zeus as an update over the camera built into the ROM, and its install and mount scripts are the same as v1.3.
- Not tested yet: Slow motion, Time-lapse, Long exposure, Panorama, Supermoon, Short film, Movie effects, Clone, AI watermark.
- v2.0 is made for MICKY's HyperOS Camera 6.7 zeus port only (sha256 starts with `cf7b56e3`); v1.x for HyperOS Camera `1+6.2.000360.1` only.

### What was wrong and how it was fixed

The HyperOS camera expects a HyperOS ROM. On AOSP it ran with several features silently disabled:

1. **Missing HyperOS framework classes** (`AudioParaManger`, `MiuiSettings`, `HapticFeedbackUtil`, ...): video mode froze. Small stub classes were added (`patcher/stubs`).
2. **Vendor tags were never discovered.** On non-HyperOS ROMs the camera only reads `getAvailableCaptureRequestKeys()` instead of all vendor keys, so bokeh, 1080p 60 FPS, beautify ratios, smooth lens transition, MFNR and more were never sent to the camera HAL. The camera now always uses `getAllVendorKeys()`.
3. **Zoom used crop regions instead of `zoomRatio`.** With crop regions you cannot go below 1x (the crop becomes negative and the framework turns it into 1.0), so 0.6x stayed on the main lens. The camera now sends `CONTROL_ZOOM_RATIO` directly, and the zeus zoom list starts at 0.65x, the HAL's minimum.
4. **Wrong beautify type.** The old "3D beauty" tab type is not supported by this camera version on zeus; type `11` (Smooth / Slender / Big eyes) is used instead, and the beautify ratios are sent without the vendor tag check.
5. **Portrait capture hung.** The portrait still-capture path asked for an output stream that the portrait session on zeus does not have, so the capture failed and timed out after 10 seconds. It now uses the existing stream when there is no binning stream (v1.2; v1.0 / v1.1 always used it, which broke Ultra HD).
6. **Leica style never reached the photo.** The zeus HAL has no `com.xiaomi.sessionparams.stylizationType` tag and the app's own GPU style renderer was enabled only for another device. It is now enabled (two one-instruction patches found by Joshaby for the Xiaomi 12).
7. **Empty watermark line.** Without `com.xiaomi.sensor.info.focalLength35mm` the app cleared aperture, shutter speed and ISO as well. `w5.G.c()` now falls back to the lens' 35 mm equivalent multiplied by the zoom ratio ([`patcher/focal35.smali`](patcher/focal35.smali)).

**Up to 60x zoom:** the camera HAL limits digital zoom with `maxDigitalZoom` / `extendedMaxZoomRatio` in `/vendor/etc/camera/camxoverridesettings.txt`. On every boot the module copies the ROM's own file, changes only these two values to 60 and bind-mounts it over the original. Nothing on the vendor partition is changed, and the other camera files stay as they are.

All patches are listed with offsets, original bytes and reasons in [`patcher/patch.py`](patcher/patch.py).

### Build it yourself

**v2.0:** the patches are smali diffs in [`patcher/v2.0`](patcher/v2.0) (`classes`, `classes4`, `classes13`), made against the baksmali output of MICKY's 6.7 zeus port APK (sha256 `cf7b56e327a3801a…`). Apply them, rebuild these three dex files with smali (`--api 29`), put them into the APK, then zipalign and sign it. The steps below are for v1.x.

You need the original APK `Camera 1+6.2.000360.1 com.android.camera.apk` (sha256 `662c76d61f2fbe5fb9c66454ffa7a0b42fcb1b05849657ba3f1f50649415bed3`), Python 3, Java, `zipalign`, `apksigner`, `zip` and smali / baksmali 2.3.x.

```
python3 patcher/patch.py --apk "Camera 1+6.2.000360.1 com.android.camera.apk" \
    --smali smali.jar --baksmali baksmali.jar
```

The module zip is written to `out/`. Without `--key` / `--cert` a throwaway signing key is generated.

### Credits

Thanks to everyone whose work made this possible:

- **Joshabys & joaovti**: the Xiaomi 12 (cupid) MIUI / Leica camera module ([xiaomi-12-MIUI-Leica-Camera-Module](https://github.com/joaovti/xiaomi-12-MIUI-Leica-Camera-Module)). This module's skeleton, install and mount scripts and camera libraries are based on it.
- **Joshaby**: the GPU Leica style patches and the cause of the empty watermark line ([miuicamera-cupid, patches-6.2](https://github.com/Joshabys-Xiaomi-12-Org/android_device_xiaomi_miuicamera-cupid/tree/lineage-24.0-6.6/patches-6.2)). The Monet switch (v1.3).
- **MICKY** (Xiaomi 12 Pro | Port Support): the HyperOS Camera 6.7 port for zeus that v2.0 is based on. Reported the Fastshot and video bokeh crashes and pointed to the code behind both. Reported the 0 mm focal length (v1.3), the bubble/photo mismatch (v1.4) and the v2.0 issues (portrait 1x / 3.2x, video from other apps).
- **Dmitry Chusovitin**: reported the green Ultra HD photos.
- **backslashxx**: [mountify](https://github.com/backslashxx/mountify), the base of the OverlayFS mount logic.
- **EnOt15P (4pda: EnOt.P)**: TurboOS for Xiaomi 12 Pro, used to study the HyperOS camera on zeus.
- **KyoKusanaghi**: the zeus MIUI camera device / vendor repositories, used as the working reference for comparison.
- **Zeus Lover ⚡ (@Uzumakii_naarutoo)**: for sharing the HyperOS Camera 6.2 APK in KyoKusanaghi's Telegram group.
- **TonyC**: the "Mi 12 Pro 60x zoom enable" module, which showed the camx settings behind 60x zoom.
- **JesusFreke**: smali / baksmali.
- **Xiaomi**: HyperOS Camera.

### Disclaimer

HyperOS Camera and the included camera libraries are the property of Xiaomi. This project is not affiliated with Xiaomi. Use at your own risk.

---

## Türkçe

### Özellikler

| Özellik | Durum |
|---|---|
| Leica Authentic stili (Fotoğraf, Pro) ve Leica Portrait stili, GPU üzerinde | ✅ (v1.1 ile yeni) |
| Leica Vibrant ve Leica filtreleri (VIV / NAT / BW) | ✅ |
| Odak uzaklığı, diyafram, süre ve ISO yazan Leica filigranı (arka kameralar) | ✅ (v1.1 ile yeni) |
| Fotoğraf ve video (görüntü + ses) | ✅ |
| 0.6x geniş açı (fotoğraf ve video) | ✅ |
| 2x / 5x tele geçişleri | ✅ |
| 60x'e kadar yakınlaştırma | ✅ |
| 1080p 60 FPS video | ✅ |
| Portre (bokeh), ön ve arka kamera | ✅ (1x / 3.2x ve ön portre v2.0'da düzeldi) |
| Güzelleştirme (Smooth / Slender / Big eyes) | ✅ * |
| Ultra HD (50 MP), bol ve az ışıkta | ✅ (v1.2'de düzeldi) |
| Video bokeh: arka 720p30, ön 1080p30 | ✅ (arka v1.2'de düzeldi) |
| Monet (duvar kâğıdı) renkleri, varsayılan kapalı | ✅ (v1.3'te yeni) |
| Türkçe ve İngilizce (Çince orijinaldeki gibi) | ✅ (v1.3'te yeni) |
| Pro mod | ✅ (yakınlaştırma düğmeleri v2.1'de düzeldi) |
| Gece modu fotoğrafı (tek normal çekim, çok kareli SuperNight yok) | ✅ (v1.5'te düzeldi) |
| Başka uygulamalardan video kaydı | ✅ (v2.0'da düzeldi) |

\* Güzelleştirme etkisi önizlemede görünmez, çekilen fotoğrafa uygulanır.

### Ekran görüntüleri

| <img src="screenshots/01-ayarlar-foto-en.jpg" width="200"> | <img src="screenshots/02-genel-monet-en.jpg" width="200"> | <img src="screenshots/03-genel-monet-tr.jpg" width="200"> | <img src="screenshots/04-odak-uzakligi-tr.jpg" width="200"> |
| --- | --- | --- | --- |
| Ayarlar (İngilizce) | Monet anahtarı | Türkçe arayüz | 24 / 28 / 35 mm |
| <img src="screenshots/05-hizli-menu-tr.jpg" width="200"> | <img src="screenshots/06-modlar-tr.jpg" width="200"> |
| Hızlı menü | Diğer modlar |

### v2.2'de yeni

- **Ön kamerada 9:16 ve Geniş ekran** artık kamerayı açılmaz hâle getirmiyor. Uygulama, zeus HAL'inde olmayan 3264x1836 boyutunu istiyordu; artık desteklenen en yakın boyutu (3200x1800) kullanıyor.

v2.2 ile telefonda denenenler (EvolutionX 17, 6.6 çekirdek): ön kamera 3:4, 9:16, Tam ve Geniş ekran, arka kamera 3:4, 9:16 ve Tam ekran, ön kamera 9:16'dayken uygulamayı kapatıp açma. APK, ROM'a gömülü kameranın üstüne güncelleme olarak denendi; modül zip'i kurulup denenmedi.

### v2.1'de yeni

- **Portre modunda flaş** (arka kamera). Üstteki menüde (aşağı ok). zeus HAL portre flaşı bildirmediği için uygulama gizliyordu.
- **Pro mod yakınlaştırma düğmeleri düzeldi** (50MP ve 12.5MP). 5x'ten sonra 1x yazısı 5x düğmesine geçiyor, 5x çalışmıyordu. MICKY bildirdi.
- **Ana ekran simgesi** artık düzgün uyarlanabilir simge (beyaz daire içinde kare yok).

### v2.0'da yeni

- **HyperOS Kamera 6.7'ye geçildi** (MICKY'nin zeus portu, `6.7.000500.0`); v1.x düzeltmelerinin hepsi taşındı ve telefonda yeniden denendi.
- **Leica Authentic** 6.7'de yeniden çalışıyor (GPU Leica işlemesi zeus için açık).
- **Portrede 1x / 3.2x ters geliyordu** (1x'te tele görüntü). Düzeldi.
- **Ön portre** artık donmuyor; tam çözünürlükte, arka planı bulanık kaydediliyor.
- **Başka uygulamalardan video** (kameradan video isteyen uygulamalar) artık kamerayı açabiliyor.
- **Gece modu**, **0 mm odak**, **zoom düğmesi döngüsü** (0.65x→0.8x, 1x→1.2x→1.5x, 3.2x→2.6x, 5x→10x→20x), **az ışıkta Ultra HD**, **arka video bokeh 720p30** ve **Fastshot'ın kaldırılması** 6.7 için yeniden yapıldı.
- **Monet renkleri** anahtarı geri geldi (Ayarlar > Genel, varsayılan kapalı).

v2.0 ile telefonda denenenler: fotoğraf ve filtreler, 0.6x / 2x / 3.2x / 5x, 1080p 60 FPS video, Ultra HD (0.6x ve 5x'e geçiş dahil), ön ve arka portre, fotoğrafta güzelleştirme, arka ve ön video bokeh, Gece, Monet, kamera kapanmadan 10 dakika 1080p 60 FPS kayıt.

**Bilinen sorunlar:** güzelleştirme önizlemede görünmüyor (zeus kamera katmanı anlık güzelleştirme hattını çalıştırmıyor; fotoğraf düzgün); video filtreleri ve ön video güzelleştirme hâlâ çalışmıyor (6.2'deki gibi); arka video bokeh karelerin yaklaşık %9'unu tekrarlıyor, biraz takılıyor gibi görünebilir (6.2'de daha fazlaydı); "Display parameters (photo)" 6.7'de "Pro mod ayarları" oldu ve Xiaomi odak tepe noktası ile pozlama geri bildirimini buradan kaldırdı.

### v1.5'te yeni

- **Gece modunda fotoğraf çekince kamera artık kapanmıyor** ("Kameraya bağlanılamıyor"). zeus'un kamera katmanında SuperNight işlemesi yok, bu yüzden Gece modu artık normal fotoğraf çekiyor. Sonuç Fotoğraf moduyla aşağı yukarı aynı. Arka kameralarla denendi; ön kamera Gece modunda denenmedi.

### v1.4'te yeni

- Yakınlaştırma balonu ile fotoğraf bilgisi artık aynı odak uzaklığını gösteriyor (0.6x 16 mm, 3.2x 77 mm, 5x 120 mm, 10x 240 mm, 20x 480 mm). MICKY bildirdi.

**Bilinen sorunlar:** video filtreleri uygulanmıyor (kamera katmanı bu sürümün filtre numaralarını tanımıyor); ön video güzelleştirme, Ultra HD 0.6x; 0.8x'te balon 19 yerine 21 mm gösteriyor.

### v1.3'te yeni

- **Odak uzaklığı artık 0 mm görünmüyor.** zeus'un kamera katmanı bunu bildirmiyor; 1x düğmesinde "0 mm", varsayılan odak listesinde 0mm çıkıyordu. Artık lensin değeri kullanılıyor (14 / 24 / 47 mm, ön 25). Liste 24 / 28 / 35 mm oldu. Uygulama yakınlaştırmayı 1.2x / 1.5x'e yuvarladığı için 1x düğmesi 28 / 35 yerine 29 / 36 mm gösteriyor.
- Ayarlar > Genel'de Joshaby'nin **Dinamik renkler (Monet)** anahtarı. Burada varsayılan kapalı, yani Leica kırmızısı duruyor.
- **Türkçe.** Kamera telefonun dilini izler: Türkçe telefonda Türkçe, diğerlerinde İngilizce (Çince duruyor). Yaklaşık 1600 metin Xiaomi'nin eski kameralarındaki resmî Türkçe, kalanı bu modül için çevrildi. Bazı adlar ve biçimli metinler İngilizce kaldı.

### v1.2'de yeni

- **Ultra HD fotoğraflar az ışıkta artık yeşil ve döşenmiş çıkmıyor.** Hata bizdendi: v1.0 / v1.1'deki portre düzeltmesi, kamera katmanı 4096x3072 (birleştirilmiş) kare verdiğinde de hep 8192x6144 akışını kullanıyordu. Bunun için özür dilerim. Portre çalışmaya devam ediyor.
- **Arka video bokeh artık kamera servisini çökertmiyor.** Kamera katmanındaki parçada yalnız 1280x720'lik yer var, uygulama ise kaliteyi 1080p30'a yükseltiyordu. Arka bokeh artık 720p30 kaydediyor; ön bokeh 1080p30'da kalıyor.
- **Fastshot kaldırıldı** (mod ve ayar satırı). Mod kamerayı açamıyor, ayar satırı da yalnız HyperOS'ta olan bir Ayarlar sayfasını açtığı için uygulamayı çökertiyordu.

### v1.1'de yeni

- **Leica Authentic artık gerçekten uygulanıyor.** v1.0'da Authentic düğmesi vardı ama zeus'ta stilin etkisi yoktu: aynı sahnenin Authentic ve Vibrant kareleri ölçümde aynı çıkıyordu. Bunun için özür dilerim. Kamera artık Fotoğraf, Pro ve Portre'de (Leica Portrait) kendi GPU Leica işlemesini (renk tablosu + köşe karartma) kullanıyor.
- **Filigranda çekim bilgisi satırı artık boş kalmıyor.** zeus'un kamera katmanı 35 mm odak uzaklığını bildirmediği için bütün satır boş kalıyordu. Değer artık lense ve yakınlaştırmaya göre hesaplanıyor: 0.6x = 16 mm, 1x = 24 mm, 2x = 48 mm, 5x = 120 mm, 60x = 1440 mm. Filigran açıkken aynı değer EXIF'e de yazılıyor.
- Bu kamerayı zaten içeren ROM'larda (`system/priv-app/LeicaMiuiCamera`) kurulum durur.

### Test edildiği ortam

- Xiaomi 12 Pro (zeus)
- Evolution X 12.4, Android 17 (vendor OS3.0.4.0.VLBMIXM)
- BakaSU (KernelSU tabanlı) root, SELinux Enforcing

Magisk ve APatch ile **denenmedi**. Aynı zeus vendor'ını kullanan diğer AOSP tabanlı Android 17 ROM'larda çalışması beklenir ama denenmedi.

### Kurulum

[Releases](../../releases) bölümünde iki dosya var. **Birini** kullan:

| Dosya | Kim kullanmalı | Nasıl |
|---|---|---|
| `zeus-hyperos-leica-camera-aosp-v2.2.zip` (modül) | **Çoğu kullanıcı.** Root'lu (KernelSU / BakaSU) AOSP tabanlı ROM'lar (EvolutionX, crDroid, Axion, ...). Kamerayı **ve** gereken kütüphaneleri getirir. | Aşağıda |
| `HyperOS-Leica-Camera-6.7-zeus-v2.2.apk` (yalnız APK) | Bu kamera **içinde gömülü gelen** ROM'lar (v2.0 ve sonrası, aynı anahtarla imzalı) ya da ROM kamerasını güncelleyenler. Root gerekmez. | Normal uygulama gibi kur (ya da `adb install -r`). Kamerayı günceller, ayarlar korunur. |
| `HyperOS-Leica-Camera-6.7-zeus-v2.2.apk` (yalnız APK) | **Stok HyperOS ROM** (bir kullanıcı stok HyperOS 3, Android 15'te çalıştığını bildirdi). Root ve modül gerekmez: kamera kütüphaneleri ROM'da zaten var. | Normal uygulama gibi kur. İmza hatası verirse önce eski kamera güncellemesini kaldır. |

**Modül:**

1. Xiaomi 12 (cupid) Leica modülü (`cupid-miuicamera`) kuruluysa **önce onu kaldırıp** yeniden başlat.
2. `zeus-hyperos-leica-camera-aosp-v2.2.zip` dosyasını indir.
3. Root yöneticinden (KernelSU / BakaSU) kur. v2.0 kuruluysa üstüne kurman yeter (ya da root yöneticisindeki güncelle düğmesi).
4. Telefonu yeniden başlat.

Kurulum, sistemin yeni kamerayı görebilmesi için gereken Android paket önbelleği temizliğini kendisi yapar. İlk açılışta kamera uygulamasının kendi ayarları bir kez sıfırlanır (uygulama imzası değiştiği için). Fotoğraf ve videolarına dokunulmaz.

**Yalnız APK:** kamera kütüphaneleri olmayan bir ROM'da (düz AOSP) **kullanma**, kamera açılmaz. İmza hatasıyla kurulmazsa ROM'un kamerası başka anahtarla imzalıdır: modülü kullan.

### Kaldırma

Modülü root yöneticisinden kaldır ve yeniden başlat. Paket önbelleği kendiliğinden temizlenir, ROM'un kendi kamerası geri gelir.

### Bilinen sınırlar

- Güzelleştirme etkisi önizlemede görünmez, çekilen fotoğrafa uygulanır.
- Ön portre fotoğrafları, HyperOS galerisinin bulanıklığı sonradan düzenlemek için kullandığı ek ham veri olmadan kaydediliyor.
- Kamera uygulaması filigranı yalnız arka kamera fotoğraflarına ekliyor.
- Leica Authentic'in yemek, insan, gece, bitki ve gün doğumu / batımı için ayrı renk tabloları var. Testlerde yalnız genel ve bitki tablolarının çalıştığı görüldü, diğerleri tetiklenmedi.
- v2.0 modül zip'i olduğu hâliyle kurulup denenmedi: kamera APK'sı zeus'ta, ROM'a gömülü kameranın üstüne güncelleme olarak denendi; kurulum ve bağlama betikleri v1.3 ile aynı.
- Henüz denenmeyenler: Slow motion, Time-lapse, Long exposure, Panorama, Supermoon, Short film, Movie effects, Clone, AI watermark.
- v2.0 yalnız MICKY'nin HyperOS Kamera 6.7 zeus portu için (sha256 başı `cf7b56e3`); v1.x yalnız HyperOS Kamera `1+6.2.000360.1` için.

### Sorun neydi, nasıl düzeldi

HyperOS kamerası bir HyperOS ROM'u bekliyor. AOSP'de birçok özelliği sessizce kapalı çalışıyordu:

1. **Eksik HyperOS çerçeve sınıfları** (`AudioParaManger`, `MiuiSettings`, `HapticFeedbackUtil`…): video modu donuyordu. Küçük taklit sınıflar eklendi (`patcher/stubs`).
2. **Xiaomi etiketleri hiç sorgulanmıyordu.** HyperOS olmayan ROM'larda kamera bütün vendor etiketleri yerine sadece `getAvailableCaptureRequestKeys()` listesine bakıyor. Bu yüzden bokeh, 1080p 60 FPS, güzelleştirme oranları, yumuşak lens geçişi, MFNR ve daha fazlası kamera katmanına hiç gönderilmiyordu. Kamera artık her zaman `getAllVendorKeys()` kullanıyor.
3. **Yakınlaştırma `zoomRatio` yerine kırpma alanıyla yapılıyordu.** Kırpmayla 1x'in altına inilemiyor: kırpma alanı negatif oluyor, Android de bunu 1.0'a çeviriyor. 0.6x bu yüzden ana lenste kalıyordu. Kamera artık doğrudan `CONTROL_ZOOM_RATIO` gönderiyor, zeus yakınlaştırma listesi de kamera katmanının alt sınırı olan 0.65x'ten başlıyor.
4. **Yanlış güzelleştirme türü.** Eski "3D güzelleştirme" türü bu kamera sürümünde zeus için desteklenmiyor. Yerine tür `11` (Smooth / Slender / Big eyes) kullanılıyor, güzelleştirme oranları da etiket kontrolü olmadan gönderiliyor.
5. **Portre çekimi donuyordu.** Portre fotoğraf çekimi, zeus'taki portre oturumunda bulunmayan bir akışı istiyordu. Çekim başarısız olup 10 saniye sonra zaman aşımına uğruyordu. Artık birleştirme akışı yoksa var olan akışı kullanıyor (v1.2; v1.0 / v1.1 hep onu kullanıyordu ve Ultra HD'yi bozuyordu).
6. **Leica stili fotoğrafa hiç ulaşmıyordu.** zeus'un kamera katmanında `com.xiaomi.sessionparams.stylizationType` etiketi yok, uygulamanın kendi GPU stil işlemesi de yalnız başka bir cihaz için açıktı. Artık açık (Joshaby'nin Xiaomi 12 için bulduğu iki tek komutluk yama).
7. **Boş filigran satırı.** `com.xiaomi.sensor.info.focalLength35mm` olmayınca uygulama diyaframı, süreyi ve ISO'yu da siliyordu. `w5.G.c()` artık lensin 35 mm karşılığını yakınlaştırmayla çarpıyor ([`patcher/focal35.smali`](patcher/focal35.smali)).

**60x'e kadar yakınlaştırma:** Kamera katmanı dijital yakınlaştırmayı `/vendor/etc/camera/camxoverridesettings.txt` içindeki `maxDigitalZoom` / `extendedMaxZoomRatio` ile sınırlıyor. Modül her açılışta ROM'un kendi dosyasını kopyalıyor, sadece bu iki değeri 60 yapıyor ve orijinalin üstüne bağlıyor. Vendor bölümünde hiçbir şey değişmiyor, diğer kamera dosyaları olduğu gibi kalıyor.

Bütün yamalar konumları, orijinal baytları ve gerekçeleriyle [`patcher/patch.py`](patcher/patch.py) içinde.

### Kendin derle

**v2.0:** yamalar [`patcher/v2.0`](patcher/v2.0) içinde smali farkları olarak duruyor (`classes`, `classes4`, `classes13`); MICKY'nin 6.7 zeus port APK'sının (sha256 `cf7b56e327a3801a…`) baksmali çıktısına göre hazırlandı. Uygula, bu üç dex'i smali ile (`--api 29`) yeniden derle, APK'ya koy, zipalign yap ve imzala. Aşağıdaki adımlar v1.x içindir.

Orijinal APK `Camera 1+6.2.000360.1 com.android.camera.apk` (sha256 `662c76d61f2fbe5fb9c66454ffa7a0b42fcb1b05849657ba3f1f50649415bed3`), Python 3, Java, `zipalign`, `apksigner`, `zip` ve smali / baksmali 2.3.x gerekir.

```
python3 patcher/patch.py --apk "Camera 1+6.2.000360.1 com.android.camera.apk" \
    --smali smali.jar --baksmali baksmali.jar
```

Modül zip'i `out/` klasörüne yazılır. `--key` / `--cert` verilmezse geçici bir imza anahtarı üretilir.

### Teşekkürler

Bu çalışmayı mümkün kılan herkese teşekkürler:

- **Joshabys & joaovti**: Xiaomi 12 (cupid) MIUI / Leica kamera modülü ([xiaomi-12-MIUI-Leica-Camera-Module](https://github.com/joaovti/xiaomi-12-MIUI-Leica-Camera-Module)). Bu modülün iskeleti, kurulum ve bağlama betikleri ve kamera kütüphaneleri ona dayanıyor.
- **Joshaby**: GPU Leica stili yamaları ve boş filigran satırının nedeni ([miuicamera-cupid, patches-6.2](https://github.com/Joshabys-Xiaomi-12-Org/android_device_xiaomi_miuicamera-cupid/tree/lineage-24.0-6.6/patches-6.2)). Monet anahtarı (v1.3).
- **MICKY** (Xiaomi 12 Pro | Port Support): v2.0'ın dayandığı zeus HyperOS Kamera 6.7 portu. Fastshot ve video bokeh çökmelerini bildirdi, ikisinin de kodunu gösterdi. 0 mm odak hatasını (v1.3), balon/fotoğraf farkını (v1.4) ve v2.0 sorunlarını (portre 1x / 3.2x, başka uygulamalardan video) bildirdi.
- **Dmitry Chusovitin**: yeşil Ultra HD fotoğraflarını bildirdi.
- **backslashxx**: [mountify](https://github.com/backslashxx/mountify), OverlayFS bağlama mantığının temeli.
- **EnOt15P (4pda: EnOt.P)**: Xiaomi 12 Pro için TurboOS; zeus'ta HyperOS kamerasını incelemek için kullanıldı.
- **KyoKusanaghi**: zeus MIUI kamera device / vendor depoları; karşılaştırma için çalışan referans olarak kullanıldı.
- **Zeus Lover ⚡ (@Uzumakii_naarutoo)**: HyperOS Kamera 6.2 APK'sını KyoKusanaghi'nin Telegram grubunda paylaştığı için.
- **TonyC**: 60x yakınlaştırmanın arkasındaki camx ayarlarını gösteren "Mi 12 Pro 60x zoom enable" modülü.
- **JesusFreke**: smali / baksmali.
- **Xiaomi**: HyperOS Kamera.

### Uyarı

HyperOS Kamera ve modüldeki kamera kütüphaneleri Xiaomi'nin malıdır. Bu proje Xiaomi ile bağlantılı değildir. Kullanım sorumluluğu kullanıcıya aittir.
