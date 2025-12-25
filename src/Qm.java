import android.graphics.Typeface;
import android.util.Log;
import android.view.KeyEvent;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.LinkedHashMap;

public class Qm implements Jc, Pm, Wx, Yt, cD {
    public final int z;

    public Qm() {
        this.z = 4;
        super();
        new LinkedHashMap(0, 0.75f, true);
    }

    public Qm(int v) {
        this.z = v;
        super();
    }

    @Override  // Wx
    public void a(int v, Serializable serializable0) {
        String s;
        if(this.z != 21) {
            switch(v) {
                case 1: {
                    s = "RESULT_INSTALL_SUCCESS";
                    break;
                }
                case 2: {
                    s = "RESULT_ALREADY_INSTALLED";
                    break;
                }
                case 3: {
                    s = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                }
                case 4: {
                    s = "RESULT_NOT_WRITABLE";
                    break;
                }
                case 5: {
                    s = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                }
                case 6: {
                    s = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                }
                case 7: {
                    s = "RESULT_IO_EXCEPTION";
                    break;
                }
                case 8: {
                    s = "RESULT_PARSE_EXCEPTION";
                    break;
                }
                case 10: {
                    s = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                }
                case 11: {
                    s = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
                }
                default: {
                    s = "";
                }
            }
            if(v == 6 || v == 7 || v == 8) {
                Log.e("ProfileInstaller", s, ((Throwable)serializable0));
            }
        }
    }

    @Override  // cD
    public Jk b(long v, jn jn0, se se0) {
        return new Yu(ol.e(Wt.b, v));
    }

    @Override  // Yt
    public int c(int v) {
        return v;
    }

    @Override  // Yt
    public int d(int v) {
        return v;
    }

    @Override  // Pm
    public int e(KeyEvent keyEvent0) {
        boolean z = true;
        int v = 0;
        if(this.z != 0) {
            if(keyEvent0.isShiftPressed() && keyEvent0.isAltPressed()) {
                long v1 = ol.c(keyEvent0.getKeyCode());
                if(Jm.a(v1, Kr.i)) {
                    return 41;
                }
                if(Jm.a(v1, Kr.j)) {
                    return 42;
                }
                if(Jm.a(v1, Kr.k)) {
                    return 33;
                }
                if(Jm.a(v1, Kr.l)) {
                    return 34;
                }
            }
            else if(keyEvent0.isAltPressed()) {
                long v2 = ol.c(keyEvent0.getKeyCode());
                if(Jm.a(v2, Kr.i)) {
                    return 9;
                }
                if(Jm.a(v2, Kr.j)) {
                    return 10;
                }
                if(Jm.a(v2, Kr.k)) {
                    return 15;
                }
                if(Jm.a(v2, Kr.l)) {
                    v = 16;
                }
            }
            return v == 0 ? Sm.a.e(keyEvent0) : v;
        }
        if(keyEvent0.isCtrlPressed() && keyEvent0.isShiftPressed()) {
            return Jm.a(ol.c(keyEvent0.getKeyCode()), Kr.g) ? 0x2F : 0;
        }
        if(keyEvent0.isCtrlPressed()) {
            long v3 = Lm.J(keyEvent0);
            if(!Jm.a(v3, Kr.b)) {
                z = Jm.a(v3, Kr.q);
            }
            if(z) {
                return 17;
            }
            if(Jm.a(v3, Kr.d)) {
                return 18;
            }
            if(Jm.a(v3, Kr.f)) {
                return 19;
            }
            if(Jm.a(v3, Kr.a)) {
                return 26;
            }
            if(!Jm.a(v3, Kr.e)) {
                return Jm.a(v3, Kr.g) ? 46 : 0;
            }
            return 0x2F;
        }
        if(!keyEvent0.isCtrlPressed()) {
            if(keyEvent0.isShiftPressed()) {
                long v4 = ol.c(keyEvent0.getKeyCode());
                if(Jm.a(v4, Kr.i)) {
                    return 27;
                }
                if(Jm.a(v4, Kr.j)) {
                    return 28;
                }
                if(Jm.a(v4, Kr.k)) {
                    return 29;
                }
                if(Jm.a(v4, Kr.l)) {
                    return 30;
                }
                if(Jm.a(v4, Kr.m)) {
                    return 0x1F;
                }
                if(Jm.a(v4, Kr.n)) {
                    return 0x20;
                }
                if(Jm.a(v4, Kr.o)) {
                    return 39;
                }
                if(Jm.a(v4, Kr.p)) {
                    return 40;
                }
                return Jm.a(v4, Kr.q) ? 18 : 0;
            }
            long v5 = ol.c(keyEvent0.getKeyCode());
            if(Jm.a(v5, Kr.i)) {
                return 1;
            }
            if(Jm.a(v5, Kr.j)) {
                return 2;
            }
            if(Jm.a(v5, Kr.k)) {
                return 11;
            }
            if(Jm.a(v5, Kr.l)) {
                return 12;
            }
            if(Jm.a(v5, Kr.m)) {
                return 13;
            }
            if(Jm.a(v5, Kr.n)) {
                return 14;
            }
            if(Jm.a(v5, Kr.o)) {
                return 7;
            }
            if(Jm.a(v5, Kr.p)) {
                return 8;
            }
            if(Jm.a(v5, Kr.r)) {
                return 44;
            }
            if(Jm.a(v5, Kr.s)) {
                return 20;
            }
            if(Jm.a(v5, Kr.t)) {
                return 21;
            }
            if(!Jm.a(v5, Kr.u)) {
                if(!Jm.a(v5, Kr.v)) {
                    if(!Jm.a(v5, Kr.w)) {
                        return Jm.a(v5, Kr.x) ? 45 : 0;
                    }
                    return 17;
                }
                return 19;
            }
            return 18;
        }
        return 0;
    }

