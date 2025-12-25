import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Vs extends ZD {
    public final bj e;
    public final bj f;
    public int g;
    public Gk h;
    public ArrayList i;
    public eE j;
    public int[] k;
    public int l;
    public boolean m;
    public static final int[] n;

    static {
        Vs.n = new int[0];
    }

    public Vs(int v, eE eE0, bj bj0, bj bj1) {
        super(v, eE0);
        this.e = bj0;
        this.f = bj1;
        this.j = eE.D;
        this.k = Vs.n;
        this.l = 1;
    }

    public Vs A(bj bj0, bj bj1) {
        Vs vs0;
        if(this.c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if(this.m && this.d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        this.y(this.d());
        Object object0 = gE.b;
        synchronized(object0) {
            int v = gE.d;
            gE.d = v + 1;
            gE.c = gE.c.g(v);
            eE eE0 = this.e();
            this.r(eE0.g(v));
            vs0 = new st(v, gE.e(eE0, this.d() + 1, v), gE.k(bj0, this.e, true), gE.b(bj1, this.f), this);
        }
        if(!this.m && !this.c) {
            int v1 = this.d();
            synchronized(object0) {
                int v2 = gE.d;
                gE.d = v2 + 1;
                this.q(v2);
                gE.c = gE.c.g(this.d());
            }
            this.r(gE.e(this.e(), v1 + 1, this.d()));
            return vs0;
        }
        return vs0;
    }

    @Override  // ZD
    public final void b() {
        gE.c = gE.c.c(this.d()).a(this.j);
    }

    @Override  // ZD
    public void c() {
        if(!this.c) {
            this.c = true;
            Object object0 = gE.b;
            synchronized(object0) {
                int v1 = this.d;
                if(v1 >= 0) {
                    gE.t(v1);
                    this.d = -1;
                }
            }
            this.l();
        }
    }

    @Override  // ZD
    public final bj f() {
        return this.e;
    }

    @Override  // ZD
    public boolean g() {
        return false;
    }

    @Override  // ZD
    public int h() {
        return this.g;
    }

    @Override  // ZD
    public final bj i() {
        return this.f;
    }

    @Override  // ZD
    public void k() {
        ++this.l;
    }

    @Override  // ZD
    public void l() {
        int v = this.l;
        if(v <= 0) {
            throw new IllegalArgumentException("no pending nested snapshots");
        }
        this.l = v - 1;
        if(v - 1 == 0 && !this.m) {
            Gk gk0 = this.w();
            if(gk0 != null) {
                if(this.m) {
                    throw new IllegalStateException("Unsupported operation on a snapshot that has been applied");
                }
                this.z(null);
                int v1 = this.d();
                Object[] arr_object = gk0.A;
                int v2 = gk0.z;
                for(int v3 = 0; v3 < v2; ++v3) {
                    for(jF jF0 = ((hF)arr_object[v3]).a(); jF0 != null; jF0 = jF0.b) {
                        if(jF0.a == v1 || F9.M(this.j, jF0.a)) {
                            jF0.a = 0;
                        }
                    }
                }
            }
            this.a();
        }
    }

    @Override  // ZD
    public void m() {
        if(!this.m && !this.c) {
            this.u();
        }
    }

    @Override  // ZD
    public void n(hF hF0) {
        Gk gk0 = this.w();
        if(gk0 == null) {
            gk0 = new Gk();
            this.z(gk0);
        }
        gk0.add(hF0);
    }

    @Override  // ZD
    public final void o() {
        for(int v = 0; v < this.k.length; ++v) {
            gE.t(this.k[v]);
        }
        int v1 = this.d;
        if(v1 >= 0) {
            gE.t(v1);
            this.d = -1;
        }
    }

    @Override  // ZD
    public void s(int v) {
        this.g = v;
    }

    @Override  // ZD
    public ZD t(bj bj0) {
        ZD zD0;
        if(this.c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if(this.m && this.d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        int v = this.d();
        this.y(this.d());
        Object object0 = gE.b;
        synchronized(object0) {
            int v1 = gE.d;
            gE.d = v1 + 1;
            gE.c = gE.c.g(v1);
            zD0 = new tt(v1, gE.e(this.e(), v + 1, v1), bj0, this);
        }
        if(!this.m && !this.c) {
            int v2 = this.d();
            synchronized(object0) {
                int v3 = gE.d;
                gE.d = v3 + 1;
                this.q(v3);
                gE.c = gE.c.g(this.d());
            }
            this.r(gE.e(this.e(), v2 + 1, this.d()));
            return zD0;
        }
        return zD0;
    }

    public final void u() {
        this.y(this.d());
        if(!this.m && !this.c) {
            int v = this.d();
            synchronized(gE.b) {
                int v2 = gE.d;
                gE.d = v2 + 1;
                this.q(v2);
                gE.c = gE.c.g(this.d());
            }
            this.r(gE.e(this.e(), v + 1, this.d()));
        }
    }

    public Jk v() {
        Jk jk0;
        Gk gk1;
        Gk gk0 = this.w();
        HashMap hashMap0 = gk0 == null ? null : gE.c(((Vs)gE.i.get()), this, gE.c.c(((Aj)gE.i.get()).b));
        Jg jg0 = Jg.z;
        Object object0 = gE.b;
        __monitor_enter(object0);
        try {
            gE.d(this);
            if(gk0 == null || gk0.z == 0) {
                this.b();
                Aj aj0 = (Aj)gE.i.get();
                gE.u(aj0, mC.F);
                gk1 = aj0.h;
                if(gk1 != null && !gk1.isEmpty()) {
                    jg0 = gE.g;
                    goto label_29;
                }
                gk1 = null;
                goto label_29;
            }
            Aj aj1 = (Aj)gE.i.get();
            jk0 = this.x(gE.d, hashMap0, gE.c.c(aj1.b));
            if(jk0.equals(bE.b)) {
                this.b();
                gE.u(aj1, mC.F);
                gk1 = aj1.h;
                this.z(null);
                aj1.h = null;
                jg0 = gE.g;
                goto label_29;
            }
            goto label_79;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object0);
        throw throwable0;
    label_29:
        __monitor_exit(object0);
        this.m = true;
        if(gk1 != null && !gk1.isEmpty()) {
            int v1 = jg0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                ((dj)jg0.get(v2)).k(gk1, this);
            }
        }
        if(gk0 != null && !gk0.isEmpty()) {
            int v3 = jg0.size();
            for(int v4 = 0; v4 < v3; ++v4) {
                ((dj)jg0.get(v4)).k(gk0, this);
            }
        }
        synchronized(gE.b) {
            this.o();
            gE.g();
            if(gk1 != null) {
                Object[] arr_object = gk1.A;
                int v6 = gk1.z;
                for(int v7 = 0; v7 < v6; ++v7) {
                    gE.p(((hF)arr_object[v7]));
                }
            }
            if(gk0 != null) {
                Object[] arr_object1 = gk0.A;
                int v8 = gk0.z;
                for(int v9 = 0; v9 < v8; ++v9) {
                    gE.p(((hF)arr_object1[v9]));
                }
            }
            ArrayList arrayList0 = this.i;
            if(arrayList0 != null) {
                int v10 = arrayList0.size();
                for(int v = 0; v < v10; ++v) {
                    gE.p(((hF)arrayList0.get(v)));
                }
            }
            this.i = null;
            return bE.b;
        }
    label_79:
        __monitor_exit(object0);
        return jk0;
    }

    public Gk w() {
        return this.h;
    }

    public final Jk x(int v, HashMap hashMap0, eE eE0) {
        jF jF5;
        eE eE1 = this.e().g(this.d()).f(this.j);
        Gk gk0 = this.w();
        Object[] arr_object = gk0.A;
        int v1 = gk0.z;
        List list0 = null;
        ArrayList arrayList0 = null;
        for(int v2 = 0; v2 < v1; ++v2) {
            hF hF0 = (hF)arr_object[v2];
            jF jF0 = hF0.a();
            jF jF1 = gE.r(jF0, v, eE0);
            if(jF1 != null) {
                jF jF2 = gE.r(jF0, this.d(), eE1);
                if(jF2 != null && !jF1.equals(jF2)) {
                    jF jF3 = gE.r(jF0, this.d(), this.e());
                    if(jF3 == null) {
                        gE.q();
                        throw null;
                    }
                    if(hashMap0 == null) {
                        jF5 = hF0.e(jF2, jF1, jF3);
                    }
                    else {
                        jF jF4 = (jF)hashMap0.get(jF1);
                        if(jF4 != null) {
                            jF5 = jF4;
                        }
                    }
                    if(jF5 == null) {
                        return new aE();  // initializer: Ljava/lang/Object;-><init>()V
                    }
                    if(!jF5.equals(jF3)) {
                        if(jF5.equals(jF1)) {
                            if(list0 == null) {
                                list0 = new ArrayList();
                            }
                            list0.add(new Jv(hF0, jF1.b()));
                            if(arrayList0 == null) {
                                arrayList0 = new ArrayList();
                            }
                            arrayList0.add(hF0);
                        }
                        else {
                            if(list0 == null) {
                                list0 = new ArrayList();
                            }
                            list0.add((jF5.equals(jF2) ? new Jv(hF0, jF2.b()) : new Jv(hF0, jF5)));
                        }
                    }
                }
            }
        }
        if(list0 != null) {
            this.u();
            int v3 = list0.size();
            for(int v4 = 0; v4 < v3; ++v4) {
                Jv jv0 = (Jv)list0.get(v4);
                ((jF)jv0.A).a = this.d();
                synchronized(gE.b) {
                    ((jF)jv0.A).b = ((hF)jv0.z).a();
                    ((hF)jv0.z).c(((jF)jv0.A));
                }
            }
        }
        if(arrayList0 != null) {
            int v6 = arrayList0.size();
            for(int v7 = 0; v7 < v6; ++v7) {
                gk0.remove(((hF)arrayList0.get(v7)));
            }
            ArrayList arrayList1 = this.i;
            if(arrayList1 != null) {
                arrayList0 = F9.W(arrayList1, arrayList0);
            }
            this.i = arrayList0;
        }
        return bE.b;
    }

    public final void y(int v) {
        synchronized(gE.b) {
            this.j = this.j.g(v);
        }
    }

    public void z(Gk gk0) {
        this.h = gk0;
    }
}

