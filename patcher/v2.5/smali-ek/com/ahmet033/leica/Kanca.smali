.class public final Lcom/ahmet033/leica/Kanca;
.super Ljava/lang/Object;

# Fotograf modu (163): cekimde diyafram ve suzulme.
.method public static cek(Lcom/android/camera/module/t;)Z
    .registers 2

    invoke-static {}, Lcom/ahmet033/leica/ErkenDokunus;->iptal()V

    const/16 v0, 0xa3
    invoke-static {p0, v0}, Lcom/ahmet033/leica/Kanca;->baslat(Lcom/android/camera/module/t;I)Z
    move-result v0
    return v0
.end method

# Video modu (162): kullanici kaydi durdurunca suzulme.
.method public static video(Lcom/android/camera/module/t;)V
    .registers 2

    const/16 v0, 0xa2
    invoke-static {p0, v0}, Lcom/ahmet033/leica/Kanca;->baslat(Lcom/android/camera/module/t;I)Z
    return-void
.end method

# Yalniz verilen modda: onizleme yuzeyini ve alanini UcanFoto'ya verir.
.method private static baslat(Lcom/android/camera/module/t;I)Z
    .registers 8

    :try_start_0
    invoke-virtual {p0}, Lcom/android/camera/module/t;->getModuleIndex()I
    move-result v0
    if-ne v0, p1, :hayir

    invoke-virtual {p0}, Lcom/android/camera/module/t;->getActivity()Landroidx/fragment/app/m;
    move-result-object v0
    instance-of v1, v0, Lcom/android/camera/a;
    if-eqz v1, :hayir
    check-cast v0, Lcom/android/camera/a;

    iget-object v1, v0, Lcom/android/camera/a;->E0:LH8/h;
    if-eqz v1, :hayir
    invoke-virtual {v1}, LH8/h;->B1()Landroid/view/Surface;
    move-result-object v1
    iget-object v2, v0, Lcom/android/camera/a;->y0:Lv8/e;
    invoke-static {}, Lcom/android/camera/data/data/E;->f()Landroid/graphics/Rect;
    move-result-object v3
    iget-object v4, v0, Lcom/android/camera/a;->z0:Lv8/e;
    const/16 v5, 0xa2
    if-ne p1, v5, :foto
    invoke-static {v0, v1, v2, v4, v3}, Lcom/ahmet033/leica/UcanFoto;->video(Landroid/app/Activity;Landroid/view/Surface;Landroid/view/SurfaceView;Landroid/view/SurfaceView;Landroid/graphics/Rect;)V
    const/4 v0, 0x1
    return v0

    :foto
    invoke-static {v0, v1, v2, v4, v3}, Lcom/ahmet033/leica/UcanFoto;->basla(Landroid/app/Activity;Landroid/view/Surface;Landroid/view/SurfaceView;Landroid/view/SurfaceView;Landroid/graphics/Rect;)Z
    move-result v0
    return v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :hata

    :hata
    move-exception v0
    const-string v1, "UcanFoto"
    const-string v2, "kanca"
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :hayir
    const/4 v0, 0x0
    return v0
.end method

# Acilis ortusu (J0) kalkarken: onizleme yuzeyini Acilis'e verir.
.method public static ac(Lcom/android/camera/a;)V
    .registers 7

    iget-object v0, p0, Lcom/android/camera/a;->J0:Lcom/android/camera/ui/CardImageView;

    :try_start_0
    const/4 v2, 0x0
    iget-object v1, p0, Lcom/android/camera/a;->E0:LH8/h;
    if-eqz v1, :yuzey_yok
    invoke-virtual {v1}, LH8/h;->B1()Landroid/view/Surface;
    move-result-object v2

    :yuzey_yok
    iget-object v3, p0, Lcom/android/camera/a;->y0:Lv8/e;
    iget-object v4, p0, Lcom/android/camera/a;->z0:Lv8/e;
    move-object v1, p0
    invoke-static {v0, v1, v2, v3, v4}, Lcom/ahmet033/leica/Acilis;->kaldir(Landroid/widget/ImageView;Landroid/app/Activity;Landroid/view/Surface;Landroid/view/SurfaceView;Landroid/view/SurfaceView;)V
    return-void
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :hata

    :hata
    move-exception v1
    const-string v2, "UcanFoto"
    const-string v3, "acilis kancasi"
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    invoke-static {v0}, Lcom/ahmet033/leica/Acilis;->gizle(Landroid/widget/ImageView;)V
    return-void
.end method
