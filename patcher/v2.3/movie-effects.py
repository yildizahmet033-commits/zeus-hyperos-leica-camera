# Film efektleri: 6.2'deki zeus gibi dort efekti ac; timestop DSP izni yok, kapali (dollyzoom, slowshutter, longexposuredelay, paralleldream)
import re
p='s/classes13/com/mi/device/Zeus.smali'; s=open(p,encoding='utf-8').read()
for n in ('x4','m5'):
    r=re.compile(r'(\.method public '+n+r'\(\)Z\n(?:(?!\.end method).)*?const/4 p0, )0x0',re.S); assert len(r.findall(s))==1,n
    s=r.sub(r'\g<1>0x1',s)
for n in ('o6','M5'):
    assert f' {n}()Z' not in s
    s+=f'\n.method public {n}()Z\n    .registers 1\n\n    const/4 p0, 0x1\n\n    return p0\n.end method\n'
open(p,'w',encoding='utf-8').write(s)