    // This method was un-flattened
    public static final void f(Qm qm0) {
        Object object1;
        do {
            bF bF0 = Ry.v;
            Mw mw0 = (Mw)bF0.getValue();
            Lw lw0 = (Lw)mw0;
            yw yw0 = lw0.B;
            wp wp0 = (wp)yw0.get(qm0);
            if(wp0 != null) {
                jJ jJ0 = yw0.z.v((qm0 == null ? 0 : qm0.hashCode()), qm0, 0);
                if(yw0.z != jJ0) {
                    yw0 = jJ0 == null ? yw.B : new yw(jJ0, yw0.A - 1);
                }
                B1 b10 = B1.R;
                Object object0 = wp0.a;
                if(object0 == b10) {
                    object1 = wp0.b;
                }
                else {
                    object1 = wp0.b;
                    yw0 = yw0.c(object0, new wp(((wp)yw0.get(object0)).a, object1));
                }
                if(object1 != b10) {
                    yw0 = yw0.c(object1, new wp(object0, ((wp)yw0.get(object1)).b));
                }
                Object object2 = object0 == b10 ? object1 : lw0.z;
                if(object1 != b10) {
                    object0 = lw0.A;
                }
                lw0 = new Lw(object2, object0, yw0);
            }
            if(mw0 == lw0) {
                break;
            }
            yg yg0 = Wl.g;
            if(mw0 == null) {
                mw0 = yg0;
            }
        }
        while(!bF0.i(mw0, lw0));
    }

