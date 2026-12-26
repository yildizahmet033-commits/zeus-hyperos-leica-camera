v2.4 on top of v2.3 (comments in the sources are Turkish):

- UcanFoto.java, Kanca.smali: flying photo animation in Photo mode.
- Diyafram.java: shutter blades that close and open before the flight. The frames in assets/diyafram are drawn by diyafram-ciz.py (needs numpy and Pillow) and go into the APK as they are.
- ErkenDokunus.java, GaleriKapisi.smali: a tap on the gallery icon while the photo is still being saved waits and opens it when it is ready.
- GaleriYolu.java: opens the default gallery's REVIEW activity directly when it has one.
- yama.py: smali hooks in classes.dex and classes11.dex. The Java code is compiled into classes12.dex.
- manifest.py, axml.py: add a VIEW image/* entry to <queries> so the camera can see the default gallery.
