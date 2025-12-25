import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.node.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CancellationException;

public abstract class Lm {
    public static final Vy a;
    public static final K8 b;
    public static final int[] c;
    public static final long[] d;
    public static final Object[] e;
    public static final Af f;
    public static final lL g;
    public static final lL h;
    public static final lL i;
    public static final lL j;
    public static final float[] k;
    public static final yg l;
    public static final z3 m;
    public static final yg n;
    public static final MA o;
    public static Ok p;

    static {
        Lm.a = new Vy(0.0f, 0.0f, 10.0f, 10.0f);
        Lm.b = new K8();  // initializer: Ljava/lang/Object;-><init>()V
        Lm.c = new int[0];
        Lm.d = new long[0];
        Lm.e = new Object[0];
        Lm.f = new Af();  // initializer: Ljava/lang/Object;-><init>()V
        Lm.g = new lL(0.31006f, 0.31616f);
        Lm.h = new lL(0.34567f, 0.3585f);
        Lm.i = new lL(0.32168f, 0.33767f);
        Lm.j = new lL(0.31271f, 0.32902f);
        Lm.k = new float[]{0.964212f, 1.0f, 0.825188f};
        Lm.l = new yg("CONDITION_FALSE", 1);
        Lm.m = new z3(1000);
        new z3(1007);
        new z3(0x3F0);
        new z3(1002);
        Lm.n = new yg("NO_VALUE", 1);
        Lm.o = new MA(3);
    }

    public static void A(int v, int v1, int v2) {
        if(v < 0 || v1 > v2) {
            throw new IndexOutOfBoundsException("fromIndex: " + v + ", toIndex: " + v1 + ", size: " + v2);
        }
        if(v > v1) {
            throw new IllegalArgumentException("fromIndex: " + v + " > toIndex: " + v1);
        }
    }

    public static final Object B(dj dj0, Pb pb0) {
        mB mB0 = new mB(pb0, pb0.i());
        return cl.Q(mB0, mB0, dj0);
    }

    public static final n3 C(M7 m70, float f) {
        Y7 y71;
        int v = ((int)(((float)Math.ceil(f)))) * 2;
        n3 n30 = bM.a;
        V1 v10 = bM.b;
        Y7 y70 = bM.c;
        if(n30 == null || v10 == null || (v > n30.a.getWidth() || v > n30.a.getHeight())) {
            n30 = Jk.a(v, v, 1);
            bM.a = n30;
            v10 = new V1();
            v10.a = new Canvas(n30.a);
            bM.b = v10;
        }
        if(y70 == null) {
            y71 = new Y7();
            bM.c = y71;
        }
        else {
            y71 = y70;
        }
        jn jn0 = m70.z.getLayoutDirection();
        long v1 = Jk.d(n30.a.getWidth(), n30.a.getHeight());
        se se0 = y71.z.a;
        jn jn1 = y71.z.b;
        W7 w70 = y71.z.c;
        long v2 = y71.z.d;
        y71.z.a = m70;
        y71.z.b = jn0;
        y71.z.c = v10;
        y71.z.d = v1;
        v10.f();
        long v3 = y71.d();
        Mf.S(y71, M9.b, 0L, v3, 58);
        Mf.S(y71, 0xFF00000000000000L, Wt.b, Jk.d(f, f), 120);
        Mf.N(y71, 0xFF00000000000000L, f, pl.d(f, f), 120);
        v10.b();
        y71.z.a = se0;
        y71.z.b = jn1;
        y71.z.c = w70;
        y71.z.d = v2;
        return n30;
    }

    public static final boolean D(int v, int v1) {
        return v == v1;
    }

    public static final boolean E(int v, int v1) {
        return v == v1;
    }

    public static final boolean F(int v, int v1) {
        return v == v1;
    }

