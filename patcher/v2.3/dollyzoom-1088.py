# libDollyZoom.so: 1920x1080 NV12 kareyi kodlayicinin 1088 satirlik duzenine gore kopyala (yesil serit + renk kaymasi)
# kapasite = son V bayti (~3125760), 1088*1.5 DEGIL; esik 0x2fb000, kuyruk boyu = kapasite
# kullanim: yama-dolly.py GIRDI CIKTI CLANG OBJCOPY GECICI_KLASOR
import sys,subprocess,struct
src,out,clang,objcopy,tmp=sys.argv[1:]
d=bytearray(open(src,'rb').read())
CAVE,END,MEMCPY,CALL,HOOK=0x299e10,0x299f38,0x1003f0,0x29a480,0x299e08
asm=f'''
.text
.org 0
cave:
 mov w8,#0x7600
 movk w8,#0x2f,lsl #16
 cmp x2,x8
 b.ne 1f
 mov w8,#0xb000
 movk w8,#0x2f,lsl #16
 cmp x3,x8
 b.lo 1f
 stp x29,x30,[sp,#-32]!
 str x0,[sp,#16]
 mov x20,x3
 mov w2,#0xa400
 movk w2,#0x1f,lsl #16
 bl cave+({MEMCPY}-{CAVE})
 ldr x0,[sp,#16]
 mov w8,#0xa400
 movk w8,#0x1f,lsl #16
 add x1,x21,x8
 mov w9,#0xe000
 movk w9,#0x1f,lsl #16
 add x0,x0,x9
 mov w2,#0xd200
 movk w2,#0xf,lsl #16
 bl cave+({MEMCPY}-{CAVE})
 ldp x29,x30,[sp],#32
 ret
1: b cave+({MEMCPY}-{CAVE})
'''
open(tmp+'/c.s','w').write(asm)
subprocess.check_call([clang,'--target=aarch64-linux-android','-c',tmp+'/c.s','-o',tmp+'/c.o'])
r=subprocess.run([objcopy.replace('objcopy','readelf'),'-r',tmp+'/c.o'],capture_output=True,text=True).stdout
assert 'R_AARCH64' not in r, r
subprocess.check_call([objcopy,'-O','binary','-j','.text',tmp+'/c.o',tmp+'/c.bin'])
c=open(tmp+'/c.bin','rb').read(); assert len(c)<=END-CAVE
def br(frm,to,link): return struct.pack('<I',(0x94000000 if link else 0x14000000)|(((to-frm)>>2)&0x3ffffff))
assert d[CALL:CALL+4]==br(CALL,MEMCPY,True)
assert d[END-4:END]==struct.pack('<I',0x528002b7)  # mov w23,#0x15
d[HOOK:HOOK+4]=struct.pack('<I',0x528002b7); d[HOOK+4:HOOK+8]=br(HOOK+4,END,False)
d[CAVE:CAVE+len(c)]=c; d[CALL:CALL+4]=br(CALL,CAVE,True)
open(out,'wb').write(d); print('yama tamam',len(c),'bayt')
