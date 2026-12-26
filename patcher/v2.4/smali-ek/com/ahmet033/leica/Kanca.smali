.class public final Lcom/ahmet033/leica/Kanca;
.super Ljava/lang/Object;

# Yalniz Fotograf modu (163): onizleme yuzeyini ve alanini UcanFoto'ya verir.
.method public static cek(Lcom/android/camera/module/t;)Z
    .registers 7

    invoke-static {}, Lcom/ahmet033/leica/ErkenDokunus;->iptal()V

    :try_start_0
    invoke-virtual {p0}, Lcom/android/camera/module/t;->getModuleIndex()I
    move-result v0
    const/16 v1, 0xa3
    if-ne v0, v1, :hayir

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
