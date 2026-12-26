import struct,sys
def oku(b):
    assert struct.unpack_from('<HH',b,0)[0]==3
    o=8;S=None;C=[]
    while o<len(b):
        t,h,n=struct.unpack_from('<HHI',b,o); C.append((o,t,h,n))
        if t==1:
            c,sc,fl,ss,_=struct.unpack_from('<5I',b,o+8); S=[]
            for i in range(c):
                p=o+ss+struct.unpack_from('<I',b,o+28+4*i)[0]
                if fl&256:
                    def L(p):
                        x=b[p]; return ((x&127)<<8|b[p+1],p+2) if x&128 else (x,p+1)
                    _,p=L(p); k,p=L(p); S.append(b[p:p+k].decode('utf8','replace'))
                else:
                    k,=struct.unpack_from('<H',b,p); p+=2
                    if k&0x8000: k=(k&0x7fff)<<16|struct.unpack_from('<H',b,p)[0]; p+=2
                    S.append(b[p:p+2*k].decode('utf-16le','replace'))
        o+=n
    return S,C
if __name__=='__main__':
    b=open(sys.argv[1],'rb').read(); S,C=oku(b); g=False
    for o,t,h,n in C:
        if t in(0x102,0x103):
            nm=S[struct.unpack_from('<I',b,o+20)[0]]
            if nm=='queries': g=t==0x102; print(hex(o),nm,'ac' if g else 'kapa')
            elif g:
                a=[]
                if t==0x102:
                    st,sz,c=struct.unpack_from('<HHH',b,o+24)
                    for i in range(c):
                        x=struct.unpack_from('<IIIHBBI',b,o+16+st+i*sz); a.append((S[x[1]],x[2]!=0xffffffff and S[x[2]] or x[6],hex(x[5])))
                print(hex(o),n,'<' if t==0x102 else '</',nm,a)
    for s in('android.intent.action.VIEW','image/*','com.android.camera.action.REVIEW'): print(s,S.index(s) if s in S else None)
