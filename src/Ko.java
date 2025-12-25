import androidx.compose.ui.node.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

public final class Ko implements LB {
    public boolean a;
    public Co b;
    public final Eo c;
    public final Wv d;
    public final Ns e;
    public float f;
    public se g;
    public final de h;
    public final boolean i;
    public int j;
    public go k;
    public boolean l;
    public a m;
    public final Fo n;
    public final H5 o;
    public final vo p;
    public final U6 q;
    public long r;
    public final fo s;
    public final Wv t;
    public final Wv u;
    public final Wv v;
    public final r1 w;
    public Ob x;
    public H4 y;
    public static final G7 z;

    static {
        O o0 = new O(Ul.Q);
        qJ.o(1, ni.I);
        Ko.z = new G7(o0, 21, ni.I);
    }

    public Ko(int v, int v1) {
        this.c = new Eo(v, v1);
        this.d = ol.G(No.b, B1.Y);
        this.e = new Ns();
        this.g = new te(1.0f, 1.0f);
        this.h = new de(new H1(16, this));
        this.i = true;
        this.j = -1;
        this.n = new Fo(this);
        this.o = new H5();  // initializer: Ljava/lang/Object;-><init>()V
        vo vo0 = new vo();  // initializer: Ljava/lang/Object;-><init>()V
        vo0.a = new LinkedHashMap();
        vo0.c = new LinkedHashSet();
        vo0.d = new ArrayList();
        vo0.e = new ArrayList();
        vo0.f = new ArrayList();
        vo0.g = new ArrayList();
        this.p = vo0;
        this.q = new U6(1);
        this.r = Fd.e(0, 0, 15);
        this.s = new fo();
        this.t = ol.G(Boolean.FALSE, B1.j0);
        this.u = ol.G(Boolean.FALSE, B1.j0);
        this.v = ol.G(PJ.a, B1.Y);
        this.w = new r1(16, false);
        I4 i40 = new I4(0.0f);
        this.y = new H4(iK.a, 0.0f, i40, 0x8000000000000000L, 0x8000000000000000L, false);
    }

    @Override  // LB
    public final boolean a() {
        return ((Boolean)this.t.getValue()).booleanValue();
    }

    @Override  // LB
    public final float b(float f) {
        return this.h.b(f);
    }

    @Override  // LB
    public final boolean c() {
        return ((Boolean)this.u.getValue()).booleanValue();
    }

    @Override  // LB
    public final boolean d() {
        return this.h.d();
    }

    @Override  // LB
    public final Object e(dt dt0, dj dj0, Qb qb0) {
        Ko ko0;
        Go go0;
        if(qb0 instanceof Go) {
            go0 = (Go)qb0;
            int v = go0.H;
            if((v & 0x80000000) == 0) {
                go0 = new Go(this, qb0);
            }
            else {
                go0.H = v ^ 0x80000000;
            }
        }
        else {
            go0 = new Go(this, qb0);
        }
        Object object0 = go0.F;
        Fc fc0 = Fc.z;
        switch(go0.H) {
            case 0: {
                Lk.M0(object0);
                go0.C = this;
                go0.D = dt0;
                go0.E = dj0;
                go0.H = 1;
                if(this.o.f(go0) == fc0) {
                    return fc0;
                }
                ko0 = this;
                break;
            }
            case 1: {
                dj0 = go0.E;
                dt0 = go0.D;
                ko0 = go0.C;
                Lk.M0(object0);
                break;
            }
            case 2: {
                Lk.M0(object0);
                return PJ.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        go0.C = null;
        go0.D = null;
        go0.E = null;
        go0.H = 2;
        return ko0.h.e(dt0, dj0, go0) == fc0 ? fc0 : PJ.a;
    }

    public final void f(Co co0, boolean z, boolean z1) {
        boolean z2 = true;
        if(!z && this.a) {
            this.b = co0;
            return;
        }
        if(z) {
            this.a = true;
        }
        Do do0 = co0.a;
        Eo eo0 = this.c;
        if(z1) {
            int v = co0.b;
            if(((float)v) >= 0.0f) {
                ((Uv)eo0.c).h(v);
                goto label_34;
            }
            eo0.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + v + ')').toString());
        }
        else {
            eo0.getClass();
            eo0.d = do0 == null ? null : do0.h;
            if(eo0.a || co0.j > 0) {
                eo0.a = true;
                int v1 = co0.b;
                if(((float)v1) < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + v1 + ')').toString());
                }
                eo0.c((do0 == null ? 0 : do0.a), v1);
            }
            if(this.j != -1) {
                Object object0 = co0.g;
                if(!((Collection)object0).isEmpty()) {
                    int v2 = this.l ? ((Do)F9.U(((List)object0))).a + 1 : ((Do)F9.O(((List)object0))).a - 1;
                    if(this.j != v2) {
                        this.j = -1;
                        go go0 = this.k;
                        if(go0 != null) {
                            go0.cancel();
                        }
                        this.k = null;
                    }
                }
            }
        }
    label_34:
        if((do0 == null ? 0 : do0.a) == 0 && co0.b == 0) {
            z2 = false;
        }
        this.u.setValue(Boolean.valueOf(z2));
        this.t.setValue(Boolean.valueOf(co0.c));
        this.f -= co0.d;
        this.d.setValue(co0);
        if(z) {
            float f = this.g.O(No.a);
            float f1 = co0.e;
            if(f1 > f) {
                ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
                try {
                    ZD zD1 = zD0.j();
                    try {
                        float f2 = ((Number)this.y.A.getValue()).floatValue();
                        H4 h40 = this.y;
                        if(h40.E) {
                            long v5 = h40.C;
                            long v6 = h40.D;
                            I4 i40 = new I4(((I4)h40.B).a);
                            this.y = new H4(h40.z, ((float)(f2 - f1)), i40, v5, v6, true);
                            Ob ob0 = this.x;
                            if(ob0 != null) {
                                qJ.O(ob0, null, 0, new Io(this, null), 3);
                            }
                        }
                        else {
                            this.y = new H4(iK.a, ((float)(-f1)), null, 60);
                            Ob ob1 = this.x;
                            if(ob1 != null) {
                                qJ.O(ob1, null, 0, new Jo(this, null), 3);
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
            }
        }
    }

    public final void g(float f, Co co0) {
        ho ho0;
        if(!this.i) {
            return;
        }
        if(!((Collection)co0.g).isEmpty()) {
            boolean z = Float.compare(f, 0.0f) < 0;
            int v = z ? ((Do)F9.U(((List)co0.g))).a + 1 : ((Do)F9.O(((List)co0.g))).a - 1;
            if(v != this.j && v >= 0 && v < co0.j) {
                if(this.l != z) {
                    go go0 = this.k;
                    if(go0 != null) {
                        go0.cancel();
                    }
                }
                this.l = z;
                this.j = v;
                long v1 = this.r;
                io io0 = (io)this.w.A;
                if(io0 == null) {
                    ho0 = B1.Q;
                }
                else {
                    ho0 = new ho(v1, v);
                    io0.D.b(ho0);
                    if(!io0.G) {
                        io0.G = true;
                        io0.C.post(io0);
                    }
                }
                this.k = ho0;
            }
        }
    }
}

