import androidx.compose.ui.node.a;
import java.util.ArrayList;

public final class Eo {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public Eo(int v, int v1) {
        this.b = cl.I(v);
        this.c = cl.I(v1);
        this.e = new co(v);
    }

    public Eo(Ws ws0, boolean z) {
        this.a = z;
        this.b = ws0;
        this.c = qJ.a(0.0f);
        this.d = new ArrayList();
    }

    public Eo(a a0) {
        this.b = a0;
        this.c = new G7(((vl)a0.V.c));
        this.d = new r1(21);
        this.e = new bk();
    }

    public int a(G7 g70, n2 n20, boolean z) {
        int v3;
        vi vi0;
        bk bk0 = (bk)this.e;
        if(this.a) {
            return 0;
        }
        try {
            this.a = true;
            vi0 = ((r1)this.d).u(g70, n20);
        }
        catch(Throwable throwable0) {
            this.a = false;
            throw throwable0;
        }
        Wp wp0 = (Wp)vi0.c;
        try {
            boolean z1 = true;
            int v = wp0.c();
            for(int v1 = 0; v1 < v; ++v1) {
                tx tx0 = (tx)wp0.d(v1);
                if(tx0.d || tx0.h) {
                    z1 = false;
                    break;
                }
            }
            int v2 = wp0.c();
            v3 = 0;
        }
        catch(Throwable throwable0) {
            this.a = false;
            throw throwable0;
        }
        while(true) {
            G7 g71 = (G7)this.c;
            try {
                if(v3 >= v2) {
                    ((U6)g71.B).d();
                    boolean z2 = g71.m(vi0, z);
                    if(!vi0.b) {
                        int v4 = wp0.c();
                        for(int v5 = 0; v5 < v4; ++v5) {
                            tx tx1 = (tx)wp0.d(v5);
                            if(!Wt.b(Ik.N(tx1, true), Wt.b) && tx1.b()) {
                                break;
                            }
                        }
                    }
                    this.a = false;
                    return z2;
                }
                tx tx2 = (tx)wp0.d(v3);
                if(z1 || Ik.h(tx2)) {
                    ((a)this.b).u(tx2.c, ((bk)this.e), Lk.v0(tx2.i, 1), true);
                    if(!bk0.isEmpty()) {
                        g71.i(tx2.a, bk0);
                        bk0.clear();
                    }
                }
                ++v3;
                continue;
            }
            catch(Throwable throwable0) {
            }
            break;
        }
        this.a = false;
        throw throwable0;
    }

    public void b() {
        if(!this.a) {
            Wp wp0 = (Wp)((r1)this.d).A;
            int v = wp0.C;
            Object[] arr_object = wp0.B;
            int v1 = 0;
            for(int v2 = 0; v2 < v; ++v2) {
                arr_object[v2] = null;
            }
            wp0.C = 0;
            wp0.z = false;
            U6 u60 = (U6)((G7)this.c).B;
            bt bt0 = u60.a;
            int v3 = bt0.B;
            if(v3 > 0) {
                Object[] arr_object1 = bt0.z;
                while(true) {
                    ((Dt)arr_object1[v1]).f();
                    ++v1;
                    if(v1 >= v3) {
                        break;
                    }
                }
            }
            u60.a.f();
        }
    }

    public void c(int v, int v1) {
        if(((float)v) < 0.0f) {
            throw new IllegalArgumentException(("Index should be non-negative (" + v + ')').toString());
        }
        ((Uv)this.b).h(v);
        co co0 = (co)this.e;
        if(v != co0.A) {
            co0.A = v;
            int v2 = v / 30 * 30;
            Ll ll0 = Lk.O0(Math.max(v2 - 100, 0), v2 + 130);
            co0.z.setValue(ll0);
        }
        ((Uv)this.c).h(v1);
    }
}

