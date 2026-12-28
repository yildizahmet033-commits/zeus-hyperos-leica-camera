# Diyafram karelerini hesapla cizer: 8 yaprak, her biri dis ucundan donen R yaricapli yay.
# kullanim: python3 diyafram-ciz.py CIKTI_KLASORU
import sys, numpy as np
from PIL import Image
W,H,N,R,KARE=810,1080,8,987.0,16   # R, renk, kenar degerleri iPhone videosundan olculdu (28 Ara)
FAZ_D=11.6; SIRA=(np.arange(8)+1)%8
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
    # zemin: duz ve mat gri-yesil, yukaridan asagiya koyulasir; sag ust kose biraz acik
    v=np.clip(yy/H+.5,0,1)[...,None]
    renk=np.where(v<.55,UST+(ORTA-UST)*v/.55,ORTA+(ALT-ORTA)*(v-.55)/.45)
    renk=renk*(1+.10*np.clip((xx/W)*.8-(yy/H)*.6,-1,1))[...,None]
    renk=renk*(1.03-.06*np.clip(kendi/260,0,1))[...,None]
    # kenar: alttaki yaprakta ince golge, ustteki yaprakta isik; siddet yapragin yonune gore
    kk=k[0]; ko=GOLGE[(kk-1)%N]; kb=GOLGE[kk]; ki=ISIK[kk]   # golge ustteki yapragin kenarindan gelir
    u=np.clip(rr/90,0,1)                                   # tam ortada cizgiler incelir
    g=ko*(.42*np.exp(-(golge/(2.6+3.2*u))**2)+.46*np.exp(-golge/(5+7*u)))
    kg=kb*.18*np.exp(-(kendi/1.6)**2)
    renk=renk*(1-np.clip(g+kg,0,.95))[...,None]
    renk=renk+(ki*np.exp(-((kendi-2.4)/2.1)**2)*(.35+.65*u))[...,None]*np.array([.95,1,1.03])
    a=np.where(delik,0,1.0)[...,None]
    return np.concatenate([np.clip(renk,0,255)*a,a*255],-1).astype(np.float32)
FAZ=np.radians(FAZ_D)
UST=np.array([68,85,101.]);ORTA=np.array([45,58,71.]);ALT=np.array([23,31,42.])
# yaprak sirasi: ust kenarin yonu A(sol ust) B C D E F G H, saat yonunde
GOLGE=np.array([.95,1,.95,.95,.95,.72,.55,.65],np.float32)[SIRA]
ISIK=np.array([10,14,9,8,17,26,34,35.],np.float32)[SIRA]
def bulanik(i):
    """Hareket bulanikligi: komsu anlarin ortalamasi (ilk ve son kare net kalir)."""
    izgara(2 if i in (0,KARE-1) else 1)
    if i in (0,KARE-1): k=kare(690*(i==0))
    else:
        t=[min(max((i+d)/(KARE-1),0),1) for d in np.linspace(-.028,.028,7)]
        k=sum(kare(690*(1-x)) for x in t)/len(t)
    k=k.reshape(H,SS,W,SS,4).mean((1,3)); a=k[...,3:]/255
    k[...,:3]=np.where(a>0,k[...,:3]/np.maximum(a,1e-3),0); return Image.fromarray(np.clip(k+.5,0,255).astype('uint8'),'RGBA')
if __name__=='__main__':
    from multiprocessing import Pool
    with Pool(4) as p:
        for i,im in enumerate(p.imap(bulanik,range(KARE))): im.save(f'{sys.argv[1]}/{i}.webp',lossless=True,quality=60,method=4)
