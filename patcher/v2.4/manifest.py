# queries icine <intent VIEW image/*> ekler: kamera varsayilan galeriyi gorebilsin.
import struct,sys
from axml import oku
def ekle(b,m):
    # Dizge havuzunun sonuna yeni dizge; oteki siralar degismez.
    o,t,h,n=oku(b)[1][0]; assert t==1
    c,sc,fl,ss,st=struct.unpack_from('<5I',b,o+8); assert sc==0 and st==0
    tab=b[o+28:o+28+4*c]; veri=b[o+ss:o+n]; assert ss==28+4*c and h==28
    if fl&256: e=m.encode(); assert len(e)<128; yeni=bytes([len(m),len(e)])+e+b'\0'
    else: yeni=struct.pack('<H',len(m))+m.encode('utf-16le')+b'\0\0'
    tab+=struct.pack('<I',len(veri)); veri+=yeni; veri+=b'\0'*(-len(veri)%4)
    p=struct.pack('<HHI5I',1,28,28+len(tab)+len(veri),c+1,0,fl&~1,ss+4,0)+tab+veri
    y=b[:o]+p+b[o+n:]; return y[:4]+struct.pack('<I',len(y))+y[8:]
b=ekle(open(sys.argv[1],'rb').read(),'image/*'); S,C=oku(b)
ad=lambda o:S[struct.unpack_from('<I',b,o+20)[0]]
send=S.index('android.intent.action.SEND'); view=S.index('android.intent.action.VIEW'); tip=S.index('image/*')
qa=next(o for o,t,h,n in C if t==0x102 and ad(o)=='queries'); qk=next(o for o,t,h,n in C if t==0x103 and o>qa and ad(o)=='queries')
bas=None
for o,t,h,n in C:
    if qa<o<qk and ad(o)=='intent':
        if t==0x102: bas=o
        else:
            blok=bytearray(b[bas:o+n]); d=S[struct.unpack_from('<I',blok,36+36+8)[0]]
            if d==S[send]: break
else: raise SystemExit('SEND blogu yok')
def yaz(k,i): struct.pack_into('<I',blok,k+36+8,i); struct.pack_into('<I',blok,k+36+16,i)
assert ad(bas+36)=='action' and ad(bas+36+56+24)=='data' and len(blok)==0xdc
yaz(36,view); yaz(36+56+24,tip)
y=b[:qk]+bytes(blok)+b[qk:]; y=y[:4]+struct.pack('<I',len(y))+y[8:]
open(sys.argv[2],'wb').write(y)
