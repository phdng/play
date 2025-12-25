public final class Js {
    public R4 a;
    public yI b;
    public Gi c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public bs h;
    public long i;
    public se j;
    public gb k;
    public jn l;
    public oI m;
    public int n;
    public int o;

    public Js(R4 r40, yI yI0, Gi gi0, int v, boolean z, int v1, int v2) {
        this.a = r40;
        this.b = yI0;
        this.c = gi0;
        this.d = v;
        this.e = z;
        this.f = v1;
        this.g = v2;
        this.i = rl.a;
        this.n = -1;
        this.o = -1;
    }

    public final int a(int v, jn jn0) {
        int v1 = this.o;
        if(v == this.n && this.n != -1) {
            return v1;
        }
        int v2 = Jk.m(this.b(Fd.d(0, v, 0, 0x7FFFFFFF), jn0).e);
        this.n = v;
        this.o = v2;
        return v2;
    }

    public final Hs b(long v, jn jn0) {
        gb gb0 = this.d(jn0);
        long v1 = ol.p(v, this.e, this.d, gb0.c());
        int v2 = this.f;
        int v3 = 1;
        if(this.e || !Jk.v(this.d, 2)) {
            if(v2 < 1) {
                v2 = 1;
            }
            v3 = v2;
        }
        return new Hs(gb0, v1, v3, Jk.v(this.d, 2));
    }

    public final void c(se se0) {
        se se1 = this.j;
        long v = se0 == null ? rl.a : rl.a(se0.a(), se0.p());
        if(se1 == null) {
            this.j = se0;
            this.i = v;
            return;
        }
        if(se0 == null || this.i != v) {
            this.j = se0;
            this.i = v;
            this.k = null;
            this.m = null;
        }
    }

    public final gb d(jn jn0) {
        gb gb0 = this.k;
        if(gb0 == null || jn0 != this.l || gb0.b()) {
            this.l = jn0;
            gb0 = new gb(this.a, ol.L(this.b, jn0), Jg.z, this.j, this.c);
        }
        this.k = gb0;
        return gb0;
    }

    public final oI e(jn jn0, long v, Hs hs0) {
        float f = Math.min(hs0.a.c(), hs0.d);
        return new oI(new mI(this.a, this.b, Jg.z, this.f, this.e, this.d, this.j, jn0, this.c, v), hs0, Fd.m(v, pl.a(Jk.m(f), Jk.m(hs0.e))));
    }
}

