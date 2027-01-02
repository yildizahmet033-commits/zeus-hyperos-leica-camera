# Xiaomi 12 Pro (zeus) için HyperOS Leica Kamera

> **ROM'unda ya da modülünde kullanıyorsan** **Ahmet033** adını ve bu deponun bağlantısını yaz:
> https://github.com/yildizahmet033-commits/zeus-hyperos-leica-camera
> Bu, burada yapılan yamalar, betikler ve cihaz uyarlaması içindir. Kamera uygulamasının kendisi Xiaomi'nindir.

Leica stilleriyle HyperOS Kamera 6.7, zeus'ta AOSP tabanlı Android 17 ROM'larda çalışacak şekilde
yamalandı. Root modülü olarak, ya da kamerayı içinde getiren ROM'lar için düz APK olarak gelir.

## Çalışanlar

Leica Authentic / Vibrant stilleri ve filtreleri, Leica filigranı, 0.6x geniş açı, 2x / 5x tele,
60x'e kadar yakınlaştırma, 1080p 60 fps, portre (ön ve arka), güzelleştirme, Ultra HD 50 MP,
gece modu, pro mod, video bokeh, film efektleri, Monet renkleri (varsayılan kapalı).

## Kurulum

[Sürümler](../../releases) sayfasından:

- **Modül** (`zeus-hyperos-leica-camera-aosp-*.zip`): KernelSU / BakaSU'lu AOSP ROM'lar için.
  Varsa önce cupid Leica modülünü kaldır, root yöneticisinden kur, yeniden başlat.
- **APK**: yalnız bu kamerayı içinde getiren ROM'lar ya da stok HyperOS için. Kamera kütüphaneleri
  olmayan ROM'da açılmaz.

Kaldırmak için modülü sil ve yeniden başlat.

## Bilinen sorunlar

- Güzelleştirme önizlemede görünmez, fotoğrafa uygulanır.
- Video filtreleri ve ön video güzelleştirme çalışmaz.
- Arka video bokeh biraz takılıyor gibi görünebilir.
- Filigran yalnız arka kamera fotoğraflarına eklenir.

Evolution X + BakaSU, SELinux enforcing ile denendi. Magisk ve APatch denenmedi.

Emeği geçenler ve teknik ayrıntılar için [README.md](README.md).
