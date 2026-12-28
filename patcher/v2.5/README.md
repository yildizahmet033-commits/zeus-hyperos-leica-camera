v2.5 on top of v2.3, replaces the v2.4 patches (comments in the sources are Turkish):

- Acilis.java, Kanca.smali: closed shutter blades instead of the blurred frame while the camera opens. They open with the first preview frame.
- Diyafram.java: shutter blades for the shot. The frames in assets/diyafram are redrawn by diyafram-ciz.py (needs numpy and Pillow) and go into the APK as they are.
- UcanFoto.java, Kanca.smali: flying photo in Photo mode and flying last frame in Video mode. The target is the centre of the rotated gallery icon, and the icon changes when the photo lands.
- ErkenDokunus.java, GaleriKapisi.smali: a tap on the gallery icon while the photo is still being saved waits and opens it when it is ready.
- GaleriYolu.java: opens the default gallery's REVIEW activity directly when it has one.
- yama.py: smali hooks in classes.dex and classes11.dex. The Java code is compiled into classes12.dex.
- manifest.py, axml.py: add a VIEW image/* entry to <queries> so the camera can see the default gallery.
