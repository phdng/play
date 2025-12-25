import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import androidx.compose.foundation.gestures.a;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public abstract class Ik {
    public static Ok a;
    public static Ok b;

    public static final String A(int v, cb cb0) {
        cb0.k(P2.a);
        return ((Context)cb0.k(P2.b)).getResources().getString(v);
    }

    public static final R4 B(ZH zH0, int v) {
        return zH0.a.a(sI.d(zH0.b), Math.min(sI.d(zH0.b) + v, zH0.a.a.length()));
    }

    public static final R4 C(ZH zH0, int v) {
        return zH0.a.a(Math.max(0, sI.e(zH0.b) - v), sI.e(zH0.b));
    }

    public static EJ D(cb cb0) {
        return (EJ)cb0.k(FJ.a);
    }

    public static final int E(int v, int v1) [...] // Inlined contents

    public static final boolean F(int v, Vy vy0, Vy vy1) {
        float f = vy0.a;
        float f1 = vy0.c;
        float f2 = vy1.a;
        float f3 = vy1.c;
        if(fi.a(v, 3)) {
            return (f3 > f1 || f2 >= f1) && f2 > f;
        }
        if(fi.a(v, 4)) {
            return (f2 < f || f3 <= f) && f3 < f1;
        }
        float f4 = vy0.b;
        float f5 = vy0.d;
        float f6 = vy1.b;
        float f7 = vy1.d;
        if(fi.a(v, 5)) {
            return (f7 > f5 || f6 >= f5) && f6 > f4;
        }
        if(!fi.a(v, 6)) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        return (f6 < f4 || f7 <= f4) && f7 < f5;
    }

    public static final long G(int v, Vy vy0, Vy vy1) {
        float f6;
        float f5;
        float f4;
        float f = vy0.b;
        float f1 = vy0.a;
        float f2 = vy1.b;
        float f3 = vy1.a;
        if(fi.a(v, 3)) {
            f4 = f1 - vy1.c;
        }
        else {
            if(fi.a(v, 4)) {
                f4 = f3 - vy0.c;
                goto label_15;
            }
            if(fi.a(v, 5)) {
                f4 = f - vy1.d;
            }
            else if(fi.a(v, 6)) {
                f4 = f2 - vy0.d;
            }
            else {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
        }
    label_15:
        long v1 = (long)Math.abs(Math.max(0.0f, f4));
        boolean z = true;
        if((fi.a(v, 3) ? true : fi.a(v, 4))) {
            f5 = vy0.b() / 2.0f + f;
            f6 = vy1.b() / 2.0f + f2;
        }
        else {
            if(!fi.a(v, 5)) {
                z = fi.a(v, 6);
            }
            if(!z) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f5 = vy0.c() / 2.0f + f1;
            f6 = vy1.c() / 2.0f + f3;
        }
        long v2 = (long)Math.abs(f5 - f6);
        return v2 * v2 + 13L * v1 * v1;
    }

    public static final boolean H(tx tx0, long v) {
        float f = Wt.d(tx0.c);
        float f1 = Wt.e(tx0.c);
        return f < 0.0f || f > ((float)(((int)(v >> 0x20)))) || f1 < 0.0f || f1 > ((float)(((int)(v & 0xFFFFFFFFL))));
    }

    public static final boolean I(tx tx0, long v, long v1) {
        if(!Lk.v0(tx0.i, 1)) {
            return Ik.H(tx0, v);
        }
        float f = Wt.d(tx0.c);
        float f1 = Wt.e(tx0.c);
        return f < -xD.d(v1) || f > xD.d(v1) + ((float)(((int)(v >> 0x20)))) || f1 < -xD.b(v1) || f1 > xD.b(v1) + ((float)(((int)(v & 0xFFFFFFFFL))));
    }

    public static Mn J(Zi zi0) {
        Mn mn0;
        int v = C4.v(3);
        if(v != 0) {
            B1 b10 = B1.l0;
            switch(v) {
                case 1: {
                    mn0 = new BA();  // initializer: Ljava/lang/Object;-><init>()V
                    mn0.z = (bn)zi0;
                    mn0.A = b10;
                    return mn0;
                }
                case 2: {
                    mn0 = new VJ();  // initializer: Ljava/lang/Object;-><init>()V
                    mn0.z = (bn)zi0;
                    mn0.A = b10;
                    return mn0;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        return new oG(zi0);
    }

    public static final Ca K(js js0) {
        return new Ca(0xA173A20C, true, new z4(1, js0));
    }

    public static Object L(bj bj0, Zi zi0) {
        ZD zD1;
        if(bj0 == null) {
            return zi0.c();
        }
        ZD zD0 = (ZD)gE.a.g();
        if(zD0 == null || zD0 instanceof Vs) {
            zD1 = new dJ((zD0 instanceof Vs ? ((Vs)zD0) : null), bj0, null, true, false);
        }
        else {
            if(bj0 == null) {
                return zi0.c();
            }
            zD1 = zD0.t(bj0);
        }
        try {
            ZD zD2 = zD1.j();
            try {
                return zi0.c();
            }
            finally {
                ZD.p(zD2);
            }
        }
        finally {
            zD1.c();
        }
    }

    public static final Object M(Object object0, Object object1) {
        if(object0 == null) {
            return object1;
        }
        if(object0 instanceof ArrayList) {
            ((ArrayList)object0).add(object1);
            return object0;
        }
        ArrayList arrayList0 = new ArrayList(4);
        arrayList0.add(object0);
        arrayList0.add(object1);
        return arrayList0;
    }

    // Deobfuscation rating: LOW(20)
    public static final long N(tx tx0, boolean z) {
        return z || !tx0.b() ? Wt.f(tx0.c, tx0.g) : Wt.b;
    }

    public static final Object O(Object[] arr_object, G7 g70, Zi zi0, cb cb0, int v) {
        Object object3;
        cb0.V(0x1A56BFAB);
        if((v & 2) != 0) {
            g70 = YA.a;
        }
        int v1 = cb0.P;
        Lm.z(36);
        String s = Integer.toString(v1, 36);
        Object object0 = cb0.k(JA.a);
        cb0.V(0xE2A708A4);
        CA cA0 = cb0.L();
        Object object1 = null;
        if(cA0 == Xa.a) {
            if(((HA)object0) == null) {
                object3 = null;
            }
            else {
                Object object2 = ((HA)object0).e(s);
                object3 = object2 == null ? null : ((bj)g70.B).n(object2);
            }
            if(object3 == null) {
                object3 = zi0.c();
            }
            cA0 = new CA(g70, ((HA)object0), s, object3, arr_object);
            cb0.h0(cA0);
        }
        cb0.r(false);
        if(Arrays.equals(arr_object, cA0.D)) {
            object1 = cA0.C;
        }
        if(object1 == null) {
            object1 = zi0.c();
        }
        qJ.i(new fz(cA0, g70, ((HA)object0), s, object1, arr_object), cb0);
        cb0.r(false);
        return object1;
    }

    public static final float P(long v, float f, se se0) {
        long v1 = AI.b(v);
        if(BI.a(v1, 0x100000000L)) {
            return ((double)se0.p()) > 1.05 ? AI.c(v) / AI.c(se0.e0(f)) * f : se0.Q(v);
        }
        return BI.a(v1, 0x200000000L) ? AI.c(v) * f : NaNf;
    }

    public static int Q(CharSequence charSequence0, int v) {
        if(v >= charSequence0.length()) {
            return -1;
        }
        if(charSequence0.charAt(v) == 60) {
            while(true) {
                ++v;
                if(v >= charSequence0.length()) {
                    break;
                }
                int v1 = charSequence0.charAt(v);
                if(v1 == 10 || v1 == 60) {
                    break;
                }
                switch(v1) {
                    case 62: {
                        return v + 1;
                    }
                    case 92: {
                        if(ol.D(charSequence0, v + 1)) {
                            break;
                        }
                        continue;
                    }
                    default: {
                        continue;
                    }
                }
                ++v;
            }
            return -1;
        }
        int v2 = 0;
        int v3 = v;
        while(v3 < charSequence0.length()) {
            int v4 = charSequence0.charAt(v3);
            switch(v4) {
                case 0: 
                case 0x20: {
                    return v3 == v ? -1 : v3;
                label_21:
                    if(Character.isISOControl(((char)v4))) {
                        return v3 == v ? -1 : v3;
                    }
                    break;
                }
                case 40: {
                    ++v2;
                    if(v2 > 0x20) {
                        return -1;
                    }
                    break;
                }
                case 41: {
                    if(v2 == 0) {
                        return v3;
                    }
                    --v2;
                    break;
                }
                case 92: {
                    if(ol.D(charSequence0, v3 + 1)) {
                        ++v3;
                    }
                    break;
                }
                default: {
                    goto label_21;
                }
            }
            ++v3;
        }
        return charSequence0.length();
    }

    public static int R(CharSequence charSequence0, int v) {
        while(v < charSequence0.length()) {
            switch(charSequence0.charAt(v)) {
                case 91: {
                    return -1;
                }
                case 92: {
                    if(ol.D(charSequence0, v + 1)) {
                        ++v;
                    }
                    break;
                }
                case 93: {
                    return v;
                }
            }
            ++v;
        }
        return charSequence0.length();
    }

    public static int S(CharSequence charSequence0, int v, char c) {
        while(v < charSequence0.length()) {
            int v1 = charSequence0.charAt(v);
            if(v1 != 92 || !ol.D(charSequence0, v + 1)) {
                if(v1 == c) {
                    return v;
                }
                if(c == 41 && v1 == 40) {
                    return -1;
                }
            }
            else {
                ++v;
            }
            ++v;
        }
        return charSequence0.length();
    }

    public static final boolean T(ui ui0, ui ui1, int v, x1 x10) {
        bt bt0 = new bt(new ui[16]);
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt1 = new bt(new is[16]);
        is is1 = is0.E;
        if(is1 == null) {
            Lm.i(bt1, is0);
        }
        else {
            bt1.b(is1);
        }
        while(bt1.k()) {
            is is2 = (is)bt1.m(bt1.B - 1);
            if((is2.C & 0x400) == 0) {
                Lm.i(bt1, is2);
            }
            else {
                while(is2 != null) {
                    if((is2.B & 0x400) != 0) {
                        bt bt2 = null;
                        while(is2 != null) {
                            if(is2 instanceof ui) {
                                bt0.b(((ui)is2));
                            }
                            else if((is2.B & 0x400) != 0 && is2 instanceof ke) {
                                is is3 = ((ke)is2).N;
                                int v1 = 0;
                                while(is3 != null) {
                                    if((is3.B & 0x400) != 0) {
                                        ++v1;
                                        if(v1 == 1) {
                                            is2 = is3;
                                        }
                                        else {
                                            if(bt2 == null) {
                                                bt2 = new bt(new is[16]);
                                            }
                                            if(is2 != null) {
                                                bt2.b(is2);
                                                is2 = null;
                                            }
                                            bt2.b(is3);
                                        }
                                    }
                                    is3 = is3.E;
                                }
                                if(v1 != 1) {
                                    goto label_41;
                                }
                                continue;
                            }
                        label_41:
                            is2 = Lm.o(bt2);
                        }
                        break;
                    }
                    is2 = is2.E;
                }
            }
        }
        while(bt0.k()) {
            ui ui2 = Ik.p(bt0, CM.r(ui1), v);
            if(ui2 == null) {
                return false;
            }
            if(ui2.D0().a) {
                return ((Boolean)x10.n(ui2)).booleanValue();
            }
            if(Ik.s(ui2, ui1, v, x10)) {
                return true;
            }
            bt0.l(ui2);
        }
        return false;
    }

    public static final void U(View view0, dp dp0) {
        view0.setTag(0x7F070057, dp0);  // id:view_tree_lifecycle_owner
    }

    public static final void V(Spannable spannable0, long v, int v1, int v2) {
        if(v != M9.h) {
            spannable0.setSpan(new ForegroundColorSpan(Fd.M(v)), v1, v2, 33);
        }
    }

    public static final void W(Spannable spannable0, long v, se se0, int v1, int v2) {
        long v3 = AI.b(v);
        if(BI.a(v3, 0x100000000L)) {
            spannable0.setSpan(new AbsoluteSizeSpan(Pr.z(se0.Q(v)), false), v1, v2, 33);
            return;
        }
        if(BI.a(v3, 0x200000000L)) {
            spannable0.setSpan(new RelativeSizeSpan(AI.c(v)), v1, v2, 33);
        }
    }

    // Deobfuscation rating: LOW(20)
    public static final String X(Object object0) {
        return object0.getClass().isAnonymousClass() ? object0.getClass().getName() + '@' + String.format("%07x", Arrays.copyOf(new Object[]{System.identityHashCode(object0)}, 1)) : object0.getClass().getSimpleName() + '@' + String.format("%07x", Arrays.copyOf(new Object[]{System.identityHashCode(object0)}, 1));
    }

    public static final long Y(long v, int v1) {
        return v1 == 1 ? Fd.d(xb.j(v), xb.h(v), xb.i(v), xb.g(v)) : Fd.d(xb.i(v), xb.g(v), xb.j(v), xb.h(v));
    }

    public static final Boolean Z(ui ui0, int v, x1 x10) {
        int v1 = ui0.E0().ordinal();
        if(v1 != 0) {
            switch(v1) {
                case 1: {
                    ui ui1 = CM.t(ui0);
                    if(ui1 != null) {
                        switch(ui1.E0().ordinal()) {
                            case 1: {
                                Boolean boolean0 = Ik.Z(ui1, v, x10);
                                if(!Jk.j(boolean0, Boolean.FALSE)) {
                                    return boolean0;
                                }
                                if(ui1.E0() != ti.A) {
                                    throw new IllegalStateException("Searching for active node in inactive hierarchy");
                                }
                                ui ui2 = CM.q(ui1);
                                if(ui2 == null) {
                                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                                }
                                return Boolean.valueOf(Ik.s(ui0, ui2, v, x10));
                            }
                            case 0: 
                            case 2: {
                                return Boolean.valueOf(Ik.s(ui0, ui1, v, x10));
                            }
                            case 3: {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            default: {
                                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                            }
                        }
                    }
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                case 2: {
                    break;
                }
                case 3: {
                    return ui0.D0().a ? ((Boolean)x10.n(ui0)) : false;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        return Boolean.valueOf(Ik.q(ui0, v, x10));
    }

    public static final void a(js js0, Ko ko0, Bv bv0, boolean z, Pd pd0, boolean z1, int v, m6 m60, d5 d50, n6 n60, b5 b50, bj bj0, cb cb0, int v1, int v2) {
        b5 b51;
        n6 n61;
        int v5;
        h1 h12;
        h1 h11;
        yo yo1;
        cb0.W(0x25001C13);
        int v3 = (v1 & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v3 |= (cb0.f(ko0) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v3 |= (cb0.f(bv0) ? 0x100 : 0x80);
        }
        if((v1 & 0x1C00) == 0) {
            v3 |= (cb0.g(z) ? 0x800 : 0x400);
        }
        if((0xE000 & v1) == 0) {
            v3 |= (cb0.g(true) ? 0x4000 : 0x2000);
        }
        if((0x70000 & v1) == 0) {
            v3 |= (cb0.f(pd0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x380000) == 0) {
            v3 |= (cb0.g(z1) ? 0x100000 : 0x80000);
        }
        int v4 = (v1 & 0xE000000) == 0 ? v3 | 0xC00000 | (cb0.f(m60) ? 0x4000000 : 0x2000000) : v3 | 0xC00000;
        if((v1 & 0x70000000) == 0) {
            v4 |= (cb0.f(d50) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x5B6DB6DB) != 306783378 || (((v2 & 0x380) == 0 ? v2 | 54 | (cb0.h(bj0) ? 0x100 : 0x80) : v2 | 54) & 731) != 0x92 || !cb0.D()) {
            cb0.V(0xEB8300AC);
            Ws ws0 = ol.K(bj0, cb0);
            cb0.V(0x44FAF204);
            boolean z2 = cb0.f(ko0);
            yo yo0 = cb0.L();
            h1 h10 = Xa.a;
            if(z2 || yo0 == h10) {
                Qn qn0 = new Qn();  // initializer: Ljava/lang/Object;-><init>()V
                qn0.a = cl.I(0x7FFFFFFF);
                qn0.b = cl.I(0x7FFFFFFF);
                we we0 = new we(new c7(new we(new Xb(ws0, 2), B1.c0), ko0, qn0, 2), B1.c0);
                yo0 = new yo(0, 0, YE.class, we0, "value", "getValue()Ljava/lang/Object;");
                cb0.h0(yo0);
            }
            cb0.r(false);
            cb0.r(false);
            cb0.V(0x2388E847);
            cb0.V(0x1E7B2B64);
            boolean z3 = cb0.f(ko0);
            boolean z4 = cb0.f(Boolean.TRUE);
            jo jo0 = cb0.L();
            if(z3 || z4 || jo0 == h10) {
                jo0 = new jo(ko0);
                cb0.h0(jo0);
            }
            cb0.r(false);
            cb0.r(false);
            cb0.V(0x2E20B340);
            cb0.V(0xE2A708A4);
            ob ob0 = cb0.L();
            if(ob0 == h10) {
                ob ob1 = new ob(qJ.C(cb0));
                cb0.h0(ob1);
                ob0 = ob1;
            }
            cb0.r(false);
            cb0.r(false);
            ko0.x = ob0.z;
            cb0.V(183156450);
            Object[] arr_object = {ko0, bv0, Boolean.valueOf(z), Boolean.TRUE, m60, 0, 0, d50};
            cb0.V(0xDE219177);
            boolean z5 = false;
            for(int v6 = 0; v6 < 8; ++v6) {
                z5 |= cb0.f(arr_object[v6]);
            }
            Bo bo0 = cb0.L();
            if(z5 || bo0 == h10) {
                yo1 = yo0;
                h11 = h10;
                Bo bo1 = new Bo(ko0, bv0, z, yo0, d50, null, 0, m60, null);
                cb0.h0(bo1);
                bo0 = bo1;
            }
            else {
                yo1 = yo0;
                h11 = h10;
            }
            cb0.r(false);
            cb0.r(false);
            pv pv0 = ol.I(cb0);
            Xu xu0 = Xu.z;
            js js1 = js0.d(ko0.n).d(ko0.o);
            cb0.V(0x3FC8FE51);
            cb0.V(0x2E20B340);
            cb0.V(0xE2A708A4);
            ob ob2 = cb0.L();
            if(ob2 == h11) {
                ob ob3 = new ob(qJ.C(cb0));
                cb0.h0(ob3);
                ob2 = ob3;
            }
            cb0.r(false);
            Ob ob4 = ob2.z;
            cb0.r(false);
            Object[] arr_object1 = {yo1, jo0, xu0, Boolean.valueOf(z1)};
            cb0.V(0xDE219177);
            boolean z6 = false;
            for(int v7 = 0; v7 < 4; ++v7) {
                z6 |= cb0.f(arr_object1[v7]);
            }
            js js2 = cb0.L();
            if(z6 || js2 == h11) {
                H1 h13 = new H1(15, yo1);
                nB nB0 = new nB(new lo(jo0, 0), new lo(jo0, 1), z);
                h12 = h11;
                no no0 = z1 ? new no(true, ob4, jo0) : null;
                d4 d40 = z1 ? new d4(yo1, ob4, jo0, 7) : null;
                jo0.getClass();
                ko ko1 = new ko(h13, true, nB0, no0, d40, new E9(-1, 1));
                js2 = uC.a(gs.a, false, ko1);
                cb0.h0(js2);
            }
            else {
                h12 = h11;
            }
            cb0.r(false);
            js js3 = js1.d(js2);
            cb0.r(false);
            js js4 = js3.d(x9.b);
            cb0.V(0x90187C8A);
            cb0.V(0x1E7B2B64);
            boolean z7 = cb0.f(ko0);
            boolean z8 = cb0.f(0);
            po po0 = cb0.L();
            if(z8 || z7 || po0 == h12) {
                po0 = new po(ko0, 0);
                cb0.h0(po0);
            }
            cb0.r(false);
            cb0.r(false);
            Object object0 = cb0.k(mb.k);
            cb0.V(0x4F5D0C29);
            if(z1) {
                U6 u60 = ko0.q;
                Object[] arr_object2 = {po0, u60, Boolean.valueOf(z), ((jn)object0), xu0};
                cb0.V(0xDE219177);
                boolean z9 = false;
                for(int v8 = 0; v8 < 5; ++v8) {
                    z9 |= cb0.f(arr_object2[v8]);
                }
                Vn vn0 = cb0.L();
                if(z9 || vn0 == h12) {
                    vn0 = new Vn(po0, u60, z, ((jn)object0), xu0);
                    cb0.h0(vn0);
                }
                cb0.r(false);
                js4 = js4.d(vn0);
            }
            cb0.r(false);
            js js5 = js4.d(pv0.b());
            jn jn0 = (jn)cb0.k(mb.k);
            cl.f(yo1, a.b(js5, ko0, xu0, pv0, z1, !z, pd0, ko0.e), ko0.w, bo0, cb0, 0);
            n61 = null;
            b51 = null;
            v5 = 0;
        }
        else {
            cb0.Q();
            v5 = v;
            n61 = n60;
            b51 = b50;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new zo(js0, ko0, bv0, z, pd0, z1, v5, m60, d50, n61, b51, bj0, v1, v2);
        }
    }

    public static final void b(long v, yI yI0, dj dj0, cb cb0, int v1) {
        cb0.W(0x5833CFC8);
        int v2 = (v1 & 6) == 0 ? (cb0.e(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (cb0.f(yI0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (cb0.h(dj0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !cb0.D()) {
            yI yI1 = ((yI)cb0.k(kI.a)).e(yI0);
            M9 m90 = new M9(v);
            qJ.d(new yy[]{Gb.a.a(m90), kI.a.a(yI1)}, dj0, cb0, v2 >> 3 & 0x70);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new xy(v, yI0, dj0, v1);
        }
    }

    public static final void c(js js0, Ca ca0, cb cb0, int v) {
        cb0.W(0x8284C1D0);
        int v1 = (v & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.h(ca0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !cb0.D()) {
            c3 c30 = c3.h;
            cb0.V(-1323940314);
            int v2 = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca1 = Ik.K(js0);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb0);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, Sa.e, c30);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v2)) {
                C4.q(v2, cb0, v2, d20);
            }
            C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
            ca0.k(cb0, ((int)(((v1 << 3 & 0x70 | (v1 >> 3 & 14 | 0x180)) << 9 & 0x1C00 | 6) >> 9 & 14)));
            cb0.r(false);
            cb0.r(true);
            cb0.r(false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new d3(js0, ca0, v, 1);
        }
    }

    public static final int d(int v, bt bt0) {
        int v1 = bt0.B - 1;
        int v2 = 0;
        while(v2 < v1) {
            int v3 = (v1 - v2) / 2 + v2;
            Object[] arr_object = bt0.z;
            int v4 = ((Tl)arr_object[v3]).a;
            if(v4 == v) {
                return v3;
            }
            if(v4 < v) {
                v2 = v3 + 1;
                if(v >= ((Tl)arr_object[v2]).a) {
                    continue;
                }
                return v3;
            }
            v1 = v3 - 1;
        }
        return v2;
    }

    public static final boolean e(Vy vy0, Vy vy1, Vy vy2, int v) {
        float f8;
        if(!Ik.f(v, vy2, vy0) && Ik.f(v, vy1, vy0)) {
            float f = vy2.b;
            float f1 = vy2.d;
            float f2 = vy2.a;
            float f3 = vy2.c;
            float f4 = vy0.d;
            float f5 = vy0.b;
            float f6 = vy0.c;
            float f7 = vy0.a;
            if(fi.a(v, 3)) {
                if(f7 < f3) {
                    return true;
                }
                goto label_20;
            }
            if(fi.a(v, 4)) {
                if(f6 > f2) {
                    return true;
                }
                goto label_20;
            }
            if(fi.a(v, 5)) {
                if(f5 < f1) {
                    return true;
                }
                goto label_20;
            }
            if(!fi.a(v, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if(f4 <= f) {
            label_20:
                if(!fi.a(v, 3) && !fi.a(v, 4)) {
                    if(fi.a(v, 3)) {
                        f8 = f7 - vy1.c;
                    }
                    else {
                        if(fi.a(v, 4)) {
                            f8 = vy1.a - f6;
                            goto label_32;
                        }
                        if(fi.a(v, 5)) {
                            f8 = f5 - vy1.d;
                        }
                        else if(fi.a(v, 6)) {
                            f8 = vy1.b - f4;
                        }
                        else {
                            throw new IllegalStateException("This function should only be used for 2-D focus search");
                        }
                    }
                label_32:
                    float f9 = Math.max(0.0f, f8);
                    if(fi.a(v, 3)) {
                        return f9 < Math.max(1.0f, f7 - f2);
                    }
                    if(fi.a(v, 4)) {
                        return f9 < Math.max(1.0f, f3 - f6);
                    }
                    if(fi.a(v, 5)) {
                        return f9 < Math.max(1.0f, f5 - f);
                    }
                    if(!fi.a(v, 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                    return f9 < Math.max(1.0f, f1 - f4);
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean f(int v, Vy vy0, Vy vy1) {
        if((fi.a(v, 3) ? true : fi.a(v, 4))) {
            return vy0.d > vy1.b && vy0.b < vy1.d;
        }
        if(!(fi.a(v, 5) ? true : fi.a(v, 6))) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        return vy0.c > vy1.a && vy0.a < vy1.c;
    }

    public static final oa g(bj bj0, Object object0, oa oa0) {
        try {
            bj0.n(object0);
            return oa0;
        }
        catch(Throwable throwable0) {
            if(oa0 != null && oa0.getCause() != throwable0) {
                Fd.k(oa0, throwable0);
                return oa0;
            }
            return new oa("Exception in undelivered element handler for " + object0, throwable0);  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    // Deobfuscation rating: LOW(20)
    public static final boolean h(tx tx0) {
        return !tx0.h && tx0.d;
    }

    // Deobfuscation rating: LOW(30)
    public static final boolean i(tx tx0) {
        return !tx0.b() && tx0.h && !tx0.d;
    }

    // Deobfuscation rating: LOW(20)
    public static final boolean j(tx tx0) {
        return tx0.h && !tx0.d;
    }

    public static final void k(ui ui0, bt bt0) {
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt1 = new bt(new is[16]);
        is is1 = is0.E;
        if(is1 == null) {
            Lm.i(bt1, is0);
        }
        else {
            bt1.b(is1);
        }
        while(bt1.k()) {
            is is2 = (is)bt1.m(bt1.B - 1);
            if((is2.C & 0x400) == 0) {
                Lm.i(bt1, is2);
            }
            else {
                while(is2 != null) {
                    if((is2.B & 0x400) != 0) {
                        bt bt2 = null;
                        while(is2 != null) {
                            if(!(is2 instanceof ui)) {
                                if((is2.B & 0x400) != 0 && is2 instanceof ke) {
                                    is is3 = ((ke)is2).N;
                                    int v = 0;
                                    while(is3 != null) {
                                        if((is3.B & 0x400) != 0) {
                                            ++v;
                                            if(v == 1) {
                                                is2 = is3;
                                            }
                                            else {
                                                if(bt2 == null) {
                                                    bt2 = new bt(new is[16]);
                                                }
                                                if(is2 != null) {
                                                    bt2.b(is2);
                                                    is2 = null;
                                                }
                                                bt2.b(is3);
                                            }
                                        }
                                        is3 = is3.E;
                                    }
                                    if(v != 1) {
                                        goto label_44;
                                    }
                                    continue;
                                }
                            }
                            else if(((ui)is2).L) {
                                if(((ui)is2).D0().a) {
                                    bt0.b(((ui)is2));
                                }
                                else {
                                    Ik.k(((ui)is2), bt0);
                                }
                            }
                        label_44:
                            is2 = Lm.o(bt2);
                        }
                        break;
                    }
                    is2 = is2.E;
                }
            }
        }
    }

    public abstract boolean l(wy arg1);

    public static KA m(Bundle bundle0, Bundle bundle1) {
        if(bundle0 == null) {
            if(bundle1 == null) {
                return new KA();
            }
            HashMap hashMap0 = new HashMap();
            for(Object object0: bundle1.keySet()) {
                hashMap0.put(((String)object0), bundle1.get(((String)object0)));
            }
            return new KA(hashMap0);
        }
        bundle0.setClassLoader(KA.class.getClassLoader());
        ArrayList arrayList0 = bundle0.getParcelableArrayList("keys");
        ArrayList arrayList1 = bundle0.getParcelableArrayList("values");
        if(arrayList0 == null || arrayList1 == null || arrayList0.size() != arrayList1.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            linkedHashMap0.put(((String)arrayList0.get(v1)), arrayList1.get(v1));
        }
        return new KA(linkedHashMap0);
    }

    public static final boolean n(int v, int v1) {
        return v == v1;
    }

    public static final boolean o(int v, int v1) {
        return v == v1;
    }

    public static final ui p(bt bt0, Vy vy0, int v) {
        Vy vy1;
        if(fi.a(v, 3)) {
            vy1 = vy0.e(vy0.c() + 1.0f, 0.0f);
        }
        else {
            if(fi.a(v, 4)) {
                vy1 = vy0.e(-(vy0.c() + 1.0f), 0.0f);
                goto label_11;
            }
            if(fi.a(v, 5)) {
                vy1 = vy0.e(0.0f, vy0.b() + 1.0f);
            }
            else if(fi.a(v, 6)) {
                vy1 = vy0.e(0.0f, -(vy0.b() + 1.0f));
            }
            else {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
        }
    label_11:
        int v1 = bt0.B;
        ui ui0 = null;
        if(v1 > 0) {
            Object[] arr_object = bt0.z;
            int v2 = 0;
            while(true) {
                ui ui1 = (ui)arr_object[v2];
                if(CM.x(ui1)) {
                    Vy vy2 = CM.r(ui1);
                    if(Ik.F(v, vy2, vy0) && (!Ik.F(v, vy1, vy0) || Ik.e(vy0, vy2, vy1, v) || !Ik.e(vy0, vy1, vy2, v) && Ik.G(v, vy0, vy2) < Ik.G(v, vy0, vy1))) {
                        ui0 = ui1;
                        vy1 = vy2;
                    }
                }
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        return ui0;
    }

    public static final boolean q(ui ui0, int v, bj bj0) {
        Vy vy1;
        bt bt0 = new bt(new ui[16]);
        Ik.k(ui0, bt0);
        boolean z = true;
        if(bt0.B <= 1) {
            Object object0 = bt0.j() ? null : bt0.z[0];
            return ((ui)object0) == null ? false : ((Boolean)bj0.n(((ui)object0))).booleanValue();
        }
        if(fi.a(v, 7)) {
            v = 4;
        }
        if((fi.a(v, 4) ? true : fi.a(v, 6))) {
            Vy vy0 = CM.r(ui0);
            vy1 = new Vy(vy0.a, vy0.b, vy0.a, vy0.b);
        }
        else {
            if(!fi.a(v, 3)) {
                z = fi.a(v, 5);
            }
            if(!z) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            Vy vy2 = CM.r(ui0);
            vy1 = new Vy(vy2.c, vy2.d, vy2.c, vy2.d);
        }
        ui ui1 = Ik.p(bt0, vy1, v);
        return ui1 == null ? false : ((Boolean)bj0.n(ui1)).booleanValue();
    }

    public static int[] r(int v, BigInteger bigInteger0) {
        if(bigInteger0.signum() < 0 || bigInteger0.bitLength() > v) {
            throw new IllegalArgumentException();
        }
        int v1 = v + 0x1F >> 5;
        int[] arr_v = new int[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_v[v2] = bigInteger0.intValue();
            bigInteger0 = bigInteger0.shiftRight(0x20);
        }
        return arr_v;
    }

    public static final boolean s(ui ui0, ui ui1, int v, x1 x10) {
        if(Ik.T(ui0, ui1, v, x10)) {
            return true;
        }
        Boolean boolean0 = (Boolean)Wl.Q(ui0, v, new ru(ui0, ui1, v, x10, 1));
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public static final dp t(View view0) {
        Ah ah0 = new Ah(NC.W(NC.V(view0, hK.L), hK.M));
        return !ah0.hasNext() ? null : ((dp)ah0.next());
    }

    public abstract Object u(wy arg1);

    public static Q9 v(cb cb0) {
        return (Q9)cb0.k(R9.a);
    }

    public static final Ok w() {
        Ok ok0 = Ik.a;
        if(ok0 != null) {
            return ok0;
        }
        Nk nk0 = new Nk("Filled.KeyboardArrowUp");
        GE gE0 = new GE(M9.b);
        ArrayList arrayList0 = new ArrayList(0x20);
        arrayList0.add(new gw(7.41f, 15.41f));
        arrayList0.add(new fw(12.0f, 10.83f));
        arrayList0.add(new kw(4.59f, 4.58f));
        arrayList0.add(new fw(18.0f, 14.0f));
        arrayList0.add(new kw(-6.0f, -6.0f));
        arrayList0.add(new kw(-6.0f, 6.0f));
        arrayList0.add(cw.b);
        Nk.a(nk0, arrayList0, gE0);
        Ok ok1 = nk0.b();
        Ik.a = ok1;
        return ok1;
    }

    public static final Object x(tC tC0, DC dC0) {
        Object object0 = tC0.z.get(dC0);
        return object0 == null ? null : object0;
    }

    public static final Ok y() {
        Ok ok0 = Ik.b;
        if(ok0 != null) {
            return ok0;
        }
        Nk nk0 = new Nk("Filled.Security");
        GE gE0 = new GE(M9.b);
        aw aw0 = new aw(0);
        aw0.g(12.0f, 1.0f);
        aw0.e(3.0f, 5.0f);
        aw0.k(6.0f);
        aw0.c(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        aw0.c(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        aw0.e(21.0f, 5.0f);
        aw0.f(-9.0f, -4.0f);
        aw0.a();
        aw0.g(12.0f, 11.99f);
        aw0.d(7.0f);
        aw0.c(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        aw0.e(12.0f, 12.0f);
        aw0.e(5.0f, 12.0f);
        aw0.e(5.0f, 6.3f);
        aw0.f(7.0f, -3.11f);
        aw0.k(8.8f);
        aw0.a();
        Nk.a(nk0, aw0.a, gE0);
        Ok ok1 = nk0.b();
        Ik.b = ok1;
        return ok1;
    }

    public static final R4 z(ZH zH0) {
        zH0.a.getClass();
        return zH0.a.a(sI.e(zH0.b), sI.d(zH0.b));
    }
}