    public static final void G(Region region0, xC xC0, LinkedHashMap linkedHashMap0, xC xC1, Region region1) {
        a a0 = xC1.c;
        int v = xC0.g;
        int v1 = xC1.g;
        if(region0.isEmpty() && v1 != v || (!xC1.c.C() || !a0.B()) && !xC1.e) {
            return;
        }
        tC tC0 = xC1.d;
        is is0 = xC1.a;
        if(tC0.A) {
            vC vC0 = Lk.C0(a0);
            if(vC0 != null) {
                is0 = vC0;
            }
        }
        is is1 = is0.z;
        Object object0 = tC0.z.get(sC.b);
        if(object0 == null) {
            object0 = null;
        }
        Vy vy0 = Vy.e;
        if(is1.z.L) {
            if(object0 == null) {
                Jt jt0 = Lm.U(is1, 8);
                vy0 = pl.s(jt0).v(jt0, true);
            }
            else {
                Jt jt1 = Lm.U(is1, 8);
                if(jt1.H0().L) {
                    in in0 = pl.s(jt1);
                    Ss ss0 = jt1.U;
                    if(ss0 == null) {
                        ss0 = new Ss();  // initializer: Ljava/lang/Object;-><init>()V
                        ss0.a = 0.0f;
                        ss0.b = 0.0f;
                        ss0.c = 0.0f;
                        ss0.d = 0.0f;
                        jt1.U = ss0;
                    }
                    long v2 = jt1.x0(jt1.G0());
                    ss0.a = -xD.d(v2);
                    ss0.b = -xD.b(v2);
                    float f = (float)jt1.X();
                    ss0.c = xD.d(v2) + f;
                    float f1 = (float)jt1.W();
                    ss0.d = xD.b(v2) + f1;
                    while(true) {
                        if(jt1 == in0) {
                            vy0 = new Vy(ss0.a, ss0.b, ss0.c, ss0.d);
                            break;
                        }
                        jt1.T0(ss0, false, true);
                        if(ss0.b()) {
                            break;
                        }
                        jt1 = jt1.J;
                    }
                }
            }
        }
        int v3 = Pr.z(vy0.a);
        int v4 = Pr.z(vy0.b);
        int v5 = Pr.z(vy0.c);
        int v6 = Pr.z(vy0.d);
        region1.set(v3, v4, v5, v6);
        if(v1 == v) {
            v1 = -1;
        }
        if(region1.op(region0, Region.Op.INTERSECT)) {
            linkedHashMap0.put(v1, new yC(xC1, region1.getBounds()));
            List list0 = xC1.g(false, true);
            for(int v7 = list0.size() - 1; -1 < v7; --v7) {
                Lm.G(region0, xC0, linkedHashMap0, ((xC)list0.get(v7)), region1);
            }
            if(Lm.O(xC1)) {
                region0.op(v3, v4, v5, v6, Region.Op.DIFFERENCE);
            }
        }
        else {
            if(xC1.e) {
                xC xC2 = xC1.i();
                Vy vy1 = xC2 == null || (xC2.c == null || !xC2.c.C()) ? Lm.a : xC2.e();
                linkedHashMap0.put(v1, new yC(xC1, new Rect(Pr.z(vy1.a), Pr.z(vy1.b), Pr.z(vy1.c), Pr.z(vy1.d))));
                return;
            }
            if(v1 == -1) {
                linkedHashMap0.put(-1, new yC(xC1, region1.getBounds()));
            }
        }
    }

    public static final int H(Vi vi0, int v) {
        boolean z = Jk.n(vi0.z, Vi.A.z) >= 0;
        boolean z1 = Ti.a(v, 1);
        if(z1 && z) {
            return 3;
        }
        if(z) {
            return 1;
        }
        return z1 ? 2 : 0;
    }

