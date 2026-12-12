# v2.2 ustune: arka kamerada video yakinlastirma siniri 6x -> 10x (agir cekim 0xac haric)
import re
def oku(p): return open(p,encoding='utf-8').read()
def yaz(p,s): open(p,'w',encoding='utf-8').write(s)
H='Lk9/l;->zeusVideoZoom(FILn9/f;)F'
p='s/classes4/k9/l.smali'; s=oku(p)
for n in ('K5','M5','S5'):
    d=f'.method public static {n}(ILn9/f;)F\n'; assert s.count(d)==1
    s=s.replace(d,f'.method public static zeusStok{n}(ILn9/f;)F\n')
# R4: S5'i kipi bilerek cagir
i=s.index('.method public static R4(ILn9/f;)'); j=s.index('.end method',i); b=s[i:j]
c='invoke-static {v1, p1}, Lk9/l;->S5(ILn9/f;)F'; assert b.count(c)==1
b=b.replace(c,'invoke-static {p0, v1, p1}, Lk9/l;->zeusS5(IILn9/f;)F'); s=s[:i]+b+s[j:]
s+='''
# zeus: arka kamera videosunda ust sinir en az min(10, kameranin izin verdigi); agir cekim ve on kamera stok
.method public static zeusVideoZoom(FILn9/f;)F
    .registers 6

    const/16 v0, 0xac

    if-eq p1, v0, :stok

    if-eqz p2, :stok

    iget-object v0, p2, Ln9/f;->d:Landroid/hardware/camera2/CameraCharacteristics;

    if-eqz v0, :stok

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :stok

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :stok

    const/high16 v0, 0x41200000    # 10.0f

    invoke-static {p2}, Ln9/g;->M(Ln9/f;)F

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    move-result v0

    invoke-static {p0, v0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    :stok
    return p0
.end method

# HAL bu video kalitesi icin sinir bildiriyorsa ona dokunma
.method public static zeusS5(IILn9/f;)F
    .registers 6

    invoke-static {p1, p2}, Ln9/g;->L0(ILn9/f;)F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-lez v1, :yok

    return v0

    :yok
    invoke-static {p1, p2}, Lk9/l;->zeusStokS5(ILn9/f;)F

    move-result v0

    invoke-static {v0, p0, p2}, Lk9/l;->zeusVideoZoom(FILn9/f;)F

    move-result v0

    return v0
.end method

.method public static S5(ILn9/f;)F
    .registers 3

    const/4 v0, 0x0

    invoke-static {v0, p0, p1}, Lk9/l;->zeusS5(IILn9/f;)F

    move-result v0

    return v0
.end method
'''
for n in ('K5','M5'):
    s+=f'''
.method public static {n}(ILn9/f;)F
    .registers 3

    invoke-static {{p0, p1}}, Lk9/l;->zeusStok{n}(ILn9/f;)F

    move-result v0

    invoke-static {{v0, p0, p1}}, {H}

    move-result v0

    return v0
.end method
'''
yaz(p,s)
# N: varsayilan video araligi 1..min(6, B)
p='s/classes4/l9/N.smali'; s=oku(p)
r=re.compile(r'(invoke-virtual \{v2\}, Ln9/f;->B\(\)F\s+move-result v8\s+(?:\.line \d+\s+)*invoke-static \{v4, v8\}, Ljava/lang/Math;->min\(FF\)F\s+move-result v8\n)')
assert len(r.findall(s))==1
s=r.sub(lambda m:m[1]+f'\n    invoke-static {{v8, v3, v2}}, {H}\n\n    move-result v8\n',s); yaz(p,s)
# Sl/d.a: yeni yakinlastirma hesabinin video siniri (HAL bildirmediyse)
p='s/classes9/Sl/d.smali'; s=oku(p)
r=re.compile(r'(const/high16 v3, 0x40c00000    # 6\.0f\s+(?:\.line \d+\s+)*invoke-static \{v3, v8\}, Ljava/lang/Math;->min\(FF\)F\s+move-result v3\n)')
assert len(r.findall(s))==1
s=r.sub(lambda m:m[1]+f'\n    invoke-static {{v3, v0, v1}}, {H}\n\n    move-result v3\n',s); yaz(p,s)
