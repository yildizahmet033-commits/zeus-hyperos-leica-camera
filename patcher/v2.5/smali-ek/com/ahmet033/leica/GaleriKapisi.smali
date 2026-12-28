.class public final Lcom/ahmet033/leica/GaleriKapisi;
.super Ljava/lang/Object;
.implements Lcom/ahmet033/leica/ErkenDokunus$Kapi;

# Kameranin kendi galeri acma cagrisini (Camera.E5) ayni degerlerle yineler.
.field private final a:Lcom/android/camera/Camera;
.field private final b:Z
.field private final c:Z

.method private constructor <init>(Lcom/android/camera/Camera;ZZ)V
    .registers 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V
    iput-object p1, p0, Lcom/ahmet033/leica/GaleriKapisi;->a:Lcom/android/camera/Camera;
    iput-boolean p2, p0, Lcom/ahmet033/leica/GaleriKapisi;->b:Z
    iput-boolean p3, p0, Lcom/ahmet033/leica/GaleriKapisi;->c:Z
    return-void
.end method

.method public static bekle(Lcom/android/camera/Camera;ZZ)V
    .registers 4
    new-instance v0, Lcom/ahmet033/leica/GaleriKapisi;
    invoke-direct {v0, p0, p1, p2}, Lcom/ahmet033/leica/GaleriKapisi;-><init>(Lcom/android/camera/Camera;ZZ)V
    invoke-static {p0, v0}, Lcom/ahmet033/leica/ErkenDokunus;->bekle(Landroid/app/Activity;Lcom/ahmet033/leica/ErkenDokunus$Kapi;)V
    return-void
.end method

.method public final uri()Landroid/net/Uri;
    .registers 2
    iget-object v0, p0, Lcom/ahmet033/leica/GaleriKapisi;->a:Lcom/android/camera/Camera;
    invoke-virtual {v0}, Lcom/android/camera/a;->Ms()LF1/m4;
    move-result-object v0
    iget-object v0, v0, LF1/m4;->a:LF1/i4;
    if-eqz v0, :yok
    iget-object v0, v0, LF1/i4;->a:Landroid/net/Uri;
    return-object v0
    :yok
    const/4 v0, 0x0
    return-object v0
.end method

.method public final ac()V
    .registers 4
    iget-object v0, p0, Lcom/ahmet033/leica/GaleriKapisi;->a:Lcom/android/camera/Camera;
    iget-boolean v1, p0, Lcom/ahmet033/leica/GaleriKapisi;->b:Z
    iget-boolean v2, p0, Lcom/ahmet033/leica/GaleriKapisi;->c:Z
    invoke-virtual {v0, v1, v2}, Lcom/android/camera/Camera;->E5(ZZ)V
    return-void
.end method
