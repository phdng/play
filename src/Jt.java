import android.view.View;
import androidx.compose.ui.node.a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;

public abstract class Jt extends Yp implements Rr, in, sv {
    public final a H;
    public Jt I;
    public Jt J;
    public boolean K;
    public boolean L;
    public bj M;
    public se N;
    public jn O;
    public float P;
    public Vr Q;
    public LinkedHashMap R;
    public long S;
    public float T;
    public Ss U;
    public fn V;
    public final H1 W;
    public final K X;
    public boolean Y;
    public qv Z;
    public static final Fz a0;
    public static final fn b0;
    public static final float[] c0;
    public static final Qm d0;
    public static final Qm e0;

    static {
        Fz fz0 = new Fz();  // initializer: Ljava/lang/Object;-><init>()V
        fz0.A = 1.0f;
        fz0.B = 1.0f;
        fz0.C = 1.0f;
        fz0.G = Ej.a;
        fz0.H = Ej.a;
        fz0.L = 8.0f;
        fz0.M = SI.a;
        fz0.N = Fd.i;
        fz0.P = 0;
        fz0.Q = new te(1.0f, 1.0f);
        Jt.a0 = fz0;
        Jt.b0 = new fn();
        Jt.c0 = Qr.a();
        Jt.d0 = new Qm(8);
        Jt.e0 = new Qm(9);
    }

    public Jt(a a0) {
        this.H = a0;
        this.N = a0.Q;
        this.O = a0.R;
        this.P = 0.8f;
        this.S = Il.b;
        this.W = new H1(19, this);
        this.X = new K(23, this);
    }

    public final void A0(W7 w70, q3 q30) {
        float f = ((float)(((int)(this.B >> 0x20)))) - 0.5f;
        float f1 = ((float)(((int)(this.B & 0xFFFFFFFFL)))) - 0.5f;
        w70.getClass();
        w70.l(0.5f, 0.5f, f, f1, q30);
    }

    public final void B0(W7 w70) {
        is is0 = this.I0(4);
        if(is0 == null) {
            this.R0(w70);
            return;
        }
        this.H.getClass();
        n2 n20 = (n2)Wl.P(this.H);
        long v = pl.S(this.B);
        xn xn0 = n20.C;
        xn0.getClass();
        bt bt0 = null;
        while(is0 != null) {
            if(is0 instanceof Kf) {
                xn0.c(w70, v, this, ((Kf)is0));
            }
            else if((is0.B & 4) != 0 && is0 instanceof ke) {
                is is1 = ((ke)is0).N;
                int v1 = 0;
                while(is1 != null) {
                    if((is1.B & 4) != 0) {
                        ++v1;
                        if(v1 == 1) {
                            is0 = is1;
                        }
                        else {
                            if(bt0 == null) {
                                bt0 = new bt(new is[16]);
                            }
                            if(is0 != null) {
                                bt0.b(is0);
                                is0 = null;
                            }
                            bt0.b(is1);
                        }
                    }
                    is1 = is1.E;
                }
                if(v1 != 1) {
                    goto label_32;
                }
                continue;
            }
        label_32:
            is0 = Lm.o(bt0);
        }
    }

    public abstract void C0();