    public static Typeface g(String s, Vi vi0, int v) {
        if(Ti.a(v, 0) && Jk.j(vi0, Vi.B) && (s == null || s.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return s == null ? Typeface.create(Typeface.DEFAULT, vi0.z, Ti.a(v, 1)) : Typeface.create(Typeface.create(s, 0), vi0.z, Ti.a(v, 1));
    }

    public static Typeface h(String s, Vi vi0, int v) {
        if(Ti.a(v, 0) && Jk.j(vi0, Vi.B) && (s == null || s.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int v1 = Lm.H(vi0, v);
        return s == null || s.length() == 0 ? Typeface.defaultFromStyle(v1) : Typeface.create(s, v1);
    }

    public Typeface i(tj tj0, Vi vi0, int v) {
        if(this.z != 18) {
            String s = tj0.d;
            int v1 = vi0.z / 100;
            if(v1 >= 0 && v1 < 2) {
                s = s + "-thin";
            }
            else if(2 <= v1 && v1 < 4) {
                s = s + "-light";
            }
            else if(v1 != 4) {
                if(v1 == 5) {
                    s = s + "-medium";
                }
                else if((6 > v1 || v1 >= 8) && 8 <= v1 && v1 < 11) {
                    s = s + "-black";
                }
            }
            Typeface typeface0 = null;
            if(s.length() != 0) {
                Typeface typeface1 = Qm.h(s, vi0, v);
                if(!Jk.j(typeface1, Typeface.create(Typeface.DEFAULT, Lm.H(vi0, v))) && !Jk.j(typeface1, Qm.h(null, vi0, v))) {
                    typeface0 = typeface1;
                }
            }
            return typeface0 == null ? Qm.h(tj0.d, vi0, v) : typeface0;
        }
        return Qm.g(tj0.d, vi0, v);
    }

    public int j() {
        return this.z == 8 ? 16 : 8;
    }

    private final void k(int v, Serializable serializable0) {
    }

    public tv l(byte[] arr_b) {
        bg bg0;
        switch(this.z) {
            case 12: {
                try {
                    y y1 = y.u(arr_b);
                    if(y1.size() != 6) {
                        throw new g8("malformed sequence in DSA private key");
                    }
                    m m0 = m.r(y1.v(1));
                    m m1 = m.r(y1.v(2));
                    m m2 = m.r(y1.v(3));
                    m m3 = m.r(y1.v(4));
                    m m4 = m.r(y1.v(5));
                    xd xd0 = new xd(m0.s(), m1.s(), m2.s());
                    MF mF0 = new MF(new A1(vM.u, xd0), m3);
                    xd xd1 = new xd(m0.s(), m1.s(), m2.s());
                    return new tv(mF0, new Nx(new A1(vM.u, xd1), m4));
                }
                catch(IOException iOException1) {
                }
                catch(Exception exception1) {
                    throw new g8("problem creating DSA private key: " + exception1.toString(), exception1, 1);
                }
                throw iOException1;
            }
            case 13: {
                try {
                    y y2 = y.u(arr_b);
                    if(y2 == null) {
                        bg0 = null;
                    }
                    else {
                        y y3 = y.u(y2);
                        bg0 = new bg();  // initializer: Ljava/lang/Object;-><init>()V
                        bg0.z = y3;
                    }
                    v v0 = bg0.i(0, -1);
                    A1 a11 = new A1(vM.p, v0);
                    Nx nx0 = new Nx(a11, bg0);
                    if(((c)bg0.i(1, 3)) != null) {
                        byte[] arr_b1 = ((c)bg0.i(1, 3)).s();
                        MF mF1 = new MF();  // initializer: Ljava/lang/Object;-><init>()V
                        mF1.A = new Vc(arr_b1, 0);  // initializer: Lc;-><init>([BI)V
                        mF1.z = a11;
                        return new tv(mF1, nx0);
                    }
                    return new tv(null, nx0);
                }
                catch(IOException iOException2) {
                }
                catch(Exception exception2) {
                    throw new g8("problem creating EC private key: " + exception2.toString(), exception2, 1);
                }
                throw iOException2;
            }
            default: {
                try {
                    y y0 = y.u(arr_b);
                    if(y0.size() != 9) {
                        throw new g8("malformed sequence in RSA private key");
                    }
                    Ay ay0 = Ay.i(y0);
                    BigInteger bigInteger0 = ay0.A;
                    BigInteger bigInteger1 = ay0.B;
                    By by0 = new By();  // initializer: Ljava/lang/Object;-><init>()V
                    by0.z = bigInteger0;
                    by0.A = bigInteger1;
                    A1 a10 = new A1(yv.a, bd.A);
                    return new tv(new MF(a10, by0), new Nx(a10, ay0));
                }
                catch(IOException iOException0) {
                }
                catch(Exception exception0) {
                    throw new g8("problem creating RSA private key: " + exception0.toString(), exception0, 1);
                }
                throw iOException0;
            }
        }
    }

    public void m(Bx bx0, int v, int v1) {
    }

    @Override
    public String toString() {
        return this.z == 27 ? "RectangleShape" : super.toString();
    }
}

