import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build.VERSION;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.draw.a;

public abstract class Fk {
    public static final js a;

    static {
        Fk.a = c.l(gs.a, Bk.a);
    }

    public static final void a(Ok ok0, String s, js js0, long v, cb cb0, int v1, int v2) {
        long v4;
        js js1;
        long v6;
        r6 r60;
        long v5;
        js js2;
        cb0.W(0xF86FCC34);
        int v3 = (v1 & 6) == 0 ? (cb0.f(ok0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (cb0.f(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (cb0.f(js0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= ((v2 & 8) != 0 || !cb0.e(v) ? 0x400 : 0x800);
        }
        if((v3 & 0x493) != 1170 || !cb0.D()) {
            cb0.S();
            if((v1 & 1) == 0 || cb0.B()) {
                js js3 = (v2 & 4) == 0 ? js0 : gs.a;
                if((v2 & 8) == 0) {
                    js2 = js3;
                    v5 = v;
                }
                else {
                    v3 &= 0xFFFFE3FF;
                    js2 = js3;
                    v5 = ((M9)cb0.k(Gb.a)).a;
                }
            }
            else {
                cb0.Q();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                js2 = js0;
                v5 = v;
            }
            cb0.s();
            cb0.V(0x544566B0);
            se se0 = (se)cb0.k(mb.e);
            cb0.V(0x1E7B2B64);
            boolean z = cb0.f(ok0.j);
            boolean z1 = cb0.f(se0);
            mK mK0 = cb0.L();
            if(z || z1 || mK0 == Xa.a) {
                Fj fj0 = new Fj();
                Jk.q(fj0, ok0.f);
                long v7 = Jk.d(se0.O(ok0.b), se0.O(ok0.c));
                long v8 = Jk.d((Float.isNaN(ok0.d) ? xD.d(v7) : ok0.d), (Float.isNaN(ok0.e) ? xD.b(v7) : ok0.e));
                mK mK1 = new mK(fj0);
                long v9 = ok0.g;
                if(v9 == M9.h) {
                    v6 = v5;
                    r60 = null;
                }
                else {
                    v6 = v5;
                    int v10 = ok0.h;
                    BlendModeColorFilter blendModeColorFilter0 = Build.VERSION.SDK_INT >= 29 ? s6.a.a(v9, v10) : new PorterDuffColorFilter(Fd.M(v9), qJ.s0(v10));
                    r60 = new r6(v9, v10, blendModeColorFilter0);
                }
                xD xD0 = new xD(v7);
                mK1.e.setValue(xD0);
                mK1.f.setValue(Boolean.valueOf(ok0.i));
                mK1.g.g.setValue(r60);
                xD xD1 = new xD(v8);
                mK1.g.i.setValue(xD1);
                mK1.g.c = ok0.a;
                cb0.h0(mK1);
                mK0 = mK1;
            }
            else {
                v6 = v5;
            }
            cb0.r(false);
            cb0.r(false);
            Fk.b(mK0, s, js2, v6, cb0, v3 & 0x70 | 8 | v3 & 0x380 | v3 & 0x1C00);
            v4 = v6;
            js1 = js2;
        }
        else {
            cb0.Q();
            js1 = js0;
            v4 = v;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Dk(ok0, s, js1, v4, v1, v2);
        }
    }

    public static final void b(mK mK0, String s, js js0, long v, cb cb0, int v1) {
        js js2;
        r6 r60;
        h1 h11;
        cb0.W(0x80500507);
        int v2 = (v1 & 6) == 0 ? (cb0.h(mK0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (cb0.f(s) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (cb0.f(js0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (cb0.e(v) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !cb0.D()) {
            cb0.S();
            if((v1 & 1) != 0 && !cb0.B()) {
                cb0.Q();
            }
            cb0.s();
            cb0.V(0x4224CB4);
            boolean z = (v2 & 0x1C00 ^ 0xC00) > 0x800 && cb0.e(v) || (v2 & 0xC00) == 0x800;
            Object object0 = cb0.L();
            h1 h10 = Xa.a;
            if(!z && object0 != h10) {
                r60 = object0;
                h11 = h10;
            }
            else {
                h11 = h10;
                if(M9.d(v, M9.h)) {
                    r60 = null;
                }
                else {
                    BlendModeColorFilter blendModeColorFilter0 = Build.VERSION.SDK_INT >= 29 ? s6.a.a(v, 5) : new PorterDuffColorFilter(Fd.M(v), qJ.s0(5));
                    r60 = new r6(v, 5, blendModeColorFilter0);
                }
                cb0.h0(r60);
            }
            cb0.r(false);
            cb0.V(0x4224D2F);
            js js1 = gs.a;
            if(s == null) {
                js2 = js1;
            }
            else {
                cb0.V(0x4224D70);
                P1 p10 = cb0.L();
                if((v2 & 0x70) == 0x20 || p10 == h11) {
                    p10 = new P1(s, 1);
                    cb0.h0(p10);
                }
                cb0.r(false);
                js2 = uC.a(js1, false, p10);
            }
            cb0.r(false);
            if(xD.a(mK0.c(), xD.c)) {
                js1 = Fk.a;
            }
            else {
                long v3 = mK0.c();
                if(Float.isInfinite(xD.d(v3)) && Float.isInfinite(xD.b(v3))) {
                    js1 = Fk.a;
                }
            }
            M6.a(a.d(js0.d(js1), mK0, null, Mb.a, 0.0f, r60, 22).d(js2), cb0, 0);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Ek(mK0, s, js0, v, v1);
        }
    }
}

