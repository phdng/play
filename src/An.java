import androidx.compose.ui.node.a;
import java.util.List;

public final class An extends Sw implements I1, Rr {
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public long L;
    public bj M;
    public float N;
    public boolean O;
    public Object P;
    public boolean Q;
    public boolean R;
    public final wn S;
    public final bt T;
    public boolean U;
    public boolean V;
    public final K W;
    public float X;
    public boolean Y;
    public bj Z;
    public long a0;
    public float b0;
    public final j2 c0;
    public final Bn d0;

    public An(Bn bn0) {
        this.d0 = bn0;
        super();
        this.F = 0x7FFFFFFF;
        this.G = 0x7FFFFFFF;
        this.J = 3;
        this.L = Il.b;
        this.O = true;
        this.S = new wn(this, 0);
        this.T = new bt(new An[16]);
        this.U = true;
        this.W = new K(17, this);
        this.a0 = Il.b;
        this.c0 = new j2(bn0, 10, this);
    }

    @Override  // Rr
    public final int A(int v) {
        this.s0();
        return this.d0.a().A(v);
    }

    @Override  // I1
    public final vl E() {
        return (vl)this.d0.a.V.c;
    }

    @Override  // I1
    public final void J() {
        a.O(this.d0.a, false, 3);
    }

    @Override  // Rr
    public final int M(int v) {
        this.s0();
        return this.d0.a().M(v);
    }

    @Override  // Rr
    public final int P(int v) {
        this.s0();
        return this.d0.a().P(v);
    }

    @Override  // Sw
    public final int V(ek ek0) {
        Bn bn0 = this.d0;
        a a0 = bn0.a.q();
        wn wn0 = this.S;
        if((a0 == null ? 0 : a0.W.c) == 1) {
            wn0.c = true;
        }
        else {
            a a1 = bn0.a.q();
            if((a1 == null ? 0 : a1.W.c) == 3) {
                wn0.d = true;
            }
        }
        this.K = true;
        int v = bn0.a().V(ek0);
        this.K = false;
        return v;
    }

    @Override  // Sw
    public final int W() {
        return this.d0.a().W();
    }

    @Override  // Sw
    public final int X() {
        return this.d0.a().X();
    }

    @Override  // Rr
    public final Sw b(long v) {
        Bn bn0 = this.d0;
        a a0 = bn0.a;
        if(a0.f0 == 3) {
            a0.e();
        }
        a a1 = bn0.a;
        if(cl.F(a1)) {
            bn0.p.H = 3;
            bn0.p.b(v);
        }
        a a2 = a1.q();
        if(a2 == null) {
            this.J = 3;
        }
        else {
            if(this.J != 3 && !a1.U) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int v1 = 2;
            Bn bn1 = a2.W;
            int v2 = C4.v(bn1.c);
            if(v2 == 0) {
                v1 = 1;
            }
            else if(v2 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent\'s measure or layout block. Parents state is " + C4.w(bn1.c));
            }
            this.J = v1;
        }
        this.v0(v);
        return this;
    }

    @Override  // Sw
    public final void b0(long v, float f, bj bj0) {
        Zp zp0;
        this.R = true;
        Bn bn0 = this.d0;
        if(!Il.a(v, this.L)) {
            if(bn0.m || bn0.l) {
                bn0.e = true;
            }
            this.q0();
        }
        if(cl.F(bn0.a)) {
            Jt jt0 = bn0.a().J;
            a a0 = bn0.a;
            if(jt0 == null) {
                zp0 = new Zp(1, ((n2)Wl.P(a0)));
            }
            else {
                zp0 = jt0.G;
                if(zp0 == null) {
                    zp0 = new Zp(1, ((n2)Wl.P(a0)));
                }
            }
            zn zn0 = bn0.p;
            a a1 = a0.q();
            if(a1 != null) {
                a1.W.j = 0;
            }
            zn0.G = 0x7FFFFFFF;
            Zp.c(zp0, zn0, ((int)(v >> 0x20)), ((int)(0xFFFFFFFFL & v)));
        }
        if(bn0.p != null && !bn0.p.J) {
            throw new IllegalArgumentException("Error: Placement happened before lookahead.");
        }
        this.u0(v, f, bj0);
    }

    @Override  // I1
    public final wn c() {
        return this.S;
    }

    @Override  // Rr
    public final int e(int v) {
        this.s0();
        return this.d0.a().e(v);
    }

