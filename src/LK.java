import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.os.Trace;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.node.a;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Pattern;
import jeb.synthetic.TWR;

public abstract class Lk {
    public static boolean a = false;
    public static Method b;
    public static ss c;
    public static Class d;
    public static Class e;
    public static Class f;
    public static Class g;
    public static Class h;
    public static Class i;
    public static Class j;
    public static Method k;
    public static Method l;
    public static Method m;
    public static Method n;
    public static Method o;
    public static Method p;
    public static Field q;
    public static Field r;
    public static Field s;
    public static long t;
    public static Method u;

    public static final Rect A0(TextPaint textPaint0, CharSequence charSequence0, int v, int v1) {
        if(charSequence0 instanceof Spanned) {
            Class class0 = MetricAffectingSpan.class;
            if(((Spanned)charSequence0).nextSpanTransition(v - 1, v1, class0) != v1) {
                Rect rect0 = new Rect();
                Rect rect1 = new Rect();
                TextPaint textPaint1 = new TextPaint();
                while(v < v1) {
                    int v2 = ((Spanned)charSequence0).nextSpanTransition(v, v1, class0);
                    MetricAffectingSpan[] arr_metricAffectingSpan = (MetricAffectingSpan[])((Spanned)charSequence0).getSpans(v, v2, class0);
                    textPaint1.set(textPaint0);
                    for(int v3 = 0; v3 < arr_metricAffectingSpan.length; ++v3) {
                        MetricAffectingSpan metricAffectingSpan0 = arr_metricAffectingSpan[v3];
                        if(((Spanned)charSequence0).getSpanStart(metricAffectingSpan0) != ((Spanned)charSequence0).getSpanEnd(metricAffectingSpan0)) {
                            metricAffectingSpan0.updateMeasureState(textPaint1);
                        }
                    }

                    if(Build.VERSION.SDK_INT >= 29) {
                        Ev.a(textPaint1, charSequence0, v, v2, rect1);
                    }
                    else {
                        textPaint1.getTextBounds(charSequence0.toString(), v, v2, rect1);
                    }

                    int v4 = rect0.right;
                    rect0.right = rect1.width() + v4;
                    rect0.top = Math.min(rect0.top, rect1.top);
                    rect0.bottom = Math.max(rect0.bottom, rect1.bottom);
                    v = v2;
                }

                return rect0;
            }
        }

        Rect rect2 = new Rect();
        if(Build.VERSION.SDK_INT >= 29) {
            Ev.a(textPaint0, charSequence0, v, v1, rect2);
            return rect2;
        }

        textPaint0.getTextBounds(charSequence0.toString(), v, v1, rect2);
        return rect2;
    }

    public static final boolean B0(int v) [...] // Potential decryptor

