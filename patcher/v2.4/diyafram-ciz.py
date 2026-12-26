# Diyafram karelerini hesapla cizer: 8 yaprak, her biri dis ucundan donen R yaricapli yay.
# kullanim: python3 diyafram-ciz.py CIKTI_KLASORU
import sys, numpy as np
from PIL import Image
W,H,N,R,KARE=810,1080,8,900.0,10
def izgara(ss):
    global SS,xx,yy,rr
    SS=ss
    yy,xx=np.mgrid[0:H*SS,0:W*SS].astype(np.float32); xx=(xx+.5)/SS-W/2; yy=(yy+.5)/SS-H/2
    rr=np.hypot(xx,yy)
def merkezler(ro):
    """ro: deligin ic yaricapi. Kapaliyken yaylar ortadan gecer; Q dis uctaki sabit mil."""
    f=2*np.arcsin(800/2/R)                      # Q: merkezden 800 uzakta, yay ustunde
    C=np.array([R,0.0]); Q=C+R*np.array([np.cos(np.pi-f),np.sin(np.pi-f)])
    def c(t): m=np.array([[np.cos(t),-np.sin(t)],[np.sin(t),np.cos(t)]]); return Q+m@(C-Q)
    yon=1 if np.hypot(*c(.05))<R else -1
    a,b=0.0,1.2
    for _ in range(40):
        t=(a+b)/2
        if np.hypot(*c(yon*t))>R-ro: a=t
        else: b=t
    p=c(yon*a); return np.hypot(*p),np.arctan2(p[1],p[0])
def kare(ro):
    D,f=merkezler(ro); e=np.empty((N,)+xx.shape,np.float32)
    for i in range(N):
        g=f+FAZ+2*np.pi*i/N; e[i]=np.hypot(xx-D*np.cos(g),yy-D*np.sin(g))-R
    ort=e>0; onceki=np.roll(ort,1,0); ust=ort&~onceki
    delik=~ort.any(0); k=ust.argmax(0)[None]
    kendi=np.take_along_axis(e,k,0)[0]                     # kendi kenarina uzaklik
    golge=-np.take_along_axis(np.roll(e,1,0),k,0)[0]       # ustteki yapragin kenarina uzaklik
    u=np.clip(rr/675,0,1)
    # zemin: yukarisi acik, asagisi koyu mavi-gri; her yaprak kenarindan iceri hafif koyulasir
    v=np.clip((yy/H+.5)*.8+(xx/W+.5)*.2,0,1)[...,None]
    renk=UST*(1-v)+ALT*v
    renk=renk*(1.24-.34*np.clip(kendi/240,0,1))[...,None]
    g1=np.exp(-(golge/(3.0+6.5*u))**2); g2=np.exp(-golge/(16+44*u))
    renk=renk*(1-np.clip(.92*g1+.42*g2,0,.97))[...,None]
    renk=renk+(np.exp(-((kendi-2.2)/1.8)**2)*(20+12*(1-v[...,0])))[...,None]*np.array([.85,1,1.15])
    a=np.where(delik,0,1.0)[...,None]
    return np.concatenate([np.clip(renk,0,255)*a,a*255],-1).astype(np.float32)
FAZ=np.radians(10)
UST=np.array([44,58,72.]);ALT=np.array([14,22,31.])
def bulanik(i):
    """Hareket bulanikligi: komsu anlarin ortalamasi (ilk ve son kare net kalir)."""
    izgara(2 if i in (0,KARE-1) else 1)
    if i in (0,KARE-1): k=kare(690*(i==0))
    else:
        t=[min(max((i+d)/(KARE-1),0),1) for d in np.linspace(-.07,.07,7)]
        k=sum(kare(690*(1-x)) for x in t)/len(t)
    k=k.reshape(H,SS,W,SS,4).mean((1,3)); a=k[...,3:]/255
    k[...,:3]=np.where(a>0,k[...,:3]/np.maximum(a,1e-3),0); return Image.fromarray(np.clip(k+.5,0,255).astype('uint8'),'RGBA')
if __name__=='__main__':
    from multiprocessing import Pool
    with Pool(4) as p:
        for i,im in enumerate(p.imap(bulanik,range(KARE))): im.save(f'{sys.argv[1]}/{i}.webp',quality=92,method=4)