    public final List h0() {
        Bn bn0 = this.d0;
        bn0.a.X();
        bt bt0 = this.T;
        if(!this.U) {
            return bt0.e();
        }
        a a0 = bn0.a;
        bt bt1 = a0.t();
        int v = bt1.B;
        if(v > 0) {
            Object[] arr_object = bt1.z;
            int v1 = 0;
            while(true) {
                a a1 = (a)arr_object[v1];
                if(bt0.B <= v1) {
                    bt0.b(a1.W.o);
                }
                else {
                    bt0.o(v1, a1.W.o);
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        bt0.n(((Ys)a0.m()).z.B, bt0.B);
        this.U = false;
        return bt0.e();
    }

    @Override  // I1
    public final I1 i() {
        a a0 = this.d0.a.q();
        if(a0 != null) {
            Bn bn0 = a0.W;
            if(bn0 != null) {
                return bn0.o;
            }
        }
        return null;
    }

    public final void i0() {
        boolean z = this.Q;
        this.Q = true;
        a a0 = this.d0.a;
        if(!z) {
            Bn bn0 = a0.W;
            if(bn0.d) {
                a.O(a0, true, 2);
            }
            else if(bn0.g) {
                a.M(a0, true, 2);
            }
        }
        Jt jt0 = (Jt)a0.V.d;
        Jt jt1 = ((vl)a0.V.c).I;
        while(!Jk.j(jt0, jt1) && jt0 != null) {
            if(jt0.Y) {
                jt0.M0();
            }
            jt0 = jt0.I;
        }
        bt bt0 = a0.t();
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                a a1 = (a)arr_object[v1];
                if(a1.r() != 0x7FFFFFFF) {
                    a1.W.o.i0();
                    a.P(a1);
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    @Override  // I1
    public final void j() {
        boolean z;
        this.V = true;
        wn wn0 = this.S;
        wn0.h();
        Bn bn0 = this.d0;
        a a0 = bn0.a;
        if(bn0.e) {
            bt bt0 = a0.t();
            int v = bt0.B;
            if(v > 0) {
                Object[] arr_object = bt0.z;
                int v1 = 0;
                while(true) {
                    a a1 = (a)arr_object[v1];
                    Bn bn1 = a1.W;
                    if(bn1.d) {
                        An an0 = bn1.o;
                        if(an0.J == 1) {
                            xb xb0 = an0.H ? new xb(an0.C) : null;
                            if(xb0 == null) {
                                z = false;
                            }
                            else {
                                if(a1.f0 == 3) {
                                    a1.e();
                                }
                                z = a1.W.o.v0(xb0.a);
                            }
                            if(z) {
                                a.O(a0, false, 3);
                            }
                        }
                    }
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
        if(bn0.f || !this.K && !this.E().F && bn0.e) {
            bn0.e = false;
            int v2 = bn0.c;
            bn0.c = 3;
            bn0.d(false);
            Ft ft0 = ((n2)Wl.P(a0)).W;
            ft0.e(a0, ((ni)ft0.f), this.W);
            bn0.c = v2;
            if(this.E().F && bn0.l) {
                this.requestLayout();
            }
            bn0.f = false;
        }
        if(wn0.d) {
            wn0.e = true;
        }
        if(wn0.b && wn0.e()) {
            wn0.g();
        }
        this.V = false;
    }

    @Override  // I1
    public final boolean l() {
        return this.Q;
    }

    public final void o0() {
        if(this.Q) {
            int v = 0;
            this.Q = false;
            bt bt0 = this.d0.a.t();
            int v1 = bt0.B;
            if(v1 > 0) {
                Object[] arr_object = bt0.z;
                while(true) {
                    ((a)arr_object[v]).W.o.o0();
                    ++v;
                    if(v >= v1) {
                        break;
                    }
                }
            }
        }
    }

    @Override  // Sw, Rr
    public final Object q() {
        return this.P;
    }

    public final void q0() {
        Bn bn0 = this.d0;
        if(bn0.n > 0) {
            bt bt0 = bn0.a.t();
            int v = bt0.B;
            if(v > 0) {
                Object[] arr_object = bt0.z;
                int v1 = 0;
                while(true) {
                    a a0 = (a)arr_object[v1];
                    Bn bn1 = a0.W;
                    if((bn1.l || bn1.m) && !bn1.e) {
                        a0.N(false);
                    }
                    bn1.o.q0();
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
    }

    @Override  // I1
    public final void requestLayout() {
        this.d0.a.N(false);
    }

    public final void s0() {
        a.O(this.d0.a, false, 3);
        a a0 = this.d0.a;
        a a1 = a0.q();
        if(a1 != null && a0.f0 == 3) {
            int v = 2;
            int v1 = C4.v(a1.W.c);
            if(v1 == 0) {
                v = 1;
            }
            else if(v1 != 2) {
                v = a1.f0;
            }
            a0.f0 = v;
        }
    }

    @Override  // I1
    public final void t(H1 h10) {
        bt bt0 = this.d0.a.t();
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                h10.n(((a)arr_object[v1]).W.o);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void t0() {
        this.Y = true;
        a a0 = this.d0.a.q();
        float f = this.E().T;
        Ft ft0 = this.d0.a.V;
        for(Jt jt0 = (Jt)ft0.d; jt0 != ((vl)ft0.c); jt0 = ((sn)jt0).I) {
            f += ((sn)jt0).T;
        }
        if(f != this.X) {
            this.X = f;
            if(a0 != null) {
                a0.H();
            }
            if(a0 != null) {
                a0.w();
            }
        }
        if(!this.Q) {
            if(a0 != null) {
                a0.w();
            }
            this.i0();
            if(this.E && a0 != null) {
                a0.N(false);
            }
        }
        if(a0 == null) {
            this.G = 0;
        }
        else if(!this.E) {
            Bn bn0 = a0.W;
            if(bn0.c == 3) {
                if(this.G != 0x7FFFFFFF) {
                    throw new IllegalStateException("Place was called on a node which was placed already");
                }
                this.G = bn0.k;
                ++bn0.k;
            }
        }
        this.j();
    }

    public final void u0(long v, float f, bj bj0) {
        Bn bn0 = this.d0;
        a a0 = bn0.a;
        if(a0.e0) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        bn0.c = 3;
        this.L = v;
        this.N = f;
        this.M = bj0;
        this.I = true;
        this.Y = false;
        rv rv0 = Wl.P(a0);
        if(bn0.e || !this.Q) {
            this.S.g = false;
            bn0.c(false);
            this.Z = bj0;
            this.a0 = v;
            this.b0 = f;
            ((n2)rv0).W.e(bn0.a, ((ni)((n2)rv0).W.g), this.c0);
            this.Z = null;
        }
        else {
            Jt jt0 = bn0.a();
            jt0.S0(((long)(((int)(v & 0xFFFFFFFFL)) + ((int)(jt0.D & 0xFFFFFFFFL)))) & 0xFFFFFFFFL | ((long)(((int)(v >> 0x20)) + ((int)(jt0.D >> 0x20)))) << 0x20, f, bj0);
            this.t0();
        }
        bn0.c = 5;
    }

    public final boolean v0(long v) {
        Bn bn0 = this.d0;
        a a0 = bn0.a;
        if(a0.e0) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        rv rv0 = Wl.P(a0);
        a a1 = bn0.a;
        a a2 = a1.q();
        boolean z = true;
        a1.U = a1.U || a2 != null && a2.U;
        if(!a1.W.d && xb.b(this.C, v)) {
            ((n2)rv0).j(a1, false);
            a1.S();
            return false;
        }
        this.S.f = false;
        bt bt0 = a1.t();
        int v1 = bt0.B;
        if(v1 > 0) {
            Object[] arr_object = bt0.z;
            int v2 = 0;
            while(true) {
                ((a)arr_object[v2]).W.o.S.c = false;
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        this.H = true;
        long v3 = bn0.a().B;
        this.g0(v);
        if(bn0.c != 5) {
            throw new IllegalStateException("layout state is not idle before measure starts");
        }
        bn0.c = 1;
        bn0.d = false;
        bn0.q = v;
        Ft ft0 = ((n2)Wl.P(a1)).W;
        ft0.e(a1, ((ni)ft0.d), bn0.r);
        if(bn0.c == 1) {
            bn0.e = true;
            bn0.f = true;
            bn0.c = 5;
        }
        if(Pl.a(bn0.a().B, v3) && bn0.a().z == this.z && bn0.a().A == this.A) {
            z = false;
        }
        this.f0(pl.a(bn0.a().z, bn0.a().A));
        return z;
    }
}

