public abstract class ZD {
    public eE a;
    public int b;
    public boolean c;
    public int d;

    public ZD(int v, eE eE0) {
        int v5;
        this.a = eE0;
        this.b = v;
        if(v == 0) {
            v5 = -1;
        }
        else {
            eE eE1 = this.e();
            int[] arr_v = eE1.C;
            if(arr_v == null) {
                long v1 = eE1.A;
                int v2 = eE1.B;
                if(Long.compare(v1, 0L) == 0) {
                    long v3 = eE1.z;
                    if(v3 != 0L) {
                        v = Lk.t(v3) + (v2 + 0x40);
                    }
                }
                else {
                    v = Lk.t(v1) + v2;
                }
            }
            else {
                v = arr_v[0];
            }
            synchronized(gE.b) {
                v5 = gE.e.a(v);
            }
        }
        this.d = v5;
    }

    public final void a() {
        synchronized(gE.b) {
            this.b();
            this.o();
        }
    }

    public void b() {
        gE.c = gE.c.c(this.d());
    }

    public abstract void c();

    public int d() {
        return this.b;
    }

    public eE e() {
        return this.a;
    }

    public abstract bj f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract bj i();

    public final ZD j() {
        ZD zD0 = (ZD)gE.a.g();
        gE.a.q(this);
        return zD0;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(hF arg1);

    public void o() {
        int v = this.d;
        if(v >= 0) {
            gE.t(v);
            this.d = -1;
        }
    }

    public static void p(ZD zD0) {
        gE.a.q(zD0);
    }

    public void q(int v) {
        this.b = v;
    }

    public void r(eE eE0) {
        this.a = eE0;
    }

    public void s(int v) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract ZD t(bj arg1);
}

