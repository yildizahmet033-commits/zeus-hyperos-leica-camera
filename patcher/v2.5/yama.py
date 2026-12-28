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
# simgenin resmi: ucus varsa inis aninda degisir
p='s/classes/A4/v1.smali'
s=open(p).read(); b=s.index('.method public final v0(LF1/i4;ZIZ)V'); e=s.index('.end method',b); g=s[b:e]
K='    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V\n'
assert g.count(K)==1
g=g.replace(K,'    invoke-static {v6, v7}, Lcom/ahmet033/leica/UcanFoto;->simgeKoy(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V\n')
open(p,'w').write(s[:b]+g+s[e:])
# 3) erken dokunus: hazir olmayan fotografta bekle, yeni dokunusta iptal
C='s/classes/com/android/camera/Camera.smali'
degis(C,'.method public final E5(ZZ)V\n    .registers 20\n','.method public final E5(ZZ)V\n    .registers 20\n\n    invoke-static {}, Lcom/ahmet033/leica/ErkenDokunus;->iptal()V\n')
degis(C,'    const-string/jumbo v0, "startGalleryFromThumb: validateUriFail "\n','    invoke-static/range {p0 .. p2}, Lcom/ahmet033/leica/GaleriKapisi;->bekle(Lcom/android/camera/Camera;ZZ)V\n\n    const-string/jumbo v0, "startGalleryFromThumb: validateUriFail "\n')
degis(C,'.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z\n    .registers 9\n','.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z\n    .registers 9\n\n    invoke-static {p1}, Lcom/ahmet033/leica/ErkenDokunus;->dokunma(Landroid/view/MotionEvent;)V\n')
# 4) galeri: ara ekransiz acma (yalniz fotograf)
G='    const-string v0, "image/*"\n\n    invoke-virtual {v1, v5, v0}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;\n'
degis(C,G,G+'\n    invoke-static {v7, v1}, Lcom/ahmet033/leica/GaleriYolu;->dogrudan(Landroid/content/Context;Landroid/content/Intent;)V\n')
# 5) acilis: bulanik kare yerine kapali diyafram, ilk goruntude acilir
degis(C,'    new-instance v5, LF1/I;\n','    invoke-static {v1}, Lcom/ahmet033/leica/Acilis;->kapak(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;\n\n    move-result-object v1\n\n    invoke-static {v1, v4}, Lcom/ahmet033/leica/Acilis;->donus(Landroid/graphics/Bitmap;I)I\n\n    move-result v4\n\n    new-instance v5, LF1/I;\n')
degis('s/classes/F1/U.smali','    new-instance v3, LF1/I;\n','    invoke-static {p1}, Lcom/ahmet033/leica/Acilis;->kapak(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;\n\n    move-result-object p1\n\n    invoke-static {p1, v1}, Lcom/ahmet033/leica/Acilis;->donus(Landroid/graphics/Bitmap;I)I\n\n    move-result v1\n\n    new-instance v3, LF1/I;\n')
AB='s/classes/com/android/camera/a.smali'
s=open(AB).read(); J='    iget-object v1, v0, Lcom/android/camera/a;->J0:Lcom/android/camera/ui/CardImageView;\n'
b=s.index('.method public final et()V'); e=s.index('.end method',b); g=s[b:e]
g,n=re.subn(re.escape(J)+r'(?:\s*\.line \d+\n|\n)*    const/4 v2, 0x0\n.*?->setImageBitmap\(Landroid/graphics/Bitmap;\)V\n.*?->setVisibility\(I\)V\n',lambda m:J+'\n    invoke-static {v0}, Lcom/ahmet033/leica/Kanca;->ac(Lcom/android/camera/a;)V\n',g,count=1,flags=re.S); assert n==1
s=s[:b]+g+s[e:]
b=s.index('.method public final Es()V'); e=s.index('.end method',b); g=s[b:e]
K='    iget-object v0, p0, Lcom/android/camera/a;->J0:Lcom/android/camera/ui/CardImageView;\n'; assert g.count(K)==1
g=g.replace(K,K+'\n    invoke-static {v0}, Lcom/ahmet033/leica/Acilis;->birak(Landroid/widget/ImageView;)V\n')
open(AB,'w').write(s[:b]+g+s[e:])

# 6) video: kullanici kaydi durdurunca (cikista degil) goruntu galeri simgesine suzulur
VM='s/classes/com/android/camera/module/VideoModule.smali'
s=open(VM).read(); b=s.index('.method public stopVideoRecording(Z)Z'); e=s.index('.end method',b); g=s[b:e]
D='    invoke-direct {p0, v6}, Lcom/android/camera/module/VideoModule;->doStop(Z)V\n'; assert g.count(D)==1
g=g.replace(D,D+'\n    invoke-static {p0}, Lcom/ahmet033/leica/Kanca;->video(Lcom/android/camera/module/t;)V\n')
open(VM,'w').write(s[:b]+g+s[e:])
