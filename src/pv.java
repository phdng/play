public final class Pv {
    public String a;
    public yI b;
    public Gi c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public long h;
    public Vl i;
    public s3 j;
    public boolean k;
    public long l;
    public bs m;
    public Ov n;
    public jn o;
    public long p;
    public int q;
    public int r;

    public Pv(String s, yI yI0, Gi gi0, int v, boolean z, int v1, int v2) {
        this.a = s;
        this.b = yI0;
        this.c = gi0;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.h = rl.a;
        this.l = 0L;
        this.p = h1.i(0, 0);
        this.q = -1;
        this.r = -1;
    }

    public final int a(int v, jn jn0) {
        int v1 = this.r;
        if(v == this.q && this.q != -1) {
            return v1;
        }
        int v2 = Jk.m(this.b(Fd.d(0, v, 0, 0x7FFFFFFF), jn0).b());
        this.q = v;
        this.r = v2;
        return v2;
    }

    public final s3 b(long v, jn jn0) {
        Ov ov0 = this.d(jn0);
        long v1 = ol.p(v, this.e, this.d, ov0.c());
        int v2 = this.f;
        if(!this.e && Jk.v(this.d, 2)) {
            return new s3(((w3)ov0), 1, Jk.v(this.d, 2), v1);
        }
        if(v2 < 1) {
            v2 = 1;
        }
        return new s3(((w3)ov0), v2, Jk.v(this.d, 2), v1);
    }

    public final void c(Vl vl0) {
        Vl vl1 = this.i;
        long v = vl0 == null ? rl.a : rl.a(vl0.a(), vl0.p());
        if(vl1 == null) {
            this.i = vl0;
            this.h = v;
            return;
        }
        if(vl0 == null || this.h != v) {
            this.i = vl0;
            this.h = v;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = h1.i(0, 0);
            this.l = 0L;
            this.k = false;
        }
    }

    public final Ov d(jn jn0) {
        Ov ov0 = this.n;
        if(ov0 == null || jn0 != this.o || ov0.b()) {
            this.o = jn0;
            ov0 = new w3(this.a, ol.L(this.b, jn0), Jg.z, Jg.z, this.c, this.i);
        }
        this.n = ov0;
        return ov0;
    }
}

