public final class Gd implements B4 {
    public final Li a;
    public final pJ b;
    public final Object c;
    public final M4 d;
    public final M4 e;
    public final M4 f;
    public final Object g;
    public final long h;

    public Gd(Hd hd0, pJ pJ0, Object object0, M4 m40) {
        Li li0 = new Li(4, hd0.a);
        super();
        this.a = li0;
        this.b = pJ0;
        this.c = object0;
        M4 m41 = (M4)pJ0.a.n(object0);
        this.d = m41;
        this.e = CM.k(m40);
        if(((M4)li0.e) == null) {
            li0.e = m41.c();
        }
        M4 m42 = (M4)li0.e;
        if(m42 == null) {
            m42 = null;
        }
        int v = m42.b();
        for(int v1 = 0; v1 < v; ++v1) {
            M4 m43 = (M4)li0.e;
            if(m43 == null) {
                m43 = null;
            }
            float f = m41.a(v1);
            float f1 = m40.a(v1);
            Lh lh0 = (Lh)((DE)li0.b).b;
            double f2 = lh0.b(f1);
            m43.e(Math.signum(f1) * ((float)(Math.exp(((double)Mh.a) / (((double)Mh.a) - 1.0) * f2) * ((double)(lh0.a * lh0.b)))) + f, v1);
        }
        M4 m44 = (M4)li0.e;
        if(m44 == null) {
            m44 = null;
        }
        this.g = pJ0.b.n(m44);
        Li li1 = this.a;
        M4 m45 = this.d;
        if(((M4)li1.d) == null) {
            li1.d = m45.c();
        }
        M4 m46 = (M4)li1.d;
        int v2 = (m46 == null ? null : m46).b();
        long v3 = 0L;
        for(int v4 = 0; v4 < v2; ++v4) {
            m45.getClass();
            float f3 = m40.a(v4);
            v3 = Math.max(v3, ((long)(Math.exp(((Lh)((DE)li1.b).b).b(f3) / (((double)Mh.a) - 1.0)) * 1000.0)) * 1000000L);
        }
        this.h = v3;
        M4 m47 = CM.k(this.a.j(v3, this.d, m40));
        this.f = m47;
        int v5 = m47.b();
        for(int v6 = 0; v6 < v5; ++v6) {
            float f4 = this.f.a(v6);
            this.a.getClass();
            this.a.getClass();
            float f5 = Lk.l0(f4, -0.0f, 0.0f);
            this.f.e(f5, v6);
        }
    }

    @Override  // B4
    public final boolean a() {
        return false;
    }

    @Override  // B4
    public final Object b(long v) {
        if(!this.f(v)) {
            bj bj0 = this.b.b;
            Li li0 = this.a;
            M4 m40 = this.d;
            if(((M4)li0.c) == null) {
                li0.c = m40.c();
            }
            M4 m41 = (M4)li0.c;
            if(m41 == null) {
                m41 = null;
            }
            int v1 = m41.b();
            for(int v2 = 0; v2 < v1; ++v2) {
                M4 m42 = (M4)li0.c;
                if(m42 == null) {
                    m42 = null;
                }
                float f = m40.a(v2);
                float f1 = this.e.a(v2);
                Kh kh0 = ((Lh)((DE)li0.b).b).a(f1);
                k3 k30 = l3.a((kh0.c <= 0L ? 1.0f : ((float)(v / 1000000L)) / ((float)kh0.c)));
                m42.e(Math.signum(kh0.a) * kh0.b * k30.a + f, v2);
            }
            M4 m43 = (M4)li0.c;
            return m43 == null ? bj0.n(null) : bj0.n(m43);
        }
        return this.g;
    }

    @Override  // B4
    public final long c() {
        return this.h;
    }

    @Override  // B4
    public final pJ d() {
        return this.b;
    }

    @Override  // B4
    public final Object e() {
        return this.g;
    }

    @Override  // B4
    public final M4 g(long v) {
        return this.f(v) ? this.f : this.a.j(v, this.d, this.e);
    }
}