    public final Jt D0(Jt jt0) {
        a a0 = jt0.H;
        a a1 = this.H;
        if(a0 == a1) {
            is is0 = jt0.H0();
            is is1 = this.H0().z;
            if(!is1.L) {
                throw new IllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for(is is2 = is1.D; is2 != null; is2 = is2.D) {
                if((is2.B & 2) != 0 && is2 == is0) {
                    return jt0;
                }
            }
            return this;
        }
        while(a0.J > a1.J) {
            a0 = a0.q();
        }
        a a2;
        for(a2 = a1; a2.J > a0.J; a2 = a2.q()) {
        }
        while(a0 != a2) {
            a0 = a0.q();
            a2 = a2.q();
            if(a0 == null || a2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
            if(false) {
                break;
            }
        }
        if(a2 == a1) {
            return this;
        }
        return a0 != jt0.H ? ((vl)a0.V.c) : jt0;
    }

    public final long E0(long v) {
        long v1 = this.S;
        long v2 = pl.d(Wt.d(v) - ((float)(((int)(v1 >> 0x20)))), Wt.e(v) - ((float)(((int)(v1 & 0xFFFFFFFFL)))));
        return this.Z == null ? v2 : this.Z.d(v2, true);
    }

    public abstract aq F0();

    public final long G0() {
        return this.N.G(this.H.S.e());
    }

    public abstract is H0();

    public final is I0(int v) {
        is is1;
        is is0 = this.H0();
        if(Lk.B0(v)) {
            is1 = this.J0(true);
        label_7:
            while(is1 != null && (is1.C & v) != 0) {
                if((is1.B & v) != 0) {
                    return is1;
                }
                if(is1 == is0) {
                    break;
                }
                is1 = is1.E;
            }
        }
        else {
            is0 = is0.D;
            if(is0 != null) {
                is1 = this.J0(false);
                goto label_7;
            }
        }
        return null;
    }

    public final is J0(boolean z) {
        Ft ft0 = this.H.V;
        if(((Jt)ft0.d) == this) {
            return (is)ft0.f;
        }
        if(z) {
            Jt jt0 = this.J;
            if(jt0 != null) {
                is is0 = jt0.H0();
                return is0 == null ? null : is0.E;
            }
            return null;
        }
        return this.J == null ? null : this.J.H0();
    }

    public final void K0(Qm qm0, long v, bk bk0, boolean z, boolean z1) {
        is is0 = this.I0(qm0.j());
        if(pl.F(v) && (this.Z == null || !this.L || this.Z.l(v))) {
            if(is0 == null) {
                this.L0(qm0, v, bk0, z, z1);
                return;
            }
            float f1 = Wt.d(v);
            float f2 = Wt.e(v);
            if(f1 >= 0.0f && f2 >= 0.0f && f1 < ((float)this.X()) && f2 < ((float)this.W())) {
                bk0.c(is0, -1.0f, z1, new Ht(this, is0, qm0, v, bk0, z, z1));
                return;
            }
            float f3 = z ? this.y0(v, this.G0()) : Infinityf;
            if(!Float.isInfinite(f3) && !Float.isNaN(f3) && (bk0.B == G9.F(bk0) || qJ.w(bk0.a(), Pr.d(f3, z1)) > 0)) {
                bk0.c(is0, f3, z1, new It(this, is0, qm0, v, bk0, z, z1, f3, 0));
                return;
            }
            this.V0(is0, qm0, v, bk0, z, z1, f3);
        }
        else if(z) {
            float f = this.y0(v, this.G0());
            if(!Float.isInfinite(f) && !Float.isNaN(f) && (bk0.B == G9.F(bk0) || qJ.w(bk0.a(), Pr.d(f, false)) > 0)) {
                if(is0 == null) {
                    this.L0(qm0, v, bk0, true, false);
                    return;
                }
                bk0.c(is0, f, false, new It(this, is0, qm0, v, bk0, true, false, f, 0));
            }
        }
    }

    public void L0(Qm qm0, long v, bk bk0, boolean z, boolean z1) {
        Jt jt0 = this.I;
        if(jt0 != null) {
            jt0.K0(qm0, jt0.E0(v), bk0, z, z1);
        }
    }

    public final void M0() {
        qv qv0 = this.Z;
        if(qv0 != null) {
            qv0.invalidate();
            return;
        }
        Jt jt0 = this.J;
        if(jt0 != null) {
            jt0.M0();
        }
    }

    public final boolean N0() {
        if(this.Z != null && this.P <= 0.0f) {
            return true;
        }
        return this.J == null ? false : this.J.N0();
    }

    public final void O0() {
        Bn bn0 = this.H.W;
        int v = bn0.a.W.c;
        if(v == 3 || v == 4) {
            if(bn0.o.V) {
                bn0.d(true);
            }
            else {
                bn0.c(true);
            }
        }
        if(v == 4) {
            if(bn0.p != null && bn0.p.R) {
                bn0.d(true);
                return;
            }
            bn0.c(true);
        }
    }

    public final void P0() {
        is is0 = this.J0(true);
        if(is0 != null && (is0.z.C & 0x80) != 0) {
            ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
            try {
                ZD zD1 = zD0.j();
                try {
                    is is1 = this.H0();
                    is is2 = this.J0(true);
                    while(is2 != null && (is2.C & 0x80) != 0) {
                        if((is2.B & 0x80) != 0) {
                            bt bt0 = null;
                            is is3 = is2;
                            while(is3 != null) {
                                if(is3 instanceof gn) {
                                    ((gn)is3).z(this.B);
                                }
                                else if((is3.B & 0x80) != 0 && is3 instanceof ke) {
                                    is is4 = ((ke)is3).N;
                                    int v2 = 0;
                                    while(is4 != null) {
                                        if((is4.B & 0x80) != 0) {
                                            ++v2;
                                            if(v2 == 1) {
                                                is3 = is4;
                                            }
                                            else {
                                                if(bt0 == null) {
                                                    bt0 = new bt(new is[16]);
                                                }
                                                if(is3 != null) {
                                                    bt0.b(is3);
                                                    is3 = null;
                                                }
                                                bt0.b(is4);
                                            }
                                        }
                                        is4 = is4.E;
                                    }
                                    if(v2 != 1) {
                                        goto label_34;
                                    }
                                    continue;
                                }
                            label_34:
                                is3 = Lm.o(bt0);
                            }
                        }
                        if(is2 == is1) {
                            break;
                        }
                        is2 = is2.E;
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

    public final void Q0() {
        is is0 = this.H0();
        is is1 = this.J0(true);
        while(is1 != null && (is1.C & 0x80) != 0) {
            if((is1.B & 0x80) != 0) {
                is is2 = is1;
                bt bt0 = null;
                while(is2 != null) {
                    if(is2 instanceof gn) {
                        ((gn)is2).u(this);
                    }
                    else if((is2.B & 0x80) != 0 && is2 instanceof ke) {
                        is is3 = ((ke)is2).N;
                        int v = 0;
                        while(is3 != null) {
                            if((is3.B & 0x80) != 0) {
                                ++v;
                                if(v == 1) {
                                    is2 = is3;
                                }
                                else {
                                    if(bt0 == null) {
                                        bt0 = new bt(new is[16]);
                                    }
                                    if(is2 != null) {
                                        bt0.b(is2);
                                        is2 = null;
                                    }
                                    bt0.b(is3);
                                }
                            }
                            is3 = is3.E;
                        }
                        if(v != 1) {
                            goto label_28;
                        }
                        continue;
                    }
                label_28:
                    is2 = Lm.o(bt0);
                }
            }
            if(is1 == is0) {
                break;
            }
            is1 = is1.E;
        }
    }

    // Deobfuscation rating: LOW(20)
    @Override  // sv
    public final boolean R() {
        return this.Z != null && !this.K && this.H.B();
    }

    public abstract void R0(W7 arg1);

    public final void S0(long v, float f, bj bj0) {
        this.Z0(bj0, false);
        if(!Il.a(this.S, v)) {
            this.S = v;
            a a0 = this.H;
            a0.W.o.q0();
            qv qv0 = this.Z;
            if(qv0 == null) {
                Jt jt0 = this.J;
                if(jt0 != null) {
                    jt0.M0();
                }
            }
            else {
                qv0.e(v);
            }
            Yp.t0(this);
            n2 n20 = a0.H;
            if(n20 != null) {
                n20.x(a0);
            }
        }
        this.T = f;
    }

    public final void T0(Ss ss0, boolean z, boolean z1) {
        qv qv0 = this.Z;
        if(qv0 != null) {
            if(this.L) {
                if(z1) {
                    long v = this.G0();
                    float f = xD.d(v);
                    float f1 = xD.b(v);
                    ss0.a(-(f / 2.0f), -(f1 / 2.0f), ((float)(((int)(this.B >> 0x20)))) + f / 2.0f, ((float)(((int)(this.B & 0xFFFFFFFFL)))) + f1 / 2.0f);
                }
                else if(z) {
                    ss0.a(0.0f, 0.0f, ((float)(((int)(this.B >> 0x20)))), ((float)(((int)(this.B & 0xFFFFFFFFL)))));
                }
                if(ss0.b()) {
                    return;
                }
            }
            qv0.k(ss0, false);
        }
        float f2 = (float)(((int)(this.S >> 0x20)));
        ss0.a += f2;
        ss0.c += f2;
        float f3 = (float)(((int)(this.S & 0xFFFFFFFFL)));
        ss0.b += f3;
        ss0.d += f3;
    }

    public final void U0(Vr vr0) {
        Vr vr1 = this.Q;
        if(vr0 != vr1) {
            this.Q = vr0;
            a a0 = this.H;
            if(vr1 == null || vr0.a() != vr1.a() || vr0.b() != vr1.b()) {
                int v = vr0.a();
                int v1 = vr0.b();
                qv qv0 = this.Z;
                if(qv0 == null) {
                    Jt jt0 = this.J;
                    if(jt0 != null) {
                        jt0.M0();
                    }
                }
                else {
                    qv0.h(((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20);
                }
                this.f0(((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20);
                this.a1(false);
                is is0 = this.H0().D;
                if(is0 == null) {
                label_50:
                    n2 n20 = a0.H;
                    if(n20 != null) {
                        n20.x(a0);
                    }
                }
                else {
                    is is1 = this.J0(false);
                    while(true) {
                        if(is1 == null || (is1.C & 4) == 0) {
                            goto label_50;
                        }
                        if((is1.B & 4) != 0) {
                            is is2 = is1;
                            bt bt0 = null;
                            while(is2 != null) {
                                if(is2 instanceof Kf) {
                                    ((Kf)is2).g0();
                                }
                                else if((is2.B & 4) != 0 && is2 instanceof ke) {
                                    is is3 = ((ke)is2).N;
                                    int v2 = 0;
                                    while(is3 != null) {
                                        if((is3.B & 4) != 0) {
                                            ++v2;
                                            if(v2 == 1) {
                                                is2 = is3;
                                            }
                                            else {
                                                if(bt0 == null) {
                                                    bt0 = new bt(new is[16]);
                                                }
                                                if(is2 != null) {
                                                    bt0.b(is2);
                                                    is2 = null;
                                                }
                                                bt0.b(is3);
                                            }
                                        }
                                        is3 = is3.E;
                                    }
                                    if(v2 != 1) {
                                        goto label_45;
                                    }
                                    continue;
                                }
                            label_45:
                                is2 = Lm.o(bt0);
                            }
                        }
                        if(is1 != is0) {
                            is1 = is1.E;
                            continue;
                        }
                        goto label_50;
                    }
                }
            }
            if((this.R != null && !this.R.isEmpty() || !vr0.c().isEmpty()) && !Jk.j(vr0.c(), this.R)) {
                a0.W.o.S.f();
                LinkedHashMap linkedHashMap0 = this.R;
                if(linkedHashMap0 == null) {
                    linkedHashMap0 = new LinkedHashMap();
                    this.R = linkedHashMap0;
                }
                linkedHashMap0.clear();
                linkedHashMap0.putAll(vr0.c());
            }
        }
    }

    public final void V0(is is0, Qm qm0, long v, bk bk0, boolean z, boolean z1, float f) {
        if(is0 == null) {
            this.L0(qm0, v, bk0, z, z1);
            return;
        }
        if(qm0.z == 8) {
            bt bt0 = null;
            is is1 = is0;
            while(true) {
                int v1 = 0;
                if(is1 == null) {
                    break;
                }
                if(is1 instanceof wx) {
                    ((wx)is1).h0();
                }
                else if((is1.B & 16) != 0 && is1 instanceof ke) {
                    for(is is2 = ((ke)is1).N; is2 != null; is2 = is2.E) {
                        if((is2.B & 16) != 0) {
                            ++v1;
                            if(v1 == 1) {
                                is1 = is2;
                            }
                            else {
                                if(bt0 == null) {
                                    bt0 = new bt(new is[16]);
                                }
                                if(is1 != null) {
                                    bt0.b(is1);
                                    is1 = null;
                                }
                                bt0.b(is2);
                            }
                        }
                    }
                    if(v1 != 1) {
                        goto label_28;
                    }
                    continue;
                }
            label_28:
                is1 = Lm.o(bt0);
            }
        }
        this.V0(Jk.g(is0, qm0.j()), qm0, v, bk0, z, z1, f);
    }

    public static Jt W0(in in0) {
        bq bq0 = in0 instanceof bq ? ((bq)in0) : null;
        if(bq0 != null) {
            Jt jt0 = bq0.z.H;
            return jt0 == null ? ((Jt)in0) : jt0;
        }
        return (Jt)in0;
    }

    public final long X0(long v) {
        qv qv0 = this.Z;
        if(qv0 != null) {
            v = qv0.d(v, false);
        }
        long v1 = this.S;
        return pl.d(Wt.d(v) + ((float)(((int)(v1 >> 0x20)))), Wt.e(v) + ((float)(((int)(v1 & 0xFFFFFFFFL)))));
    }

    public final void Y0(Jt jt0, float[] arr_f) {
        if(!Jk.j(jt0, this)) {
            this.J.Y0(jt0, arr_f);
            if(!Il.a(this.S, Il.b)) {
                Qr.d(Jt.c0);
                Qr.f(Jt.c0, -((float)(((int)(this.S >> 0x20)))), -((float)(((int)(this.S & 0xFFFFFFFFL)))));
                Qr.e(arr_f, Jt.c0);
            }
            qv qv0 = this.Z;
            if(qv0 != null) {
                qv0.b(arr_f);
            }
        }
    }

    public final void Z0(bj bj0, boolean z) {
        bt bt0;
        a a0 = this.H;
        boolean z1 = z || this.M != bj0 || !Jk.j(this.N, a0.Q) || this.O != a0.R;
        this.M = bj0;
        this.N = a0.Q;
        this.O = a0.R;
        K k0 = this.X;
        Object object0 = null;
        if(!a0.B() || bj0 == null) {
            qv qv1 = this.Z;
            if(qv1 != null) {
                qv1.c();
                a0.Z = true;
                k0.c();
                if(this.H0().L) {
                    n2 n21 = a0.H;
                    if(n21 != null) {
                        n21.x(a0);
                    }
                }
            }
            this.Z = null;
            this.Y = false;
        }
        else {
            if(this.Z == null) {
                n2 n20 = (n2)Wl.P(a0);
                do {
                    Reference reference0 = ((ReferenceQueue)n20.K0.B).poll();
                    bt0 = (bt)n20.K0.A;
                    if(reference0 != null) {
                        bt0.l(reference0);
                    }
                }
                while(reference0 != null);
                while(bt0.k()) {
                    Object object1 = ((Reference)bt0.m(bt0.B - 1)).get();
                    if(object1 != null) {
                        object0 = object1;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                qv qv0 = (qv)object0;
                H1 h10 = this.W;
                if(qv0 != null) {
                    qv0.i(h10, k0);
                }
                else if(!n20.isHardwareAccelerated() || !n20.p0) {
                label_30:
                    if(n20.c0 == null) {
                        if(!WK.Q) {
                            ol.S(new View(n20.getContext()));
                        }
                        If if0 = WK.R ? new If(n20.getContext()) : new XK(n20.getContext());  // initializer: LIf;-><init>(Landroid/content/Context;)V
                        n20.c0 = if0;
                        n20.addView(if0);
                    }
                    qv0 = new WK(n20, n20.c0, h10, k0);
                }
                else {
                    try {
                        qv0 = new rz(n20, h10, k0);
                    }
                    catch(Throwable unused_ex) {
                        n20.p0 = false;
                        goto label_30;
                    }
                }
                qv0.h(this.B);
                qv0.e(this.S);
                this.Z = qv0;
                this.a1(true);
                a0.Z = true;
                k0.c();
                return;
            }
            if(z1) {
                this.a1(true);
            }
        }
    }

    @Override  // se
    public final float a() {
        return this.H.Q.a();
    }

    public final void a1(boolean z) {
        qv qv0 = this.Z;
        if(qv0 != null) {
            bj bj0 = this.M;
            if(bj0 == null) {
                throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock");
            }
            Fz fz0 = Jt.a0;
            fz0.c(1.0f);
            fz0.e(1.0f);
            fz0.b(1.0f);
            if(fz0.D != 0.0f) {
                fz0.z |= 8;
                fz0.D = 0.0f;
            }
            if(fz0.E != 0.0f) {
                fz0.z |= 16;
                fz0.E = 0.0f;
            }
            if(fz0.F != 0.0f) {
                fz0.z |= 0x20;
                fz0.F = 0.0f;
            }
            long v = Ej.a;
            if(!M9.d(fz0.G, v)) {
                fz0.z |= 0x40;
                fz0.G = v;
            }
            if(!M9.d(fz0.H, v)) {
                fz0.z |= 0x80;
                fz0.H = v;
            }
            if(fz0.I != 0.0f) {
                fz0.z |= 0x100;
                fz0.I = 0.0f;
            }
            if(fz0.J != 0.0f) {
                fz0.z |= 0x200;
                fz0.J = 0.0f;
            }
            if(fz0.K != 0.0f) {
                fz0.z |= 0x400;
                fz0.K = 0.0f;
            }
            if(fz0.L != 8.0f) {
                fz0.z |= 0x800;
                fz0.L = 8.0f;
            }
            fz0.h(SI.a);
            Qm qm0 = Fd.i;
            if(!Jk.j(fz0.N, qm0)) {
                fz0.z |= 0x2000;
                fz0.N = qm0;
            }
            if(fz0.O) {
                fz0.z |= 0x4000;
                fz0.O = false;
            }
            if(!Jk.j(null, null)) {
                fz0.z |= 0x20000;
            }
            if(!Lm.E(fz0.P, 0)) {
                fz0.z |= 0x8000;
                fz0.P = 0;
            }
            fz0.z = 0;
            a a0 = this.H;
            fz0.Q = a0.Q;
            n2 n20 = (n2)Wl.P(a0);
            K k0 = new K(24, bj0);
            n20.W.e(this, ni.L, k0);
            fn fn0 = this.V;
            if(fn0 == null) {
                fn0 = new fn();
                this.V = fn0;
            }
            fn0.a = fz0.A;
            fn0.b = fz0.B;
            fn0.c = fz0.D;
            fn0.d = fz0.E;
            fn0.e = fz0.I;
            fn0.f = fz0.J;
            fn0.g = fz0.K;
            fn0.h = fz0.L;
            fn0.i = fz0.M;
            qv0.g(fz0, a0.R, a0.Q);
            this.L = fz0.O;
            this.P = fz0.C;
            if(!z) {
                return;
            }
            n2 n21 = a0.H;
            if(n21 == null) {
                return;
            }
            n21.x(a0);
            return;
        }
        if(this.M != null) {
            throw new IllegalStateException("null layer with a non-null layerBlock");
        }
    }

    @Override  // Vl
    public final jn getLayoutDirection() {
        return this.H.R;
    }

    @Override  // in
    public final long h(long v) {
        if(!this.H0().L) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        in in0 = pl.s(this);
        n2 n20 = (n2)Wl.P(this.H);
        n20.A();
        return this.m(in0, Wt.f(Qr.b(n20.l0, v), pl.K(in0)));
    }

    @Override  // Yp
    public final Yp i0() {
        return this.I;
    }

    @Override  // in
    public final long m(in in0, long v) {
        if(in0 instanceof bq) {
            long v1 = ((bq)in0).m(this, pl.d(-Wt.d(v), -Wt.e(v)));
            return pl.d(-Wt.d(v1), -Wt.e(v1));
        }
        Jt jt0 = Jt.W0(in0);
        jt0.O0();
        Jt jt1 = this.D0(jt0);
        while(jt0 != jt1) {
            v = jt0.X0(v);
            jt0 = jt0.J;
        }
        return this.w0(jt1, v);
    }

    @Override  // in
    public final long n(long v) {
        long v1 = this.z(v);
        n2 n20 = (n2)Wl.P(this.H);
        n20.A();
        return Qr.b(n20.k0, v1);
    }

    @Override  // in
    public final boolean o() {
        return this.H0().L;
    }

    @Override  // Yp
    public final boolean o0() {
        return this.Q != null;
    }

    @Override  // se
    public final float p() {
        return this.H.Q.p();
    }

    @Override  // Rr, Sw
    public final Object q() {
        a a0 = this.H;
        if(a0.V.d(0x40)) {
            this.H0();
            is is0 = (uG)a0.V.e;
            Object object0 = null;
            while(is0 != null) {
                if((is0.B & 0x40) != 0) {
                    is is1 = is0;
                    bt bt0 = null;
                    while(is1 != null) {
                        if(is1 instanceof Xv) {
                            object0 = ((Xv)is1).f0(object0);
                        }
                        else if((is1.B & 0x40) != 0 && is1 instanceof ke) {
                            is is2 = ((ke)is1).N;
                            int v = 0;
                            while(is2 != null) {
                                if((is2.B & 0x40) != 0) {
                                    ++v;
                                    if(v == 1) {
                                        is1 = is2;
                                    }
                                    else {
                                        if(bt0 == null) {
                                            bt0 = new bt(new is[16]);
                                        }
                                        if(is1 != null) {
                                            bt0.b(is1);
                                            is1 = null;
                                        }
                                        bt0.b(is2);
                                    }
                                }
                                is2 = is2.E;
                            }
                            if(v != 1) {
                                goto label_31;
                            }
                            continue;
                        }
                    label_31:
                        is1 = Lm.o(bt0);
                    }
                }
                is0 = is0.D;
            }
            return object0;
        }
        return null;
    }

    @Override  // Yp
    public final Vr q0() {
        Vr vr0 = this.Q;
        if(vr0 == null) {
            throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
        }
        return vr0;
    }

    @Override  // in
    public final in s() {
        if(!this.H0().L) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        this.O0();
        return ((Jt)this.H.V.d).J;
    }

    @Override  // Yp
    public final long s0() {
        return this.S;
    }

    @Override  // in
    public final void u(in in0, float[] arr_f) {
        Jt jt0 = Jt.W0(in0);
        jt0.O0();
        Jt jt1 = this.D0(jt0);
        Qr.d(arr_f);
        while(!Jk.j(jt0, jt1)) {
            qv qv0 = jt0.Z;
            if(qv0 != null) {
                qv0.j(arr_f);
            }
            long v = jt0.S;
            if(!Il.a(v, Il.b)) {
                Qr.d(Jt.c0);
                Qr.f(Jt.c0, ((float)(((int)(v >> 0x20)))), ((float)(((int)(v & 0xFFFFFFFFL)))));
                Qr.e(arr_f, Jt.c0);
            }
            jt0 = jt0.J;
        }
        this.Y0(jt1, arr_f);
    }

    @Override  // Yp
    public final void u0() {
        this.b0(this.S, this.T, this.M);
    }

    @Override  // in
    public final Vy v(in in0, boolean z) {
        if(!this.H0().L) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if(!in0.o()) {
            throw new IllegalStateException(("LayoutCoordinates " + in0 + " is not attached!").toString());
        }
        Jt jt0 = Jt.W0(in0);
        jt0.O0();
        Jt jt1 = this.D0(jt0);
        Ss ss0 = this.U;
        if(ss0 == null) {
            ss0 = new Ss();  // initializer: Ljava/lang/Object;-><init>()V
            ss0.a = 0.0f;
            ss0.b = 0.0f;
            ss0.c = 0.0f;
            ss0.d = 0.0f;
            this.U = ss0;
        }
        ss0.a = 0.0f;
        ss0.b = 0.0f;
        ss0.c = (float)(((int)(in0.x() >> 0x20)));
        ss0.d = (float)(((int)(in0.x() & 0xFFFFFFFFL)));
        while(jt0 != jt1) {
            jt0.T0(ss0, z, false);
            if(ss0.b()) {
                return Vy.e;
            }
            jt0 = jt0.J;
        }
        this.v0(jt1, ss0, z);
        return new Vy(ss0.a, ss0.b, ss0.c, ss0.d);
    }

    public final void v0(Jt jt0, Ss ss0, boolean z) {
        if(jt0 == this) {
            return;
        }
        Jt jt1 = this.J;
        if(jt1 != null) {
            jt1.v0(jt0, ss0, z);
        }
        float f = (float)(((int)(this.S >> 0x20)));
        ss0.a -= f;
        ss0.c -= f;
        float f1 = (float)(((int)(this.S & 0xFFFFFFFFL)));
        ss0.b -= f1;
        ss0.d -= f1;
        qv qv0 = this.Z;
        if(qv0 != null) {
            qv0.k(ss0, true);
            if(this.L && z) {
                ss0.a(0.0f, 0.0f, ((float)(((int)(this.B >> 0x20)))), ((float)(((int)(this.B & 0xFFFFFFFFL)))));
            }
        }
    }

    public final long w0(Jt jt0, long v) {
        if(jt0 == this) {
            return v;
        }
        Jt jt1 = this.J;
        return jt1 == null || Jk.j(jt0, jt1) ? this.E0(v) : this.E0(jt1.w0(jt0, v));
    }

    @Override  // in
    public final long x() {
        return this.B;
    }

    public final long x0(long v) {
        return Jk.d(Math.max(0.0f, (xD.d(v) - ((float)this.X())) / 2.0f), Math.max(0.0f, (xD.b(v) - ((float)this.W())) / 2.0f));
    }

    public final float y0(long v, long v1) {
        if(Float.compare(this.X(), xD.d(v1)) >= 0 && ((float)this.W()) >= xD.b(v1)) {
            return Infinityf;
        }
        long v2 = this.x0(v1);
        float f = xD.d(v2);
        float f1 = xD.b(v2);
        float f2 = Wt.d(v);
        float f3 = Math.max(0.0f, (f2 < 0.0f ? -f2 : f2 - ((float)this.X())));
        float f4 = Wt.e(v);
        long v3 = pl.d(f3, Math.max(0.0f, (f4 < 0.0f ? -f4 : f4 - ((float)this.W()))));
        if((f > 0.0f || f1 > 0.0f) && Wt.d(v3) <= f && Wt.e(v3) <= f1) {
            float f5 = Wt.d(v3);
            float f6 = Wt.d(v3);
            float f7 = Wt.e(v3);
            return Wt.e(v3) * f7 + f6 * f5;
        }
        return Infinityf;
    }

    @Override  // in
    public final long z(long v) {
        if(!this.H0().L) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        this.O0();
        for(Jt jt0 = this; jt0 != null; jt0 = jt0.J) {
            v = jt0.X0(v);
        }
        return v;
    }

    public final void z0(W7 w70) {
        qv qv0 = this.Z;
        if(qv0 != null) {
            qv0.a(w70);
            return;
        }
        float f = (float)(((int)(this.S >> 0x20)));
        float f1 = (float)(((int)(this.S & 0xFFFFFFFFL)));
        w70.p(f, f1);
        this.B0(w70);
        w70.p(-f, -f1);
    }
}

