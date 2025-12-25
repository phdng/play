public abstract class Sw {
    public int A;
    public long B;
    public long C;
    public long D;
    public int z;

    public Sw() {
        this.B = 0L;
        this.C = Tw.a;
        this.D = Il.b;
    }

    public abstract int V(ek arg1);

    public int W() {
        return (int)(this.B & 0xFFFFFFFFL);
    }

    public int X() {
        return (int)(this.B >> 0x20);
    }

    public final void a0() {
        this.z = Lk.m0(((int)(this.B >> 0x20)), xb.j(this.C), xb.h(this.C));
        int v = Lk.m0(((int)(this.B & 0xFFFFFFFFL)), xb.i(this.C), xb.g(this.C));
        this.A = v;
        this.D = ((long)((v - ((int)(this.B & 0xFFFFFFFFL))) / 2)) & 0xFFFFFFFFL | ((long)((this.z - ((int)(this.B >> 0x20))) / 2)) << 0x20;
    }

    public abstract void b0(long arg1, float arg2, bj arg3);

    public final void f0(long v) {
        if(!Pl.a(this.B, v)) {
            this.B = v;
            this.a0();
        }
    }

    public final void g0(long v) {
        if(!xb.b(this.C, v)) {
            this.C = v;
            this.a0();
        }
    }

    public Object q() {
        return null;
    }
}

