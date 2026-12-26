import re
def degis(p, eski, yeni):
    s=open(p).read(); assert s.count(eski)==1,(p,s.count(eski)); open(p,'w').write(s.replace(eski,yeni))
# 1) cekim ani
p='s/classes11/com/xiaomi/camera/module/PhotoBase.smali'
s=open(p).read(); b=s.index('.method public final animateCapture(I)V'); e=s.index('.end method',b); g=s[b:e]
m=re.search(r'    goto (:goto_\w+)\n\n(?:    \.line \d+\n)?    (:cond_\w+)\n',g); assert m
g=g[:m.end()]+f'''    invoke-static {{p0}}, Lcom/ahmet033/leica/Kanca;->cek(Lcom/android/camera/module/t;)Z

    move-result v2

    if-nez v2, {m.group(1)}

'''+g[m.end():]
open(p,'w').write(s[:b]+g+s[e:])
# 2) galeri simgesi guncellemesi
degis('s/classes/A4/v1.smali','.method public final v0(LF1/i4;ZIZ)V\n    .registers 14\n','''.method public final v0(LF1/i4;ZIZ)V
    .registers 14

    invoke-static {p1, p2}, Lcom/ahmet033/leica/UcanFoto;->guncelle(Ljava/lang/Object;Z)Z

    move-result p2
''')
# 3) erken dokunus: hazir olmayan fotografta bekle, yeni dokunusta iptal
C='s/classes/com/android/camera/Camera.smali'
degis(C,'.method public final E5(ZZ)V\n    .registers 20\n','.method public final E5(ZZ)V\n    .registers 20\n\n    invoke-static {}, Lcom/ahmet033/leica/ErkenDokunus;->iptal()V\n')
degis(C,'    const-string/jumbo v0, "startGalleryFromThumb: validateUriFail "\n','    invoke-static/range {p0 .. p2}, Lcom/ahmet033/leica/GaleriKapisi;->bekle(Lcom/android/camera/Camera;ZZ)V\n\n    const-string/jumbo v0, "startGalleryFromThumb: validateUriFail "\n')
degis(C,'.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z\n    .registers 9\n','.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z\n    .registers 9\n\n    invoke-static {p1}, Lcom/ahmet033/leica/ErkenDokunus;->dokunma(Landroid/view/MotionEvent;)V\n')
# 4) galeri: ara ekransiz acma (yalniz fotograf)
G='    const-string v0, "image/*"\n\n    invoke-virtual {v1, v5, v0}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;\n'
degis(C,G,G+'\n    invoke-static {v7, v1}, Lcom/ahmet033/leica/GaleriYolu;->dogrudan(Landroid/content/Context;Landroid/content/Intent;)V\n')