    public static final ti I(gi gi0) {
        is is0 = ((is)gi0).z;
        bt bt0 = null;
        while(true) {
            int v = 0;
            if(is0 == null) {
                break;
            }
            if(is0 instanceof ui) {
                ti ti0 = ((ui)is0).E0();
                switch(ti0.ordinal()) {
                    case 0: 
                    case 1: 
                    case 2: {
                        return ti0;
                    }
                }
            }
            else if((is0.B & 0x400) != 0 && is0 instanceof ke) {
                for(is is1 = ((ke)is0).N; is1 != null; is1 = is1.E) {
                    if((is1.B & 0x400) != 0) {
                        ++v;
                        if(v == 1) {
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
                }
                if(v != 1) {
                    goto label_26;
                }
                continue;
            }
        label_26:
            is0 = Lm.o(bt0);
        }
        is is2 = ((is)gi0).z;
        if(!is2.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt1 = new bt(new is[16]);
        is is3 = is2.E;
        if(is3 == null) {
            Lm.i(bt1, is2);
        }
        else {
            bt1.b(is3);
        }
        while(bt1.k()) {
            is is4 = (is)bt1.m(bt1.B - 1);
            if((is4.C & 0x400) == 0) {
                Lm.i(bt1, is4);
            }
            else {
                while(is4 != null) {
                    if((is4.B & 0x400) != 0) {
                        bt bt2 = null;
                        while(is4 != null) {
                            if(is4 instanceof ui) {
                                ti ti1 = ((ui)is4).E0();
                                switch(ti1.ordinal()) {
                                    case 0: 
                                    case 1: 
                                    case 2: {
                                        return ti1;
                                    }
                                }
                            }
                            else if((is4.B & 0x400) != 0 && is4 instanceof ke) {
                                is is5 = ((ke)is4).N;
                                int v1 = 0;
                                while(is5 != null) {
                                    if((is5.B & 0x400) != 0) {
                                        ++v1;
                                        if(v1 == 1) {
                                            is4 = is5;
                                        }
                                        else {
                                            if(bt2 == null) {
                                                bt2 = new bt(new is[16]);
                                            }
                                            if(is4 != null) {
                                                bt2.b(is4);
                                                is4 = null;
                                            }
                                            bt2.b(is5);
                                        }
                                    }
                                    is5 = is5.E;
                                }
                                if(v1 != 1) {
                                    goto label_70;
                                }
                                continue;
                            }
                        label_70:
                            is4 = Lm.o(bt2);
                        }
                        break;
                    }
                    is4 = is4.E;
                }
            }
        }
        return ti.B;
    }

    public static final long J(KeyEvent keyEvent0) {
        return ol.c(keyEvent0.getKeyCode());
    }

    public static final int K(KeyEvent keyEvent0) {
        switch(keyEvent0.getAction()) {
            case 0: {
                return 2;
            }
            case 1: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }

    public static final void L(gi gi0) {
        gb gb0 = ((n2)Lm.W(gi0)).E.b;
        gb0.f(((LinkedHashSet)gb0.c), gi0);
    }

    public static final boolean M(Ec ec0) {
        om om0 = (om)ec0.k().c(B1.T);
        return om0 == null ? true : om0.b();
    }

    public static final boolean N(a a0, a a1) {
        a a2 = a1.q();
        return a2 == null ? false : a2.equals(a0) || Lm.N(a0, a2);
    }

    public static final boolean O(xC xC0) {
        tC tC0 = xC0.d;
        if(!tC0.A) {
            Iterable iterable0 = tC0.z.keySet();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(((DC)object0).c) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return false;
        }
        return true;
    }

    // Deobfuscation rating: LOW(20)
    public static final boolean P(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final Object Q(cG cG0, U u0, long v, N2 n20, e6 e60) {
        Object object4;
        cG cG4;
        Object object2;
        Zy zy1;
        cG cG3;
        cG cG2;
        bj bj1;
        Cf cf1;
        tx tx0;
        bj bj0;
        long v2;
        cG cG1;
        Cf cf0;
        if(e60 instanceof Cf) {
            cf0 = (Cf)e60;
            int v1 = cf0.I;
            if((v1 & 0x80000000) == 0) {
                cf0 = new Cf(e60);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                cf0.I = v1 ^ 0x80000000;
            }
        }
        else {
            cf0 = new Cf(e60);  // initializer: LQb;-><init>(LPb;)V
        }
        Object object0 = cf0.H;
        Fc fc0 = Fc.z;
        switch(cf0.I) {
            case 0: {
                Lk.M0(object0);
                cG1 = cG0;
                v2 = v;
                if(vf.d(cG1.D.O, v2)) {
                    bj0 = n20;
                    tx0 = null;
                    goto label_78;
                }
                bj0 = n20;
                cf1 = cf0;
                bj1 = u0;
                zy1 = new Zy();  // initializer: Ljava/lang/Object;-><init>()V
                zy1.z = v2;
                cG2 = cG1;
                goto label_84;
            }
            case 1: {
                Zy zy0 = cf0.G;
                cG2 = cf0.F;
                cG3 = cf0.E;
                bj bj2 = cf0.D;
                bj bj3 = cf0.C;
                Lk.M0(object0);
                cf1 = cf0;
                bj1 = bj3;
                zy1 = zy0;
                bj0 = bj2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Object object1 = ((mx)object0).a;
            int v3 = ((List)object1).size();
            int v4 = 0;
            while(true) {
                if(v4 < v3) {
                    object2 = ((List)object1).get(v4);
                    cG4 = cG2;
                    if(sx.a(((tx)object2).a, zy1.z)) {
                        break;
                    }
                    else {
                        ++v4;
                        cG2 = cG4;
                        continue;
                    }
                }
                cG4 = cG2;
                object2 = null;
                break;
            }
            tx0 = (tx)object2;
            if(tx0 == null) {
                tx0 = null;
                goto label_68;
            }
            else {
                if(Ik.j(tx0)) {
                    Object object3 = ((mx)object0).a;
                    int v5 = ((List)object3).size();
                    int v6 = 0;
                    while(true) {
                        object4 = null;
                        if(v6 < v5) {
                            Object object5 = ((List)object3).get(v6);
                            if(((tx)object5).d) {
                                object4 = object5;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((tx)object4) == null) {
                        goto label_68;
                    }
                    else {
                        zy1.z = ((tx)object4).a;
                        goto label_82;
                    }
                    goto label_67;
                }
                else {
                label_67:
                    if(((Boolean)bj1.n(tx0)).booleanValue()) {
                    label_68:
                        if(tx0 == null || tx0.b()) {
                            tx0 = null;
                        }
                        else if(!Ik.j(tx0)) {
                            bj0.n(tx0);
                            cG1 = cG3;
                            v2 = tx0.a;
                            zy1 = new Zy();  // initializer: Ljava/lang/Object;-><init>()V
                            zy1.z = v2;
                            cG2 = cG1;
                            goto label_84;
                        }
                    label_78:
                        if(tx0 != null) {
                            bj0.n(tx0);
                            return PJ.a == null ? false : true;
                        }
                        return false;
                    }
                }
            label_82:
                cG2 = cG4;
                cG1 = cG3;
            }
        label_84:
            cf1.C = bj1;
            cf1.D = bj0;
            cf1.E = cG1;
            cf1.F = cG2;
            cf1.G = zy1;
            cf1.I = 1;
            Object object6 = cG2.b(nx.A, cf1);
            if(object6 == fc0) {
                return fc0;
            }
            cG3 = cG1;
            object0 = object6;
        }
    }

    public abstract void R(Throwable arg1);

    public abstract void S(Li arg1);

    public static final void T(ui ui0) {
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        a a0 = Lm.V(ui0);
        is is1 = is0;
    label_4:
        while(a0 != null) {
            if((((is)a0.V.f).C & 0x1400) != 0) {
                while(is1 != null) {
                    int v = is1.B;
                    if((v & 0x1400) != 0) {
                        if(is1 != is0 && (v & 0x400) != 0) {
                            break label_4;
                        }
                        if((v & 0x1000) != 0) {
                            is is2 = is1;
                            bt bt0 = null;
                            while(is2 != null) {
                                if(is2 instanceof gi) {
                                    ((gi)is2).s(Lm.I(((gi)is2)));
                                }
                                else if((is2.B & 0x1000) != 0 && is2 instanceof ke) {
                                    is is3 = ((ke)is2).N;
                                    int v1 = 0;
                                    while(is3 != null) {
                                        if((is3.B & 0x1000) != 0) {
                                            ++v1;
                                            if(v1 == 1) {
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
                                    if(v1 != 1) {
                                        goto label_35;
                                    }
                                    continue;
                                }
                            label_35:
                                is2 = Lm.o(bt0);
                            }
                        }
                    }
                    is1 = is1.D;
                }
            }
            a0 = a0.q();
            if(a0 != null) {
                Ft ft0 = a0.V;
                if(ft0 != null) {
                    is1 = (uG)ft0.e;
                    continue;
                }
            }
            is1 = null;
        }
    }

    public static final Jt U(je je0, int v) {
        Jt jt0 = ((is)je0).z.G;
        return jt0.H0() != je0 || !Lk.B0(v) ? jt0 : jt0.I;
    }

    public static final a V(je je0) {
        Jt jt0 = ((is)je0).z.G;
        if(jt0 == null) {
            throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        }
        return jt0.H;
    }

    public static final rv W(je je0) {
        rv rv0 = Lm.V(je0).H;
        if(rv0 == null) {
            throw new IllegalStateException("This node does not have an owner.");
        }
        return rv0;
    }

    public static final h4 X(l4 l40, int v) {
        for(Object object0: l40.A.entrySet()) {
            if(((a)((Map.Entry)object0).getKey()).A == v) {
                return ((Map.Entry)object0) == null ? null : ((h4)((Map.Entry)object0).getValue());
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final void Y(int v, int v1) {
        if(v <= 0 || v1 <= 0) {
            throw new IllegalArgumentException(("both minLines " + v + " and maxLines " + v1 + " must be greater than zero").toString());
        }
        if(v > v1) {
            throw new IllegalArgumentException(("minLines " + v + " must be less than or equal to maxLines " + v1).toString());
        }
    }

    public static final void a(js js0, bj bj0, cb cb0, int v) {
        cb0.W(0xC8660B92);
        int v1 = (v & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.h(bj0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !cb0.D()) {
            pl.f(cb0, androidx.compose.ui.draw.a.a(js0, bj0));
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new L2(js0, bj0, v, 1);
        }
    }

    public static final long b(float f, float f1) [...] // Potential decryptor

    public static final Ob c(xc xc0) {
        if(xc0.c(B1.T) == null) {
            xc0 = xc0.q(new rm(null));
        }
        return new Ob(xc0);
    }

    public static final void d(au au0, Lj lj0, Ca ca0, cb cb0, int v) {
        cb0.W(0x14908E21);
        int v1 = (v & 14) == 0 ? (cb0.f(au0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.f(lj0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (cb0.h(ca0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !cb0.D()) {
            cb0.V(0x1E7B2B64);
            boolean z = cb0.f(lj0);
            boolean z1 = cb0.f(au0);
            Kj kj0 = cb0.L();
            if(z || z1 || kj0 == Xa.a) {
                kj0 = new Kj(lj0, au0);
                cb0.h0(kj0);
            }
            cb0.r(false);
            G3.a(kj0, null, new Dx(15, true), ca0, cb0, v1 << 3 & 0x1C00 | 0x180);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(au0, lj0, ca0, v, 1);
        }
    }

    public static final void e(QH qH0, boolean z, Az az0, boolean z1, js js0, cb cb0, int v) {
        boolean z3;
        cb0.W(-626955031);
        int v1 = (v & 14) == 0 ? (cb0.f(qH0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.g(z) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (cb0.f(az0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (cb0.g(z1) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            v1 |= (cb0.f(js0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v1) != 9362 || !cb0.D()) {
            boolean z2 = false;
            Az az1 = Az.A;
            Az az2 = Az.z;
            if(z) {
                if(az0 == az2 && !z1 || az0 == az1 && z1) {
                    z2 = true;
                }
                z3 = z2;
            }
            else {
                z3 = (az0 != az2 || z1) && (az0 != az1 || !z1);
            }
            Lm.d(qH0, (z3 ? Lj.A : Lj.z), CM.j(cb0, 0x6F5BFF20, new K3(((QK)cb0.k(mb.p)), js0, z3, qH0, z)), cb0, v1 & 14 | 0x180);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new L3(qH0, z, az0, z1, js0, v);
        }
    }

    public static final void f(js js0, K k0, boolean z, cb cb0, int v) {
        cb0.W(0x7DDD909A);
        int v1 = (v & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.h(k0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (cb0.g(z) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !cb0.D()) {
            pl.f(cb0, Wl.v(c.m(js0, lC.a, lC.b), new P3(k0, z)));
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new M3(js0, k0, z, v);
        }
    }

    public static final void g(js js0, dj dj0, cb cb0, int v) {
        cb0.W(0xB29CB430);
        int v1 = (v & 0x70) == 0 ? v | 6 | (cb0.h(dj0) ? 0x20 : 16) : v | 6;
        if((v1 & 91) != 18 || !cb0.D()) {
            js0 = gs.a;
            cb0.V(0xE2A708A4);
            IF iF0 = cb0.L();
            if(iF0 == Xa.a) {
                iF0 = new IF(B1.a0);
                cb0.h0(iF0);
            }
            cb0.r(false);
            Lm.h(iF0, js0, dj0, cb0, v1 << 3 & 0x380 | (v1 << 3 & 0x70 | 8));
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new L2(js0, dj0, v, 6);
        }
    }

    public static final void h(IF iF0, js js0, dj dj0, cb cb0, int v) {
        cb0.W(0xE17BA7B9);
        int v1 = cb0.P;
        ab ab0 = Fd.I(cb0);
        js js1 = Wl.G(cb0, js0);
        xw xw0 = cb0.n();
        cb0.V(1405779621);
        cb0.Y();
        if(cb0.O) {
            cb0.m(new fK(0, 2));
        }
        else {
            cb0.k0();
        }
        pl.L(cb0, iF0.c, iF0);
        pl.L(cb0, iF0.d, ab0);
        pl.L(cb0, iF0.e, dj0);
        Ta.i.getClass();
        pl.L(cb0, Sa.d, xw0);
        pl.L(cb0, Sa.c, js1);
        D2 d20 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v1)) {
            C4.q(v1, cb0, v1, d20);
        }
        cb0.r(true);
        cb0.r(false);
        if(!cb0.D()) {
            qJ.i(new OA(6, iF0), cb0);
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(iF0, js0, dj0, v, 11);
        }
    }

    public static final void i(bt bt0, is is0) {
        bt bt1 = Lm.V(is0).t();
        int v = bt1.B;
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = bt1.z;
            while(true) {
                bt0.b(((is)((a)arr_object[v1]).V.f));
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
    }

    public static final Serializable j(cG cG0, U u0, K k0, uK uK0, pf pf0, e6 e60) {
        Zy zy3;
        dj dj1;
        cG cG2;
        Zy zy2;
        long v2;
        pf pf2;
        float f1;
        tx tx0;
        Bf bf1;
        float f3;
        cG cG3;
        Zy zy4;
        cG cG4;
        uK uK1;
        pf pf5;
        cG cG5;
        bj bj0;
        Zi zi0;
        Object object5;
        dj dj3;
        cG cG6;
        Object object3;
        tx tx1;
        Bf bf0;
        if(e60 instanceof Bf) {
            bf0 = (Bf)e60;
            int v = bf0.L;
            if((v & 0x80000000) == 0) {
                bf0 = new Bf(e60);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                bf0.L = v ^ 0x80000000;
            }
        }
        else {
            bf0 = new Bf(e60);  // initializer: LQb;-><init>(LPb;)V
        }
        Object object0 = bf0.K;
        Serializable serializable0 = Fc.z;
    alab1:
        switch(bf0.L) {
            case 0: {
                Lk.M0(object0);
                bf0.C = cG0;
                bf0.D = u0;
                bf0.E = k0;
                bf0.F = uK0;
                pf5 = pf0;
                bf0.G = pf5;
                bf0.L = 1;
                object0 = TG.b(cG0, false, nx.z, bf0);
                if(object0 != serializable0) {
                    zi0 = k0;
                    bj0 = u0;
                    uK1 = uK0;
                    cG5 = cG0;
                label_71:
                    if(!((Boolean)bj0.n(((tx)object0))).booleanValue()) {
                        return null;
                    }
                    if(((Boolean)zi0.c()).booleanValue()) {
                        ((tx)object0).a();
                        vK.a(uK1, ((tx)object0));
                        return new Jv(((tx)object0), new Wt(Wt.b));
                    }
                    bf0.C = cG5;
                    bf0.D = uK1;
                    bf0.E = pf5;
                    bf0.F = null;
                    bf0.G = null;
                    bf0.L = 2;
                    object0 = TG.c(cG5, bf0, 2);
                    if(object0 != serializable0) {
                        cG4 = cG5;
                        pf2 = pf5;
                    label_87:
                        vK.a(uK1, ((tx)object0));
                        Zy zy5 = new Zy();  // initializer: Ljava/lang/Object;-><init>()V
                        long v4 = Wt.b;
                        zy5.z = v4;
                        dj1 = new u1(uK1, 4, zy5);
                        mx mx0 = cG4.D.O;
                        long v5 = ((tx)object0).a;
                        if(!vf.d(mx0, v5)) {
                            QK qK0 = cG4.e();
                            f1 = Lk.v0(((tx)object0).i, 2) ? qK0.a() * vf.d : qK0.a();
                            zy2 = new Zy();  // initializer: Ljava/lang/Object;-><init>()V
                            zy2.z = v5;
                            while(true) {
                                bf0.C = pf2;
                                bf0.D = zy5;
                                bf0.E = dj1;
                                bf0.F = cG4;
                                bf0.G = zy2;
                                bf0.H = null;
                                bf0.I = f1;
                                bf0.J = v4;
                                bf0.L = 3;
                                Object object1 = cG4.b(nx.A, bf0);
                                if(object1 == serializable0) {
                                    break alab1;
                                }
                                f3 = f1;
                                object0 = object1;
                                v2 = v4;
                                zy3 = zy5;
                                cG3 = cG4;
                                zy4 = zy2;
                                bf1 = bf0;
                            label_119:
                                Object object2 = ((mx)object0).a;
                                int v6 = ((List)object2).size();
                                int v7 = 0;
                                while(true) {
                                    if(v7 < v6) {
                                        object3 = ((List)object2).get(v7);
                                        cG6 = cG3;
                                        dj3 = dj1;
                                        if(sx.a(((tx)object3).a, zy4.z)) {
                                            break;
                                        }
                                        else {
                                            ++v7;
                                            cG3 = cG6;
                                            dj1 = dj3;
                                            continue;
                                        }
                                    }
                                    cG6 = cG3;
                                    dj3 = dj1;
                                    object3 = null;
                                    break;
                                }
                                tx1 = (tx)object3;
                                if(tx1 == null || tx1.b()) {
                                    break;
                                }
                                if(Ik.j(tx1)) {
                                    Object object4 = ((mx)object0).a;
                                    int v8 = ((List)object4).size();
                                    int v9 = 0;
                                    while(true) {
                                        object5 = null;
                                        if(v9 < v8) {
                                            Object object6 = ((List)object4).get(v9);
                                            if(((tx)object6).d) {
                                                object5 = object6;
                                            }
                                            else {
                                                ++v9;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    if(((tx)object5) == null) {
                                        break;
                                    }
                                    zy4.z = ((tx)object5).a;
                                    f1 = f3;
                                    bf0 = bf1;
                                    zy2 = zy4;
                                    dj1 = dj3;
                                    zy5 = zy3;
                                    cG4 = cG6;
                                    v4 = v2;
                                    continue;
                                }
                                else {
                                    v2 = Wt.g(v2, Wt.f(tx1.c, tx1.g));
                                    if(pf2.a(v2) < f3) {
                                        bf1.C = pf2;
                                        bf1.D = zy3;
                                        bf1.E = dj3;
                                        cG2 = cG6;
                                        bf1.F = cG2;
                                        bf1.G = zy4;
                                        bf1.H = tx1;
                                        bf1.I = f3;
                                        bf1.J = v2;
                                        bf1.L = 4;
                                        if(cG2.b(nx.B, bf1) != serializable0) {
                                            f1 = f3;
                                            bf0 = bf1;
                                            zy2 = zy4;
                                            dj1 = dj3;
                                            tx0 = tx1;
                                        label_178:
                                            if(tx0.b()) {
                                                zy5 = zy3;
                                                tx1 = null;
                                            }
                                            else {
                                                cG4 = cG2;
                                                zy5 = zy3;
                                                v4 = v2;
                                                continue;
                                            }
                                            return tx1 != null ? new Jv(tx1, new Wt(zy5.z)) : null;
                                        }
                                    }
                                    else {
                                        dj3.k(tx1, new Wt(pf2.b(v2, f3)));
                                        if(tx1.b()) {
                                            zy5 = zy3;
                                        }
                                        else {
                                            f1 = f3;
                                            bf0 = bf1;
                                            zy2 = zy4;
                                            dj1 = dj3;
                                            cG4 = cG6;
                                            zy5 = zy3;
                                            v4 = Wt.b;
                                            continue;
                                        }
                                        return tx1 != null ? new Jv(tx1, new Wt(zy5.z)) : null;
                                    }
                                }
                                break alab1;
                            }
                            zy5 = zy3;
                        }
                        tx1 = null;
                        return tx1 != null ? new Jv(tx1, new Wt(zy5.z)) : null;
                    }
                }
                break;
            }
            case 1: {
                pf pf4 = (pf)bf0.G;
                uK1 = (uK)bf0.F;
                zi0 = (Zi)bf0.E;
                bj0 = (bj)bf0.D;
                cG5 = (cG)bf0.C;
                Lk.M0(object0);
                pf5 = pf4;
                goto label_71;
            }
            case 2: {
                pf2 = (pf)bf0.E;
                uK1 = (uK)bf0.D;
                cG4 = (cG)bf0.C;
                Lk.M0(object0);
                goto label_87;
            }
            case 3: {
                long v3 = bf0.J;
                float f2 = bf0.I;
                zy4 = (Zy)bf0.G;
                cG3 = (cG)bf0.F;
                dj dj2 = (dj)bf0.E;
                zy3 = (Zy)bf0.D;
                pf pf3 = (pf)bf0.C;
                Lk.M0(object0);
                f3 = f2;
                pf2 = pf3;
                dj1 = dj2;
                bf1 = bf0;
                v2 = v3;
                goto label_119;
            }
            case 4: {
                long v1 = bf0.J;
                float f = bf0.I;
                tx0 = bf0.H;
                Zy zy0 = (Zy)bf0.G;
                cG cG1 = (cG)bf0.F;
                dj dj0 = (dj)bf0.E;
                Zy zy1 = (Zy)bf0.D;
                pf pf1 = (pf)bf0.C;
                Lk.M0(object0);
                f1 = f;
                pf2 = pf1;
                v2 = v1;
                zy2 = zy0;
                cG2 = cG1;
                dj1 = dj0;
                zy3 = zy1;
                goto label_178;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return serializable0;
    }

    public static final Object k(cG cG0, tx tx0, long v, uK uK0, o7 o70, U u0, V v1) {
        float f = Math.signum(Wt.d(tx0.c));
        float f1 = Math.signum(Wt.e(tx0.c));
        long v2 = pl.d(Wt.d(v) * f, Wt.e(v) * f1);
        o70.j(new nf(Wt.f(tx0.c, v2)));
        o70.j(new mf(v));
        N2 n20 = new N2(uK0, 9, o70);
        return Lm.Q(cG0, u0, tx0.a, n20, v1);
    }

    public static final boolean l(xC xC0) {
        return Ik.x(xC0.h(), AC.i) == null;
    }

    public static final wB m(int v, ArrayList arrayList0) {
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((wB)arrayList0.get(v2)).z == v) {
                return (wB)arrayList0.get(v2);
            }
        }
        return null;
    }

    public static final Object n(Object[] arr_object, long v) {
        return arr_object[((int)v) & arr_object.length - 1];
    }

    public static final is o(bt bt0) {
        return bt0 == null || bt0.j() ? null : ((is)bt0.m(bt0.B - 1));
    }

    public static final void p(Object[] arr_object, long v, Object object0) {
        arr_object[((int)v) & arr_object.length - 1] = object0;
    }

    public static final String q(int v) {
        if(cA.a(v, 0)) {
            return "android.widget.Button";
        }
        if(cA.a(v, 1)) {
            return "android.widget.CheckBox";
        }
        if(cA.a(v, 3)) {
            return "android.widget.RadioButton";
        }
        if(cA.a(v, 5)) {
            return "android.widget.ImageView";
        }
        return cA.a(v, 6) ? "android.widget.Spinner" : null;
    }

    // Deobfuscation rating: LOW(20)
    public static final js r(js js0, float f) {
        return f == 1.0f ? js0 : androidx.compose.ui.graphics.a.a(js0, 0.0f, 0.0f, f, 0.0f, 0.0f, null, true, 0x1EFFB);
    }

    public static int s(int v, int v1) {
        return v & 0xFFFFFF | v1 << 24;
    }

    public static final qn t(is is0) {
        if((is0.B & 2) != 0) {
            if(is0 instanceof qn) {
                return (qn)is0;
            }
            if(is0 instanceof ke) {
                for(is is1 = ((ke)is0).N; is1 != null; is1 = is1 instanceof ke && (is1.B & 2) != 0 ? ((ke)is1).N : is1.E) {
                    if(is1 instanceof qn) {
                        return (qn)is1;
                    }
                }
            }
        }
        return null;
    }

    public static final Object u(cG cG0, e6 e60) {
        Xi xi0;
        if(e60 instanceof Xi) {
            xi0 = (Xi)e60;
            int v = xi0.E;
            if((v & 0x80000000) == 0) {
                xi0 = new Xi(e60);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                xi0.E = v ^ 0x80000000;
            }
        }
        else {
            xi0 = new Xi(e60);  // initializer: LQb;-><init>(LPb;)V
        }
        Object object0 = xi0.D;
        Fc fc0 = Fc.z;
        switch(xi0.E) {
            case 0: {
                Lk.M0(object0);
                Object object1 = cG0.D.O.a;
                int v1 = ((List)object1).size();
                int v2 = 0;
                while(v2 < v1) {
                    if(((tx)((List)object1).get(v2)).d) {
                        goto label_31;
                    }
                    ++v2;
                }
                return PJ.a;
            }
            case 1: {
                cG0 = xi0.C;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            Object object2 = ((mx)object0).a;
            int v3 = ((List)object2).size();
            int v4 = 0;
            while(true) {
                if(v4 >= v3) {
                    break alab1;
                }
                if(!((tx)((List)object2).get(v4)).d) {
                    ++v4;
                    continue;
                }
            label_31:
                xi0.C = cG0;
                xi0.E = 1;
                object0 = cG0.b(nx.B, xi0);
                if(object0 != fc0) {
                    break;
                }
                return fc0;
            }
        }
        return PJ.a;
    }

    public static final Object v(eG eG0, dj dj0, Pb pb0) {
        Object object0 = eG0.D0(new Yi(pb0.i(), dj0, null), pb0);
        return object0 == Fc.z ? object0 : PJ.a;
    }

    public static final int w(int[] arr_v, int v, int v1) {
        int v2 = v - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = arr_v[v4];
            if(v5 < v1) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > v1) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v3;
    }

    public static final int x(long[] arr_v, int v, long v1) {
        int v2 = v - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = Long.compare(arr_v[v4], v1);
            if(v5 < 0) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v3;
    }

    public static final void y(Ob ob0, CancellationException cancellationException0) {
        om om0 = (om)ob0.z.c(B1.T);
        if(om0 == null) {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + ob0).toString());
        }
        om0.a(cancellationException0);
    }

    public static void z(int v) {
        if(2 > v || v >= 37) {
            throw new IllegalArgumentException("radix " + v + " was not in valid range " + new Ll(2, 36, 1));  // initializer: LJl;-><init>(III)V
        }
    }
}

