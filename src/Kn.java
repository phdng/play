import androidx.compose.ui.node.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import jeb.synthetic.FIN;

public final class Kn implements Qa {
    public eb A;
    public LF B;
    public int C;
    public int D;
    public final HashMap E;
    public final HashMap F;
    public final Fn G;
    public final Dn H;
    public final HashMap I;
    public final KF J;
    public final LinkedHashMap K;
    public final bt L;
    public int M;
    public int N;
    public final String O;
    public final a z;

    public Kn(a a0, LF lF0) {
        this.z = a0;
        this.B = lF0;
        this.E = new HashMap();
        this.F = new HashMap();
        this.G = new Fn(this);
        this.H = new Dn(this);
        this.I = new HashMap();
        this.J = new KF();
        this.K = new LinkedHashMap();
        this.L = new bt(new Object[16]);
        this.O = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve \'match parent\' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    @Override  // Qa
    public final void a() {
        this.f(true);
    }

    @Override  // Qa
    public final void b() {
        this.f(false);
    }

    @Override  // Qa
    public final void c() {
        a a0 = this.z;
        a0.K = true;
        HashMap hashMap0 = this.E;
        for(Object object0: hashMap0.values()) {
            hb hb0 = ((Cn)object0).c;
            if(hb0 != null) {
                hb0.l();
            }
        }
        a0.I();
        a0.K = false;
        hashMap0.clear();
        this.F.clear();
        this.N = 0;
        this.M = 0;
        this.I.clear();
        this.e();
    }

    public final void d(int v) {
        boolean z1;
        boolean z = false;
        this.M = 0;
        int v1 = ((Ys)this.z.o()).z.B - this.N - 1;
        if(v <= v1) {
            this.J.clear();
            if(v <= v1) {
                for(int v2 = v; true; ++v2) {
                    a a0 = (a)((Ys)this.z.o()).get(v2);
                    Object object0 = ((Cn)this.E.get(a0)).a;
                    this.J.z.add(object0);
                    if(v2 == v1) {
                        break;
                    }
                }
            }
            this.B.c(this.J);
            ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
            try {
                ZD zD1 = zD0.j();
                z1 = false;
                try {
                    while(v1 >= v) {
                        a a1 = (a)((Ys)this.z.o()).get(v1);
                        Cn cn0 = (Cn)this.E.get(a1);
                        Object object1 = cn0.a;
                        if(this.J.z.contains(object1)) {
                            ++this.M;
                            if(((Boolean)cn0.f.getValue()).booleanValue()) {
                                a1.W.o.J = 3;
                                zn zn0 = a1.W.p;
                                if(zn0 != null) {
                                    zn0.H = 3;
                                }
                                cn0.f.setValue(Boolean.FALSE);
                                z1 = true;
                            }
                        }
                        else {
                            a a2 = this.z;
                            a2.K = true;
                            this.E.remove(a1);
                            hb hb0 = cn0.c;
                            if(hb0 != null) {
                                hb0.l();
                            }
                            this.z.J(v1, 1);
                            a2.K = false;
                        }
                        this.F.remove(object1);
                        --v1;
                    }
                }
                finally {
                    ZD.p(zD1);
                }
            }
            finally {
                zD0.c();
            }
        }
        else {
            z1 = false;
        }
        if(z1) {
            synchronized(gE.b) {
                Gk gk0 = ((Aj)gE.i.get()).h;
                if(gk0 != null && gk0.e()) {
                    z = true;
                }
            }
            if(z) {
                gE.a();
            }
        }
        this.e();
    }

    public final void e() {
        int v = ((Ys)this.z.o()).z.B;
        HashMap hashMap0 = this.E;
        if(hashMap0.size() != v) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap0.size() + ") and the children count on the SubcomposeLayout (" + v + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if(v - this.M - this.N < 0) {
            throw new IllegalArgumentException(("Incorrect state. Total children " + v + ". Reusable children " + this.M + ". Precomposed children " + this.N).toString());
        }
        HashMap hashMap1 = this.I;
        if(hashMap1.size() != this.N) {
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.N + ". Map size " + hashMap1.size()).toString());
        }
    }

    public final void f(boolean z) {
        this.N = 0;
        this.I.clear();
        a a0 = this.z;
        int v1 = ((Ys)a0.o()).z.B;
        if(this.M != v1) {
            this.M = v1;
            ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
            try {
                ZD zD1 = zD0.j();
                try {
                    for(int v = 0; v < v1; ++v) {
                        a a1 = (a)((Ys)a0.o()).get(v);
                        Cn cn0 = (Cn)this.E.get(a1);
                        if(cn0 != null && ((Boolean)cn0.f.getValue()).booleanValue()) {
                            a1.W.o.J = 3;
                            zn zn0 = a1.W.p;
                            if(zn0 != null) {
                                zn0.H = 3;
                            }
                            if(z) {
                                hb hb0 = cn0.c;
                                if(hb0 != null) {
                                    hb0.k();
                                }
                                cn0.f = ol.G(Boolean.FALSE, B1.j0);
                            }
                            else {
                                cn0.f.setValue(Boolean.FALSE);
                            }
                            cn0.a = Lm.o;
                        }
                    }
                }
                finally {
                    ZD.p(zD1);
                }
            }
            finally {
                zD0.c();
            }
            this.F.clear();
        }
        this.e();
    }

    public final GF g(Object object0, dj dj0) {
        a a0 = this.z;
        if(!a0.B()) {
            return new In();  // initializer: Ljava/lang/Object;-><init>()V
        }
        this.e();
        if(!this.F.containsKey(object0)) {
            this.K.remove(object0);
            HashMap hashMap0 = this.I;
            a a1 = hashMap0.get(object0);
            if(a1 == null) {
                a1 = this.j(object0);
                if(a1 == null) {
                    int v2 = ((Ys)a0.o()).z.B;
                    a a2 = new a(2, 0, true);
                    a0.K = true;
                    a0.v(v2, a2);
                    a0.K = false;
                    ++this.N;
                    a1 = a2;
                }
                else {
                    int v = ((Ys)a0.o()).z.i(a1);
                    int v1 = ((Ys)a0.o()).z.B;
                    a0.K = true;
                    a0.F(v, v1, 1);
                    a0.K = false;
                    ++this.N;
                }
                hashMap0.put(object0, a1);
            }
            this.h(a1, object0, dj0);
        }
        return new Jn(this, object0);
    }

    public final void h(a a0, Object object0, dj dj0) {
        boolean z;
        HashMap hashMap0 = this.E;
        Cn cn0 = hashMap0.get(a0);
        if(cn0 == null) {
            cn0 = new Cn();  // initializer: Ljava/lang/Object;-><init>()V
            cn0.a = object0;
            cn0.b = Oa.a;
            cn0.c = null;
            cn0.f = ol.G(Boolean.TRUE, B1.j0);
            hashMap0.put(a0, cn0);
        }
        hb hb0 = cn0.c;
        if(hb0 == null) {
            z = true;
        }
        else {
            synchronized(hb0.C) {
                z = hb0.L.z > 0;
            }
        }
        if(cn0.b != dj0 || z || cn0.d) {
            cn0.b = dj0;
            ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
            int v = FIN.finallyOpen$NT();
            ZD zD1 = zD0.j();
            try {
                a a1 = this.z;
                a1.K = true;
                dj dj1 = cn0.b;
                hb hb1 = cn0.c;
                eb eb0 = this.A;
                if(eb0 != null) {
                    cn0.c = Kn.i(hb1, a0, cn0.e, eb0, new Ca(-1750409193, true, new u1(cn0, dj1, 5)));
                    cn0.e = false;
                    a1.K = false;
                    FIN.finallyCodeBegin$NT(v);
                    zD0.c();
                    FIN.finallyCodeEnd$NT(v);
                    cn0.d = false;
                    return;
                }
            }
            finally {
                ZD.p(zD1);
            }
            throw new IllegalStateException("parent composition reference not set");
        }
    }

    public static hb i(hb hb0, a a0, boolean z, eb eb0, Ca ca0) {
        if(hb0 == null || hb0.P) {
            hb0 = new hb(eb0, new X4(a0));
        }
        if(!z) {
            hb0.j(ca0);
            return hb0;
        }
        cb cb0 = hb0.O;
        cb0.y = 100;
        cb0.x = true;
        hb0.j(ca0);
        if(cb0.E || cb0.y != 100) {
            throw new IllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        cb0.y = -1;
        cb0.x = false;
        return hb0;
    }

    public final a j(Object object0) {
        HashMap hashMap0;
        int v4;
        a a0 = null;
        if(this.M == 0) {
            return null;
        }
        a a1 = this.z;
        int v = ((Ys)a1.o()).z.B - this.N;
        int v1 = v - this.M;
        int v2 = v - 1;
        int v3;
        for(v3 = v2; true; --v3) {
            v4 = -1;
            hashMap0 = this.E;
            if(v3 < v1) {
                break;
            }
            if(((Cn)hashMap0.get(((a)((Ys)a1.o()).get(v3)))).a.equals(object0)) {
                v4 = v3;
                break;
            }
        }
        if(v4 == -1) {
            while(v2 >= v1) {
                Cn cn0 = (Cn)hashMap0.get(((a)((Ys)a1.o()).get(v2)));
                if(cn0.a != Lm.o && !this.B.f(object0, cn0.a)) {
                    --v2;
                    continue;
                }
                cn0.a = object0;
                v3 = v2;
                v4 = v3;
                goto label_28;
            }
            v3 = v2;
        }
    label_28:
        if(v4 != -1) {
            if(v3 != v1) {
                a1.K = true;
                a1.F(v3, v1, 1);
                a1.K = false;
            }
            --this.M;
            a0 = (a)((Ys)a1.o()).get(v1);
            Cn cn1 = (Cn)hashMap0.get(a0);
            cn1.f = ol.G(Boolean.TRUE, B1.j0);
            cn1.e = true;
            cn1.d = true;
        }
        return a0;
    }
}