    public static final vC C0(a a0) {
        is is0 = (is)a0.V.f;
        if((is0.C & 8) != 0) {
            while(is0 != null) {
                if((is0.B & 8) != 0) {
                    is is1 = is0;
                    bt bt0 = null;
                    while(is1 != null) {
                        if(is1 instanceof vC) {
                            if(((vC)is1).a0()) {
                                return (vC)is1;
                            }
                        }
                        else if((is1.B & 8) != 0 && is1 instanceof ke) {
                            is is2 = ((ke)is1).N;
                            int v = 0;
                            while(is2 != null) {
                                if((is2.B & 8) != 0) {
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
                                goto label_28;
                            }

                            continue;
                        }

                    label_28:
                        is1 = Lm.o(bt0);
                    }
                }

                if((is0.C & 8) == 0) {
                    break;
                }

                is0 = is0.E;
            }
        }

        return null;
    }

    public static final js D0(js js0, js js1) {
        Fl fl0 = new Fl();
        return js0.d(fl0).d(js1).d(fl0.c);
    }

    public static Pb E0(Pb pb0) {
        Qb qb0 = pb0 instanceof Qb ? ((Qb)pb0) : null;
        if(qb0 != null) {
            pb0 = qb0.B;
            if(pb0 == null) {
                Rb rb0 = (Rb)qb0.i().c(B1.N);
                He he0 = rb0 == null ? qb0 : new He(((yc)rb0), qb0);
                qb0.B = he0;
                return he0;
            }
        }

        return pb0;
    }

    public static final void F0(qn qn0) {
        Lm.V(qn0).y();
    }

    public static boolean G0() {
        try {
            if(Lk.u == null) {
                return Trace.isEnabled();
            }

            goto label_2;
        }
        catch(NoSuchMethodError | NoClassDefFoundError unused_ex) {
            try {
            label_2:
                Class class0 = Trace.class;
                if(Lk.u == null) {
                    Lk.t = class0.getField("TRACE_TAG_APP").getLong(null);
                    Lk.u = class0.getMethod("isTagEnabled", Long.TYPE);
                }

                return ((Boolean)Lk.u.invoke(null, Lk.t)).booleanValue();
            label_8:
                if(exception0 instanceof InvocationTargetException) {
                    goto label_9;
                }

                return false;
            }
            catch(Exception exception0) {
                goto label_8;
            }

        label_9:
            Throwable throwable0 = exception0.getCause();
            throw throwable0 instanceof RuntimeException ? ((RuntimeException)throwable0) : new RuntimeException(throwable0);
        }
    }

    public static MappedByteBuffer H0(Context context0, Uri uri0) {
        ContentResolver contentResolver0 = context0.getContentResolver();
        try(ParcelFileDescriptor parcelFileDescriptor0 = yJ.a(contentResolver0, uri0, "r", null)) {
            if(parcelFileDescriptor0 != null) {
                FileInputStream fileInputStream0 = new FileInputStream(parcelFileDescriptor0.getFileDescriptor());
                TWR.declareResource(fileInputStream0);
                TWR.useResource$NT(fileInputStream0);
                FileChannel fileChannel0 = fileInputStream0.getChannel();
                long v = fileChannel0.size();
                return fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, v);
            }
        }
        catch(IOException unused_ex) {
        }

        return null;
    }

    public static void I0(ZH zH0, kH kH0, oI oI0, in in0, iI iI0, boolean z, Yt yt0) {
        Vy vy0;
        if(!z) {
            return;
        }

        int v = yt0.d(sI.d(zH0.b));
        if(v < oI0.a.a.a.length()) {
            vy0 = oI0.b(v);
        }
        else {
            vy0 = v == 0 ? new Vy(0.0f, 0.0f, 1.0f, ((float)(((int)(rH.b(kH0.b, kH0.g, kH0.h) & 0xFFFFFFFFL))))) : oI0.b(v - 1);
        }

        long v1 = in0.z(pl.d(vy0.a, vy0.b));
        Vy vy1 = ol.e(pl.d(Wt.d(v1), Wt.e(v1)), Jk.d(vy0.c(), vy0.b()));
        if(Jk.j(((iI)iI0.a.b.get()), iI0)) {
            gI gI0 = iI0.b;
            gI0.k = new Rect(Pr.z(vy1.a), Pr.z(vy1.b), Pr.z(vy1.c), Pr.z(vy1.d));
            if(gI0.i.isEmpty()) {
                Rect rect0 = gI0.k;
                if(rect0 != null) {
                    Rect rect1 = new Rect(rect0);
                    gI0.a.requestRectangleOnScreen(rect1);
                }
            }
        }
    }

    public static int J0(InputStream inputStream0, byte[] arr_b, int v) {
        int v1;
        for(v1 = 0; v1 < v; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, v - v1);
            if(v2 < 0) {
                break;
            }
        }

        return v1;
    }

    public static final int K0(ArrayList arrayList0, int v, int v1) {
        int v2 = arrayList0.size() - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = ((J1)arrayList0.get(v4)).a;
            if(v5 < 0) {
                v5 += v1;
            }

            int v6 = Jk.n(v5, v);
            if(v6 < 0) {
                v3 = v4 + 1;
                continue;
            }

            if(v6 > 0) {
                v2 = v4 - 1;
                continue;
            }

            return v4;
        }

        return -(v3 + 1);
    }

    public static Jl L0(Ll ll0) {
        return ll0.B <= 0 ? new Jl(ll0.z, ll0.A, -2) : new Jl(ll0.z, ll0.A, 2);
    }

    public static final int M(int[] arr_v, int v) {
        return Lk.q0(arr_v[v * 5 + 1] >> 28) + arr_v[v * 5 + 4];
    }

    public static final void M0(Object object0) {
        if(object0 instanceof Dz) {
            throw ((Dz)object0).z;
        }
    }

    public static final void N(int[] arr_v, int v, int v1) {
        qJ.k0(v1 >= 0);
        arr_v[v * 5 + 3] = v1;
    }

    public static String N0(int v) {
        if(Lk.t0(v, 1)) {
            return "Text";
        }

        if(Lk.t0(v, 2)) {
            return "Ascii";
        }

        if(Lk.t0(v, 3)) {
            return "Number";
        }

        if(Lk.t0(v, 4)) {
            return "Phone";
        }

        if(Lk.t0(v, 5)) {
            return "Uri";
        }

        if(Lk.t0(v, 6)) {
            return "Email";
        }

        if(Lk.t0(v, 7)) {
            return "Password";
        }

        if(Lk.t0(v, 8)) {
            return "NumberPassword";
        }

        return Lk.t0(v, 9) ? "Decimal" : "Invalid";
    }

    public static final void O(int[] arr_v, int v, int v1) {
        qJ.k0(v1 >= 0 && v1 < 0x3FFFFFF);
        int v2 = v * 5 + 1;
        arr_v[v2] = v1 | arr_v[v2] & 0xFC000000;
    }

    public static Ll O0(int v, int v1) {
        return v1 > 0x80000000 ? new Ll(v, v1 - 1, 1) : Ll.C;  // initializer: LJl;-><init>(III)V
    }

    public static final ZB P(vi vi0, oj oj0, ZB zB0) {
        boolean z = vi0.b;
        int v = oj0.c;
        int v1 = oj0.b;
        int v2 = z ? v1 : v;
        Mn mn0 = Ik.J(new cC(oj0, v2));
        Mn mn1 = Ik.J(new bC(oj0, v2, (z ? v : v1), vi0, mn0));
        if(1L != zB0.c) {
            return (ZB)mn1.getValue();
        }

        int v3 = oj0.d;
        if(v2 != v3) {
            oI oI0 = (oI)oj0.e;
            int v4 = oI0.f(v3);
            if(((Number)mn0.getValue()).intValue() != v4) {
                return (ZB)mn1.getValue();
            }

            boolean z1 = true;
            int v5 = zB0.b;
            long v6 = oI0.n(v5);
            if(v3 != -1) {
                if(v2 == v3) {
                    return oj0.a(v2);
                }

                if(oj0.e() != 1) {
                    z1 = false;
                }

                if((z ^ z1) != 0) {
                    if(v2 >= v3) {
                        return oj0.a(v2);
                    }

                    return v5 == ((int)(v6 >> 0x20)) || v5 == ((int)(0xFFFFFFFFL & v6)) ? ((ZB)mn1.getValue()) : oj0.a(v2);
                }

                if(v2 <= v3) {
                    return oj0.a(v2);
                }
            }

            return v5 == ((int)(v6 >> 0x20)) || v5 == ((int)(0xFFFFFFFFL & v6)) ? ((ZB)mn1.getValue()) : oj0.a(v2);
        }

        return zB0;
    }

    public static final ZB Q(oj oj0, boolean z, boolean z1, K6 k60) {
        long v = k60.e(oj0, (z1 ? oj0.b : oj0.c));
        return (z ^ z1) == 0 ? oj0.a(((int)(0xFFFFFFFFL & v))) : oj0.a(((int)(v >> 0x20)));
    }

    public static final Object R(LB lB0, float f, G4 g40, Qb qb0) {
        qB qB0;
        if(qb0 instanceof qB) {
            qB0 = (qB)qb0;
            int v = qB0.E;
            if((v & 0x80000000) == 0) {
                qB0 = new qB(qb0);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                qB0.E = v ^ 0x80000000;
            }
        }
        else {
            qB0 = new qB(qb0);  // initializer: LQb;-><init>(LPb;)V
        }

        Object object0 = qB0.D;
        Fc fc0 = Fc.z;
        switch(qB0.E) {
            case 0: {
                Lk.M0(object0);
                Xy xy0 = new Xy();  // initializer: Ljava/lang/Object;-><init>()V
                rB rB0 = new rB(f, g40, xy0, null);
                qB0.C = xy0;
                qB0.E = 1;
                return lB0.e(dt.z, rB0, qB0) == fc0 ? fc0 : new Float(xy0.z);
            }
            case 1: {
                Xy xy1 = qB0.C;
                Lk.M0(object0);
                return new Float(xy1.z);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static Object S(LB lB0, float f, XF xF0) {
        return Lk.R(lB0, f, qJ.n0(0.0f, null, 7), xF0);
    }

    public static final void T(aL aL0, UA uA0, fp fp0) {
        Object object0;
        HashMap hashMap0 = aL0.a;
        if(hashMap0 == null) {
            object0 = null;
        }
        else {
            synchronized(hashMap0) {
                object0 = aL0.a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }

        if(((LA)object0) != null && !((LA)object0).B) {
            ((LA)object0).B = true;
            fp0.a(((LA)object0));
            uA0.c(((LA)object0).z, ((LA)object0).A.e);
            if(fp0.c != Yo.A && fp0.c.compareTo(Yo.C) < 0) {
                fp0.a(new Yd(fp0, 1, uA0));
                return;
            }

            uA0.d();
        }
    }

    public static final void U(is is0) {
        if(!is0.L) {
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }

        Lk.V(is0, -1, 1);
    }

    public static final void V(is is0, int v, int v1) {
        if(is0 instanceof ke) {
            Lk.W(is0, ((ke)is0).M & v, v1);
            int v2 = ~((ke)is0).M & v;
            for(is is1 = ((ke)is0).N; is1 != null; is1 = is1.E) {
                Lk.V(is1, v2, v1);
            }

            return;
        }

        Lk.W(is0, v & is0.B, v1);
    }

    public static final void W(is is0, int v, int v1) {
        if(v1 == 0 && !is0.t0()) {
            return;
        }

        if((v & 2) != 0 && is0 instanceof qn) {
            Lk.F0(((qn)is0));
            if(v1 == 2) {
                Jt jt0 = Lm.U(is0, 2);
                jt0.K = true;
                jt0.X.c();
                if(jt0.Z != null) {
                    jt0.Z0(null, false);
                }
            }
        }

        if((v & 0x100) != 0 && is0 instanceof vj) {
            Lm.V(is0).y();
        }

        if((v & 4) != 0 && is0 instanceof Kf) {
            Pr.s(((Kf)is0));
        }

        if((v & 8) != 0 && is0 instanceof vC) {
            Jk.E(((vC)is0));
        }

        if((v & 0x40) != 0 && is0 instanceof Xv) {
            a a0 = Lm.V(((Xv)is0));
            a0.W.o.O = true;
            zn zn0 = a0.W.p;
            if(zn0 != null) {
                zn0.S = true;
            }
        }

        if((v & 0x400) != 0 && is0 instanceof ui) {
            if(v1 == 2) {
                is0.y0();
            }
            else {
                n2 n20 = (n2)Lm.W(is0);
                n20.E.b.f(((LinkedHashSet)n20.E.b.b), ((ui)is0));
            }
        }

        if((v & 0x800) != 0 && is0 instanceof pi) {
            R7.b = null;
            ((pi)is0).m(R7.a);
            if(R7.b != null) {
                if(v1 == 2) {
                    is is1 = ((is)(((pi)is0))).z;
                    if(is1.L) {
                        bt bt0 = new bt(new is[16]);
                        is is2 = is1.E;
                        if(is2 == null) {
                            Lm.i(bt0, is1);
                        }
                        else {
                            bt0.b(is2);
                        }

                        while(true) {
                            if(!bt0.k()) {
                                goto label_81;
                            }

                            is is3 = (is)bt0.m(bt0.B - 1);
                            if((is3.C & 0x400) == 0) {
                                Lm.i(bt0, is3);
                            }
                            else {
                                while(is3 != null) {
                                    if((is3.B & 0x400) != 0) {
                                        bt bt1 = null;
                                        while(is3 != null) {
                                            if(is3 instanceof ui) {
                                                gb gb0 = ((n2)Lm.W(((ui)is3))).E.b;
                                                gb0.f(((LinkedHashSet)gb0.b), ((ui)is3));
                                            }
                                            else if((is3.B & 0x400) != 0 && is3 instanceof ke) {
                                                is is4 = ((ke)is3).N;
                                                int v2 = 0;
                                                while(is4 != null) {
                                                    if((is4.B & 0x400) != 0) {
                                                        ++v2;
                                                        if(v2 == 1) {
                                                            is3 = is4;
                                                        }
                                                        else {
                                                            if(bt1 == null) {
                                                                bt1 = new bt(new is[16]);
                                                            }

                                                            if(is3 != null) {
                                                                bt1.b(is3);
                                                                is3 = null;
                                                            }

                                                            bt1.b(is4);
                                                        }
                                                    }

                                                    is4 = is4.E;
                                                }

                                                if(v2 != 1) {
                                                    goto label_74;
                                                }

                                                continue;
                                            }

                                        label_74:
                                            is3 = Lm.o(bt1);
                                        }

                                        break;
                                    }

                                    is3 = is3.E;
                                }
                            }
                        }
                    }

                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                else {
                    gb gb1 = ((n2)Lm.W(((pi)is0))).E.b;
                    gb1.f(((LinkedHashSet)gb1.d), ((pi)is0));
                }
            }
        }

    label_81:
        if((v & 0x1000) != 0 && is0 instanceof gi) {
            Lm.L(((gi)is0));
        }
    }

    public static final void X(is is0) {
        if(!is0.L) {
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }

        Lk.V(is0, -1, 0);
    }

    // Deobfuscation rating: LOW(25)
    public static final byte[] Y(String s) {
        new String("base64");
        String s1 = Pattern.compile("\\s").matcher(s).replaceAll("");
        new String("decode(...)");
        return Base64.getDecoder().decode(s1);
    }

    public static final int Z(int[] arr_v, int v) {
        int v1 = arr_v.length - 1;
        int v2 = 0;
        while(v2 <= v1) {
            int v3 = v2 + v1 >>> 1;
            int v4 = arr_v[v3];
            if(v > v4) {
                v2 = v3 + 1;
                continue;
            }

            if(v < v4) {
                v1 = v3 - 1;
                continue;
            }

            return v3;
        }

        return -(v2 + 1);
    }

    public static final void a(q6 q60, String s, js js0, o6 o60, h1 h10, float f, r6 r60, cb cb0, int v) {
        cb0.W(0x441D0E20);
        js js1 = gs.a;
        if(s != null) {
            cb0.V(0xA5554DF2);
            boolean z = cb0.f(s);
            P1 p10 = cb0.L();
            if(z || p10 == Xa.a) {
                p10 = new P1(s, 2);
                cb0.h0(p10);
            }

            cb0.r(false);
            js1 = uC.a(js1, false, p10);
        }

        js js2 = androidx.compose.ui.draw.a.d(Wl.s(js0.d(js1)), q60, o60, h10, f, r60, 2);
        c3 c30 = c3.g;
        cb0.V(0x207BAF9A);
        int v1 = cb0.P;
        js js3 = Wl.G(cb0, js2);
        xw xw0 = cb0.n();
        Ta.i.getClass();
        lb lb0 = Sa.b;
        cb0.V(1405779621);
        cb0.Y();
        if(cb0.O) {
            cb0.m(new j6(lb0, 2));
        }
        else {
            cb0.k0();
        }

        pl.L(cb0, Sa.e, c30);
        pl.L(cb0, Sa.d, xw0);
        pl.L(cb0, Sa.c, js3);
        D2 d20 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v1)) {
            C4.q(v1, cb0, v1, d20);
        }

        cb0.r(true);
        cb0.r(false);
        cb0.r(false);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Kk(q60, s, js0, o60, h10, f, r60, v);
        }
    }

    public static final int a0(hs hs0) {
        int v = hs0 instanceof on ? 3 : 1;
        if(hs0 instanceof Jf) {
            v |= 4;
        }

        if(hs0 instanceof AppendedSemanticsElement) {
            v |= 8;
        }

        if(hs0 instanceof xx) {
            v |= 16;
        }

        if(hs0 instanceof Bb || hs0 instanceof Vn) {
            v |= 0x20;
        }

        if(hs0 instanceof H5) {
            v |= 0x100;
        }

        return hs0 instanceof qu ? v | 0x80 : v;
    }

    public static final xC b(a a0, boolean z) {
        is is0 = (is)a0.V.f;
        if((is0.C & 8) != 0) {
            while(is0 != null) {
                if((is0.B & 8) != 0) {
                    is is1 = is0;
                    bt bt0 = null;
                    while(is1 != null) {
                        if(is1 instanceof vC) {
                            return new xC(((is)(((vC)is1))).z, z, a0, a0.n());
                        }

                        if((is1.B & 8) != 0 && is1 instanceof ke) {
                            is is2 = ((ke)is1).N;
                            int v = 0;
                            while(is2 != null) {
                                if((is2.B & 8) != 0) {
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
                                is1 = Lm.o(bt0);
                            }
                        }
                        else {
                            is1 = Lm.o(bt0);
                        }
                    }
                }

                if((is0.C & 8) == 0) {
                    break;
                }

                is0 = is0.E;
            }
        }

        throw new NullPointerException();
    }

    public static final int b0(is is0) {
        int v = is0.B;
        if(v != 0) {
            return v;
        }

        int v1 = is0 instanceof qn ? 3 : 1;
        if(is0 instanceof Kf) {
            v1 |= 4;
        }

        if(is0 instanceof vC) {
            v1 |= 8;
        }

        if(is0 instanceof wx) {
            v1 |= 16;
        }

        if(is0 instanceof ls) {
            v1 |= 0x20;
        }

        if(is0 instanceof Xv) {
            v1 |= 0x40;
        }

        if(is0 instanceof gn) {
            v1 |= 0x80;
        }

        if(is0 instanceof vj) {
            v1 |= 0x100;
        }

        if(is0 instanceof ui) {
            v1 |= 0x400;
        }

        if(is0 instanceof pi) {
            v1 |= 0x800;
        }

        if(is0 instanceof gi) {
            v1 |= 0x1000;
        }

        if(is0 instanceof Nm) {
            v1 |= 0x2000;
        }

        if(is0 instanceof fA) {
            v1 |= 0x4000;
        }

        if(is0 instanceof ib) {
            v1 |= 0x8000;
        }

        return is0 instanceof gJ ? v1 | 0x40000 : v1;
    }

    public static final long c(int v, int v1) {
        if(v < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + v + ", end: " + v1 + ']').toString());
        }

        if(v1 < 0) {
            throw new IllegalArgumentException(("end cannot be negative. [start: " + v + ", end: " + v1 + ']').toString());
        }

        return ((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20;
    }

    public static final int c0(is is0) {
        if(is0 instanceof ke) {
            int v = ((ke)is0).M;
            for(is is1 = ((ke)is0).N; is1 != null; is1 = is1.E) {
                v |= Lk.c0(is1);
            }

            return v;
        }

        return Lk.b0(is0);
    }

    public static final long d(float f, float f1) [...] // Potential decryptor

    public static final ZB d0(ZB zB0, oj oj0, int v) {
        return new ZB(((oI)oj0.e).a(v), v, zB0.c);
    }

    public static final aC e(vi vi0, K6 k60) {
        oj oj0 = (oj)vi0.d;
        return oj0.e() == 1 ? new aC(Lk.Q(oj0, true, true, k60), Lk.Q(oj0, true, false, k60), true) : new aC(Lk.Q(oj0, false, true, k60), Lk.Q(oj0, false, false, k60), false);
    }

    public static final void e0(int v, int v1) {
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public static final boolean f(int[] arr_v, int v) {
        return (arr_v[v * 5 + 1] & 0x4000000) != 0;
    }

    public static final void f0(int v, int v1) {
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
    }

    public static final int g(int[] arr_v, int v) {
        return arr_v[v * 5 + 4];
    }

    public static final void g0(int v, int v1, int v2) {
        if(v < 0 || v1 > v2) {
            throw new IndexOutOfBoundsException("fromIndex: " + v + ", toIndex: " + v1 + ", size: " + v2);
        }

        if(v > v1) {
            throw new IllegalArgumentException("fromIndex: " + v + " > toIndex: " + v1);
        }
    }

    public static final float h(float[] arr_f, int v, float[] arr_f1, int v1) {
        return arr_f[v * 4 + 3] * arr_f1[v1 + 12] + (arr_f[v * 4 + 2] * arr_f1[v1 + 8] + (arr_f[v * 4 + 1] * arr_f1[v1 + 4] + arr_f[v * 4] * arr_f1[v1]));
    }

    public static void h0(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static float i0(float f, float f1) {
        return f < f1 ? f1 : f;
    }

    public static float j0(float f, float f1) [...] // Potential decryptor

    public static double k0(double f, double f1, double f2) {
        if(f1 > f2) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f2 + " is less than minimum " + f1 + '.');
        }

        if(f < f1) {
            return f1;
        }

        return f > f2 ? f2 : f;
    }

    public static float l0(float f, float f1, float f2) {
        if(f1 > f2) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f2 + " is less than minimum " + f1 + '.');
        }

        if(f < f1) {
            return f1;
        }

        return f > f2 ? f2 : f;
    }

    public static int m0(int v, int v1, int v2) {
        if(v1 > v2) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + v2 + " is less than minimum " + v1 + '.');
        }

        if(v < v1) {
            return v1;
        }

        return v <= v2 ? v : v2;
    }

    public static long n0(long v, long v1, long v2) {
        if(v1 > v2) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + v2 + " is less than minimum " + v1 + '.');
        }

        if(v < v1) {
            return v1;
        }

        return v <= v2 ? v : v2;
    }

    public static final int o(int[] arr_v, int v) {
        return arr_v[v * 5 + 3];
    }

    public static Comparable o0(Float float0, y9 y90) {
        if(y90.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + y90 + '.');
        }

        float f = y90.a;
        if(y9.b(float0, f) && !y9.b(f, float0)) {
            return f;
        }

        return !y9.b(y90.b, float0) || y9.b(float0, y90.b) ? float0 : y90.b;
    }

    public static final boolean p(int[] arr_v, int v) {
        return (arr_v[v * 5 + 1] & 0x10000000) != 0;
    }

    public static boolean p0(File file0, InputStream inputStream0) {
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream0 = null;
        try {
            fileOutputStream0 = new FileOutputStream(file0, false);
            byte[] arr_b = new byte[0x400];
            int v1;
            while((v1 = inputStream0.read(arr_b)) != -1) {
                fileOutputStream0.write(arr_b, 0, v1);
            }

            return true;
        }
        catch(IOException iOException0) {
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + iOException0.getMessage());
            return false;
        }
        finally {
            Lk.h0(fileOutputStream0);
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
    }

    public static final boolean q(int[] arr_v, int v) {
        return (arr_v[v * 5 + 1] & 0x20000000) != 0;
    }

    public static final int q0(int v) {
        switch(v) {
            case 0: {
                return 0;
            }
            case 1: 
            case 2: 
            case 4: {
                return 1;
            }
            case 3: 
            case 5: 
            case 6: {
                return 2;
            }
            default: {
                return 3;
            }
        }
    }

    public static final boolean r(int[] arr_v, int v) {
        return (arr_v[v * 5 + 1] & 0x40000000) != 0;
    }

    public static Pb r0(Pb pb0, Pb pb1, dj dj0) {
        if(dj0 instanceof e6) {
            return ((e6)dj0).b(pb1, pb0);
        }

        xc xc0 = pb1.i();
        return xc0 == Hg.z ? new Xl(pb1, pb0, dj0) : new Yl(pb1, xc0, dj0, pb0);
    }

    public static final int s(ArrayList arrayList0, int v, int v1) {
        int v2 = Lk.K0(arrayList0, v, v1);
        return v2 >= 0 ? v2 : -(v2 + 1);
    }

    public static boolean s0(View view0, KeyEvent keyEvent0) {
        if(Build.VERSION.SDK_INT < 28) {
            LK lK0 = (LK)view0.getTag(0x7F070050);  // id:tag_unhandled_key_event_manager
            WeakReference weakReference0 = null;
            if(lK0 == null) {
                lK0 = new LK();  // initializer: Ljava/lang/Object;-><init>()V
                lK0.a = null;
                lK0.b = null;
                lK0.c = null;
                view0.setTag(0x7F070050, lK0);  // id:tag_unhandled_key_event_manager
            }

            if(lK0.c == null || lK0.c.get() != keyEvent0) {
                lK0.c = new WeakReference(keyEvent0);
                if(lK0.b == null) {
                    lK0.b = new SparseArray();
                }

                SparseArray sparseArray0 = lK0.b;
                if(keyEvent0.getAction() == 1) {
                    int v = sparseArray0.indexOfKey(keyEvent0.getKeyCode());
                    if(v >= 0) {
                        weakReference0 = (WeakReference)sparseArray0.valueAt(v);
                        sparseArray0.removeAt(v);
                    }
                }

                if(weakReference0 == null) {
                    weakReference0 = (WeakReference)sparseArray0.get(keyEvent0.getKeyCode());
                }

                if(weakReference0 != null) {
                    View view1 = (View)weakReference0.get();
                    if(view1 != null && CK.b(view1)) {
                        ArrayList arrayList0 = (ArrayList)view1.getTag(0x7F070051);  // id:tag_unhandled_key_listeners
                        if(arrayList0 != null) {
                            int v1 = arrayList0.size();
                            if(v1 - 1 >= 0) {
                                arrayList0.get(v1 - 1).getClass();
                                throw new ClassCastException();
                            }
                        }
                    }

                    return true;
                }
            }
        }

        return false;
    }

    public static final int t(long v) {
        int v1;
        if((0xFFFFFFFFL & v) == 0L) {
            v1 = 0x20;
            v >>= 0x20;
        }
        else {
            v1 = 0;
        }

        if((0xFFFFL & v) == 0L) {
            v1 += 16;
            v >>= 16;
        }

        if((0xFFL & v) == 0L) {
            v1 += 8;
            v >>= 8;
        }

        if((15L & v) == 0L) {
            v1 += 4;
            v >>= 4;
        }

        if((1L & v) == 0L) {
            if((2L & v) != 0L) {
                return v1 + 1;
            }

            if((4L & v) != 0L) {
                return v1 + 2;
            }

            return (v & 8L) == 0L ? -1 : v1 + 3;
        }

        return v1;
    }

    public static final boolean t0(int v, int v1) {
        return v == v1;
    }

    public static final int u(int[] arr_v, int v) {
        return arr_v[v * 5 + 1] & 0x3FFFFFF;
    }

    public static final boolean u0(int v, int v1) {
        return v == v1;
    }

    public static final int v(int[] arr_v, int v) {
        return arr_v[v * 5 + 2];
    }

    public static final boolean v0(int v, int v1) {
        return v == v1;
    }

    public static final boolean w0(int v, int v1) {
        return v == v1;
    }

    public static final byte[] x0(Object object0) {
        if(object0 == null) {
            return null;
        }

        try {
            Field field0 = Lk.s;
            if(field0 == null) {
                new String("keyGenParamsChallengeField");
                field0 = null;
            }

            Object object1 = field0.get(object0);
            if(object1 != null) {
                Method method0 = Lk.m;
                if(method0 == null) {
                    new String("byteStringToBytesMethod");
                    method0 = null;
                }

                new String("null cannot be cast to non-null type kotlin.ByteArray");
                return (byte[])method0.invoke(object1, null);
            }
        }
        catch(Exception exception0) {
            ss ss0 = Lk.c;
            if(ss0 == null) {
                new String("module");
                ss0 = null;
            }

            ss0.a("Failed to extract attestation challenge: " + exception0);
        }

        return null;
    }

    public static final int y0(int v, xo xo0, Object object0) {
        if(object0 == null || xo0.c() == 0 || v < xo0.c() && object0.equals(xo0.d(v))) {
            return v;
        }

        int v1 = xo0.d.b(object0);
        return v1 == -1 ? v : v1;
    }

    public static final eL z0(View view0) {
        Ah ah0 = new Ah(NC.W(NC.V(view0, hK.P), hK.Q));
        return !ah0.hasNext() ? null : ((eL)ah0.next());
    }
}

