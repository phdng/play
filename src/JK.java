import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.security.keystore.KeyGenParameterSpec.Builder;
import android.security.keystore.KeyGenParameterSpec;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.node.a;
import io.github.libxposed.api.XposedInterface.BeforeHookCallback;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.net.URL;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public abstract class Jk {
    public static Ok a;

    public Jk() {
        new ConcurrentHashMap();
    }

    public static final Class A(Am am0) {
        Class class0 = ((k9)am0).a();
        if(!class0.isPrimitive()) {
            return class0;
        }
        switch(class0.getName()) {
            case "boolean": {
                return Boolean.class;
            }
            case "byte": {
                return Byte.class;
            }
            case "char": {
                return Character.class;
            }
            case "double": {
                return Double.class;
            }
            case "float": {
                return Float.class;
            }
            case "int": {
                return Integer.class;
            }
            case "long": {
                return Long.class;
            }
            case "short": {
                return Short.class;
            }
            case "void": {
                return Void.class;
            }
            default: {
                return class0;
            }
        }
    }

    public static final TB B(Object object0) {
        if(object0 == Fd.c) {
            throw new IllegalStateException("Does not contain segment");
        }
        return (TB)object0;
    }

    public static final Ok C() {
        Ok ok0 = Jk.a;
        if(ok0 != null) {
            return ok0;
        }
        Nk nk0 = new Nk("Filled.Storage");
        GE gE0 = new GE(M9.b);
        aw aw0 = new aw(0);
        aw0.g(2.0f, 20.0f);
        aw0.d(20.0f);
        aw0.k(-4.0f);
        aw0.e(2.0f, 16.0f);
        aw0.k(4.0f);
        aw0.a();
        aw0.g(4.0f, 17.0f);
        aw0.d(2.0f);
        aw0.k(2.0f);
        aw0.e(4.0f, 19.0f);
        aw0.k(-2.0f);
        aw0.a();
        aw0.g(2.0f, 4.0f);
        aw0.k(4.0f);
        aw0.d(20.0f);
        aw0.e(22.0f, 4.0f);
        aw0.e(2.0f, 4.0f);
        aw0.a();
        aw0.g(6.0f, 7.0f);
        aw0.e(4.0f, 7.0f);
        aw0.e(4.0f, 5.0f);
        aw0.d(2.0f);
        aw0.k(2.0f);
        aw0.a();
        aw0.g(2.0f, 14.0f);
        aw0.d(20.0f);
        aw0.k(-4.0f);
        aw0.e(2.0f, 10.0f);
        aw0.k(4.0f);
        aw0.a();
        aw0.g(4.0f, 11.0f);
        aw0.d(2.0f);
        aw0.k(2.0f);
        aw0.e(4.0f, 13.0f);
        aw0.k(-2.0f);
        aw0.a();
        Nk.a(nk0, aw0.a, gE0);
        Ok ok1 = nk0.b();
        Jk.a = ok1;
        return ok1;
    }

    public static void D(Activity activity0) {
        if(Build.VERSION.SDK_INT >= 29) {
            vz.Companion.getClass();
            activity0.registerActivityLifecycleCallbacks(new vz());
        }
        FragmentManager fragmentManager0 = activity0.getFragmentManager();
        if(fragmentManager0.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager0.beginTransaction().add(new wz(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();  // initializer: Landroid/app/Fragment;-><init>()V
            fragmentManager0.executePendingTransactions();
        }
    }

    public static final void E(vC vC0) {
        Lm.V(vC0).z();
    }

    public static final boolean F(Object object0) {
        return object0 == Fd.c;
    }

    public static final float G(float f, float f1, float f2) [...] // Inlined contents

    public static final int H(float f, int v, int v1) {
        double f1 = ((double)(v1 - v)) * ((double)f);
        if(Double.isNaN(f1)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if(f1 > 2147483647.0) {
            return v + 0x7FFFFFFF;
        }
        return f1 < -2147483648.0 ? v ^ 0x80000000 : v + ((int)Math.round(f1));
    }

    public static long I(long v) {
        int v1 = (short)(((int)(v & 0xFFFFL)));
        int v2 = (short)(((int)(v >>> 16 & 0xFFFFL)));
        int v3 = (short)(v1 + v2);
        int v4 = (short)(v2 ^ v1);
        return (((long)(((short)(v4 >>> 22 | v4 << 10)))) | ((long)(((short)(((short)(v3 >>> 23 | v3 << 9)) + v1)))) << 16) << 16 | ((long)(((short)(((short)(((short)(v1 << 13 | v1 >>> 19)) ^ v4)) ^ v4 << 5))));
    }

    public static final boolean J(ui ui0, x1 x10) {
        ui[] arr_ui = new ui[16];
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt0 = new bt(new is[16]);
        is is1 = is0.E;
        if(is1 == null) {
            Lm.i(bt0, is0);
        }
        else {
            bt0.b(is1);
        }
        int v = 0;
        while(bt0.k()) {
            is is2 = (is)bt0.m(bt0.B - 1);
            if((is2.C & 0x400) == 0) {
                Lm.i(bt0, is2);
            }
            else {
                while(is2 != null) {
                    if((is2.B & 0x400) != 0) {
                        bt bt1 = null;
                        while(is2 != null) {
                            if(is2 instanceof ui) {
                                if(arr_ui.length < v + 1) {
                                    arr_ui = Arrays.copyOf(arr_ui, Math.max(v + 1, arr_ui.length * 2));
                                }
                                arr_ui[v] = (ui)is2;
                                ++v;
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
                                            if(bt1 == null) {
                                                bt1 = new bt(new is[16]);
                                            }
                                            if(is2 != null) {
                                                bt1.b(is2);
                                                is2 = null;
                                            }
                                            bt1.b(is3);
                                        }
                                    }
                                    is3 = is3.E;
                                }
                                if(v1 != 1) {
                                    goto label_45;
                                }
                                continue;
                            }
                        label_45:
                            is2 = Lm.o(bt1);
                        }
                        break;
                    }
                    is2 = is2.E;
                }
            }
        }
        Arrays.sort(arr_ui, 0, v, v2.e);
        if(v > 0) {
            int v2 = v - 1;
            while(true) {
                ui ui1 = arr_ui[v2];
                if(CM.x(ui1) && Jk.k(ui1, x10)) {
                    return true;
                }
                --v2;
                if(v2 < 0) {
                    break;
                }
            }
        }
        return false;
    }

    public static final boolean K(ui ui0, x1 x10) {
        ui[] arr_ui = new ui[16];
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt0 = new bt(new is[16]);
        is is1 = is0.E;
        if(is1 == null) {
            Lm.i(bt0, is0);
        }
        else {
            bt0.b(is1);
        }
        int v = 0;
        while(bt0.k()) {
            is is2 = (is)bt0.m(bt0.B - 1);
            if((is2.C & 0x400) == 0) {
                Lm.i(bt0, is2);
            }
            else {
                while(is2 != null) {
                    if((is2.B & 0x400) != 0) {
                        bt bt1 = null;
                        while(is2 != null) {
                            if(is2 instanceof ui) {
                                if(arr_ui.length < v + 1) {
                                    arr_ui = Arrays.copyOf(arr_ui, Math.max(v + 1, arr_ui.length * 2));
                                }
                                arr_ui[v] = (ui)is2;
                                ++v;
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
                                            if(bt1 == null) {
                                                bt1 = new bt(new is[16]);
                                            }
                                            if(is2 != null) {
                                                bt1.b(is2);
                                                is2 = null;
                                            }
                                            bt1.b(is3);
                                        }
                                    }
                                    is3 = is3.E;
                                }
                                if(v1 != 1) {
                                    goto label_45;
                                }
                                continue;
                            }
                        label_45:
                            is2 = Lm.o(bt1);
                        }
                        break;
                    }
                    is2 = is2.E;
                }
            }
        }
        Arrays.sort(arr_ui, 0, v, v2.e);
        if(v > 0) {
            int v2 = 0;
            while(true) {
                ui ui1 = arr_ui[v2];
                if(CM.x(ui1) && Jk.x(ui1, x10)) {
                    return true;
                }
                ++v2;
                if(v2 >= v) {
                    break;
                }
            }
        }
        return false;
    }

    public static void L(RuntimeException runtimeException0, String s) {
        StackTraceElement[] arr_stackTraceElement = runtimeException0.getStackTrace();
        int v = -1;
        for(int v1 = 0; v1 < arr_stackTraceElement.length; ++v1) {
            if(s.equals(arr_stackTraceElement[v1].getClassName())) {
                v = v1;
            }
        }
        runtimeException0.setStackTrace(((StackTraceElement[])Arrays.copyOfRange(arr_stackTraceElement, v + 1, arr_stackTraceElement.length)));
    }

    public static final boolean M(ui ui0, ui ui1, int v, x1 x10) {
        if(ui0.E0() != ti.A) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        ui[] arr_ui = new ui[16];
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        bt bt0 = new bt(new is[16]);
        is is1 = is0.E;
        if(is1 == null) {
            Lm.i(bt0, is0);
        }
        else {
            bt0.b(is1);
        }
        int v1 = 0;
        while(bt0.k()) {
            is is2 = (is)bt0.m(bt0.B - 1);
            if((is2.C & 0x400) == 0) {
                Lm.i(bt0, is2);
            }
            else {
                while(is2 != null) {
                    if((is2.B & 0x400) != 0) {
                        bt bt1 = null;
                        while(is2 != null) {
                            if(is2 instanceof ui) {
                                if(arr_ui.length < v1 + 1) {
                                    arr_ui = Arrays.copyOf(arr_ui, Math.max(v1 + 1, arr_ui.length * 2));
                                }
                                arr_ui[v1] = (ui)is2;
                                ++v1;
                            }
                            else if((is2.B & 0x400) != 0 && is2 instanceof ke) {
                                is is3 = ((ke)is2).N;
                                int v2 = 0;
                                while(is3 != null) {
                                    if((is3.B & 0x400) != 0) {
                                        ++v2;
                                        if(v2 == 1) {
                                            is2 = is3;
                                        }
                                        else {
                                            if(bt1 == null) {
                                                bt1 = new bt(new is[16]);
                                            }
                                            if(is2 != null) {
                                                bt1.b(is2);
                                                is2 = null;
                                            }
                                            bt1.b(is3);
                                        }
                                    }
                                    is3 = is3.E;
                                }
                                if(v2 != 1) {
                                    goto label_46;
                                }
                                continue;
                            }
                        label_46:
                            is2 = Lm.o(bt1);
                        }
                        break;
                    }
                    is2 = is2.E;
                }
            }
        }
        Arrays.sort(arr_ui, 0, v1, v2.e);
        if(fi.a(v, 1)) {
            int v3 = new Ll(0, v1 - 1, 1).A;  // initializer: LJl;-><init>(III)V
            if(v3 < 0) {
                goto label_78;
            }
            int v4 = 0;
            boolean z = false;
            while(true) {
                if(z) {
                    ui ui2 = arr_ui[v4];
                    if(CM.x(ui2) && Jk.x(ui2, x10)) {
                        return true;
                    }
                }
                if(Jk.j(arr_ui[v4], ui1)) {
                    z = true;
                }
                if(v4 == v3) {
                    goto label_78;
                }
                ++v4;
            }
        }
        if(!fi.a(v, 2)) {
            throw new IllegalStateException("This function should only be used for 1-D focus search");
        }
        int v5 = new Ll(0, v1 - 1, 1).A;  // initializer: LJl;-><init>(III)V
        if(v5 >= 0) {
            boolean z1 = false;
            while(true) {
                if(z1) {
                    ui ui3 = arr_ui[v5];
                    if(CM.x(ui3) && Jk.k(ui3, x10)) {
                        return true;
                    }
                }
                if(Jk.j(arr_ui[v5], ui1)) {
                    z1 = true;
                }
                if(v5 == 0) {
                    break;
                }
                --v5;
            }
        }
    label_78:
        if(!fi.a(v, 1) && ui0.D0().a) {
            is is4 = ui0.z;
            if(!is4.L) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            is is5 = is4.D;
            a a0 = Lm.V(ui0);
            while(a0 != null) {
                if((((is)a0.V.f).C & 0x400) != 0) {
                    while(is5 != null) {
                        if((is5.B & 0x400) != 0) {
                            is is6 = is5;
                            bt bt2 = null;
                            while(is6 != null) {
                                if(is6 instanceof ui) {
                                    return is6 == null ? false : ((Boolean)x10.n(ui0)).booleanValue();
                                }
                                if((is6.B & 0x400) != 0 && is6 instanceof ke) {
                                    is is7 = ((ke)is6).N;
                                    int v6 = 0;
                                    while(is7 != null) {
                                        if((is7.B & 0x400) != 0) {
                                            ++v6;
                                            if(v6 == 1) {
                                                is6 = is7;
                                            }
                                            else {
                                                if(bt2 == null) {
                                                    bt2 = new bt(new is[16]);
                                                }
                                                if(is6 != null) {
                                                    bt2.b(is6);
                                                    is6 = null;
                                                }
                                                bt2.b(is7);
                                            }
                                        }
                                        is7 = is7.E;
                                    }
                                    if(v6 != 1) {
                                        is6 = Lm.o(bt2);
                                    }
                                }
                                else {
                                    is6 = Lm.o(bt2);
                                }
                            }
                        }
                        is5 = is5.D;
                    }
                }
                a0 = a0.q();
                if(a0 != null) {
                    Ft ft0 = a0.V;
                    if(ft0 != null) {
                        is5 = (uG)ft0.e;
                        continue;
                    }
                }
                is5 = null;
            }
            return false;
        }
        return false;
    }

    public static final void N(View view0, VA vA0) {
        view0.setTag(0x7F070059, vA0);  // id:view_tree_saved_state_registry_owner
    }

    public static final long O(long v, long v1) {
        float f = xD.d(v);
        long v2 = iB.a;
        if(Long.compare(v1, v2) == 0) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        float f1 = Float.intBitsToFloat(((int)(v1 >> 0x20)));
        float f2 = xD.b(v);
        if(v1 == v2) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        return Jk.d(f1 * f, Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL))) * f2);
    }

    public static final ExtractedText P(ZH zH0) {
        ExtractedText extractedText0 = new ExtractedText();
        extractedText0.text = zH0.a.a;
        int v = 0;
        extractedText0.startOffset = 0;
        extractedText0.partialEndOffset = zH0.a.a.length();
        extractedText0.partialStartOffset = -1;
        extractedText0.selectionStart = sI.e(zH0.b);
        extractedText0.selectionEnd = sI.d(zH0.b);
        if(uF.c0(zH0.a.a, '\n', 0, false, 2) >= 0) {
            v = 1;
        }
        extractedText0.flags = v ^ 1;
        return extractedText0;
    }

    public static String Q(int v) {
        if(Jk.s(v, 0)) {
            return "None";
        }
        if(Jk.s(v, 1)) {
            return "Characters";
        }
        if(Jk.s(v, 2)) {
            return "Words";
        }
        return Jk.s(v, 3) ? "Sentences" : "Invalid";
    }

    public static final js R(OI oI0, Ns ns0, ix ix0, boolean z, cA cA0, Zi zi0) {
        js js0 = uC.a(androidx.compose.foundation.a.d(gs.a, ns0, ix0, z, cA0, zi0, 8), false, new uE(6, oI0));
        return Lk.D0(gs.a, js0);
    }

    public static n3 a(int v, int v1, int v2) {
        Lz lz0 = Z9.c;
        Bitmap.Config bitmap$Config0 = Pr.E(v2);
        if(Build.VERSION.SDK_INT >= 26) {
            return new n3(T4.b(v, v1, v2, true, lz0));
        }
        Bitmap bitmap0 = Bitmap.createBitmap(null, v, v1, bitmap$Config0);
        bitmap0.setHasAlpha(true);
        return new n3(bitmap0);
    }

    public static final void b(Ca ca0, cb cb0, int v) {
        cb0.W(0x282F3FA8);
        if((((v & 14) == 0 ? (cb0.h(ca0) ? 4 : 2) | v : v) & 11) != 2 || !cb0.D()) {
            HA hA0 = (HA)cb0.k(JA.a);
            Oo oo0 = new Oo(hA0, 1);
            G7 g70 = new G7(Ul.R, 21, oo0);
            K k0 = new K(19, hA0);
            Po po0 = (Po)Ik.O(new Object[]{hA0}, g70, k0, cb0, 4);
            qJ.c(JA.a.a(po0), CM.j(cb0, 0x6F1942E8, new u1(po0, 8, ca0)), cb0, 56);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new y1(ca0, v, 1);
        }
    }

    public static final long c(float f, float f1) [...] // Potential decryptor

    public static final long d(float f, float f1) [...] // Potential decryptor

    public static final void e(xo xo0, Object object0, int v, Object object1, cb cb0, int v1) {
        cb0.W(0x55D242FD);
        int v2 = (v1 & 14) == 0 ? (cb0.f(xo0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (cb0.f(object0) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (cb0.d(v) ? 0x100 : 0x80);
        }
        if((v1 & 0x1C00) == 0) {
            v2 |= (cb0.f(object1) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !cb0.D()) {
            ((DA)object0).b(object1, CM.j(cb0, 980966366, new L2(v, xo0, object1)), cb0, 568);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Yn(xo0, object0, v, object1, v1);
        }
    }

    public static final int f(Yp yp0, ek ek0) {
        Yp yp1 = yp0.i0();
        if(yp1 == null) {
            throw new IllegalStateException(("Child of " + yp0 + " cannot be null when calculating alignment line").toString());
        }
        if(yp0.q0().c().containsKey(ek0)) {
            Integer integer0 = (Integer)yp0.q0().c().get(ek0);
            return integer0 == null ? 0x80000000 : ((int)integer0);
        }
        int v = yp1.V(ek0);
        if(v != 0x80000000) {
            yp1.E = true;
            yp0.F = true;
            yp0.u0();
            yp1.E = false;
            yp0.F = false;
            return ek0 instanceof ek ? v + ((int)(yp1.s0() & 0xFFFFFFFFL)) : v + ((int)(yp1.s0() >> 0x20));
        }
        return 0x80000000;
    }

    public static final is g(je je0, int v) {
        is is0 = ((is)je0).z.E;
        if(is0 != null && (is0.C & v) != 0) {
            while(is0 != null) {
                int v1 = is0.B;
                if((v1 & 2) != 0) {
                    break;
                }
                if((v1 & v) != 0) {
                    return is0;
                }
                is0 = is0.E;
            }
        }
        return null;
    }

    public static final boolean h(Object[] arr_object, int v, int v1, List list0) {
        if(v1 == list0.size()) {
            for(int v2 = 0; v2 < v1; ++v2) {
                if(!Jk.j(arr_object[v + v2], list0.get(v2))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final String i(Object[] arr_object, int v, int v1, k0 k00) {
        StringBuilder stringBuilder0 = new StringBuilder(v1 * 3 + 2);
        stringBuilder0.append("[");
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = arr_object[v + v2];
            if(object0 == k00) {
                stringBuilder0.append("(this Collection)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }

    public static boolean j(Object object0, Object object1) {
        return object0 == null ? object1 == null : object0.equals(object1);
    }

    public static final boolean k(ui ui0, x1 x10) {
        int v = ui0.E0().ordinal();
        if(v != 0) {
            switch(v) {
                case 1: {
                    ui ui1 = CM.t(ui0);
                    if(ui1 != null) {
                        switch(ui1.E0().ordinal()) {
                            case 1: {
                                return Jk.k(ui1, x10) || Jk.y(ui0, ui1, 2, x10) || ui1.D0().a && ((Boolean)x10.n(ui1)).booleanValue();
                            }
                            case 0: 
                            case 2: {
                                return Jk.y(ui0, ui1, 2, x10);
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
                    if(!Jk.J(ui0, x10)) {
                        return ui0.D0().a ? ((Boolean)x10.n(ui0)).booleanValue() : false;
                    }
                    return true;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        return Jk.J(ui0, x10);
    }

    public static os l(XposedInterface.BeforeHookCallback xposedInterface$BeforeHookCallback0) {
        String s20;
        BufferedReader bufferedReader1;
        ParcelFileDescriptor parcelFileDescriptor1;
        String s19;
        Exception exception9;
        Method method4;
        Field field2;
        String s18;
        FileOutputStream fileOutputStream0;
        File file1;
        Object object9;
        byte[] arr_b2;
        Iterator iterator4;
        int v14;
        ArrayList arrayList0;
        CertificateFactory certificateFactory0;
        ss ss32;
        ss ss31;
        Field field1;
        Iterator iterator3;
        int v13;
        Method method3;
        Method method2;
        Object object7;
        Class class4;
        byte[] arr_b1;
        ss ss30;
        v5 v50;
        int v8;
        int v7;
        String s5;
        int v6;
        int v5;
        String s3;
        SharedPreferences sharedPreferences0;
        String s2;
        BufferedReader bufferedReader0;
        ParcelFileDescriptor parcelFileDescriptor0;
        Iterator iterator2;
        List list1;
        Object object4;
        Signature[] arr_signature;
        Context context0;
        new String("callback");
        ss ss0 = Lk.c;
        ss ss1 = null;
        if(ss0 == null) {
            new String("module");
            ss0 = null;
        }
        ss0.a("AttestationGenerator hook called");
        try {
            JSONObject jSONObject0 = new JSONObject(new String(cl.M(new URL("https://mhmrdd.github.io/01000004/ps/ps2.json")), Q8.a));
            if(!jSONObject0.has("371")) {
                return new os();
            }
            JSONObject jSONObject1 = jSONObject0.getJSONObject("371");
            if(!jSONObject1.optBoolean("valid", false)) {
                return new os();
            }
            JSONObject jSONObject2 = jSONObject1.getJSONObject("certificate");
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            Iterator iterator0 = jSONObject2.keys();
            new String("keys(...)");
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                String s = (String)object0;
                Integer integer0 = BF.X(s);
                if(integer0 != null) {
                    linkedHashMap0.put(integer0, jSONObject2.getJSONObject(s).getString("sha256"));
                }
            }
            Member member0 = xposedInterface$BeforeHookCallback0.getMember();
            if(member0 == null) {
                context0 = null;
            }
            else {
                Class class0 = member0.getDeclaringClass();
                if(class0 == null) {
                    context0 = null;
                }
                else {
                    ClassLoader classLoader0 = class0.getClassLoader();
                    if(classLoader0 == null) {
                        context0 = null;
                    }
                    else {
                        Class class1 = classLoader0.loadClass("android.app.ActivityThread");
                        new String("null cannot be cast to non-null type android.content.Context");
                        context0 = (Context)class1.getDeclaredMethod("getApplication", null).invoke(class1.getDeclaredMethod("currentActivityThread", null).invoke(null, null), null);
                    }
                }
            }
            if(context0 == null) {
                return new os();
            }
            int v = Build.VERSION.SDK_INT;
            PackageInfo packageInfo0 = v < 28 ? context0.getPackageManager().getPackageInfo("io.github.mhmrdd.libxposed.ps.passit", 0x40) : context0.getPackageManager().getPackageInfo("io.github.mhmrdd.libxposed.ps.passit", 0x8000000);
            if(v >= 28) {
                SigningInfo signingInfo0 = packageInfo0.signingInfo;
                if(signingInfo0 == null) {
                    arr_signature = new Signature[0];
                }
                else {
                    arr_signature = signingInfo0.hasMultipleSigners() ? signingInfo0.getApkContentsSigners() : signingInfo0.getSigningCertificateHistory();
                    if(arr_signature == null) {
                        arr_signature = new Signature[0];
                    }
                }
            }
            else {
                arr_signature = packageInfo0.signatures;
                if(arr_signature == null) {
                    arr_signature = new Signature[0];
                }
            }
            for(Object object1: linkedHashMap0.entrySet()) {
                int v1 = ((Number)((Map.Entry)object1).getKey()).intValue();
                String s1 = (String)((Map.Entry)object1).getValue();
                if(v1 >= arr_signature.length) {
                    return new os();
                }
                Signature signature0 = arr_signature[v1];
                Certificate certificate0 = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signature0.toByteArray()));
                new String("digest(...)");
                new String("toUpperCase(...)");
                new String("toUpperCase(...)");
                if(!Jk.j(p5.h0(MessageDigest.getInstance("SHA-256").digest(certificate0.getEncoded()), "", new n8(5)).toUpperCase(Locale.ROOT), s1.toUpperCase(Locale.ROOT))) {
                    return new os();
                }
                if(false) {
                    break;
                }
            }
            JSONObject jSONObject3 = jSONObject1.getJSONObject("validity");
            Instant instant0 = Instant.parse(jSONObject3.getString("notBefore"));
            Instant instant1 = Instant.parse(jSONObject3.getString("notAfter"));
            Instant instant2 = Instant.now();
            if(instant2.isBefore(instant0) || instant2.isAfter(instant1)) {
                return new os();
            }
        }
        catch(Exception unused_ex) {
            return new os();
        }
        ss ss2 = Lk.c;
        if(ss2 == null) {
            new String("module");
            ss2 = null;
        }
        if(ss2.a) {
            ss ss3 = Lk.c;
            if(ss3 == null) {
                new String("module");
                ss3 = null;
            }
            ss3.a("Full stack trace:");
            StackTraceElement[] arr_stackTraceElement = new Throwable().getStackTrace();
            new String("getStackTrace(...)");
            for(int v2 = 0; v2 < arr_stackTraceElement.length; ++v2) {
                StackTraceElement stackTraceElement0 = arr_stackTraceElement[v2];
                ss ss4 = Lk.c;
                if(ss4 == null) {
                    new String("module");
                    ss4 = null;
                }
                ss4.a("  at " + stackTraceElement0);
            }
        }
        Object object2 = xposedInterface$BeforeHookCallback0.getArgs()[0];
        new String("null cannot be cast to non-null type kotlin.Boolean");
        boolean z = ((Boolean)xposedInterface$BeforeHookCallback0.getArgs()[1]).booleanValue();
        Object object3 = xposedInterface$BeforeHookCallback0.getArgs()[2];
        new String("null cannot be cast to non-null type kotlin.String");
        new String("null cannot be cast to non-null type kotlin.Long");
        long v3 = (long)(((Long)xposedInterface$BeforeHookCallback0.getArgs()[3]));
        new String("null cannot be cast to non-null type kotlin.Boolean");
        boolean z1 = ((Boolean)xposedInterface$BeforeHookCallback0.getArgs()[4]).booleanValue();
        ss ss5 = Lk.c;
        if(ss5 == null) {
            new String("module");
            ss5 = null;
        }
        if(!ss5.getRemotePreferences("attPkg").getBoolean(((String)object3), false)) {
            ss ss6 = Lk.c;
            if(ss6 == null) {
                new String("module");
            }
            else {
                ss1 = ss6;
            }
            ss1.a("Attestation denied for package: " + ((String)object3));
            xposedInterface$BeforeHookCallback0.throwAndSkip(new KeyStoreException("Failed to load AndroidKeyStore on device."));
            return new os();
        }
        ss ss7 = Lk.c;
        if(ss7 == null) {
            new String("module");
            ss7 = null;
        }
        ss7.a("Package: " + ((String)object3));
        ss ss8 = Lk.c;
        if(ss8 == null) {
            new String("module");
            ss8 = null;
        }
        ss8.a("Device properties included: " + z);
        ss ss9 = Lk.c;
        if(ss9 == null) {
            new String("module");
            ss9 = null;
        }
        ss9.a("Timestamp: " + v3);
        ss ss10 = Lk.c;
        if(ss10 == null) {
            new String("module");
            ss10 = null;
        }
        ss10.a("Additional flag: " + z1);
        byte[] arr_b = Lk.x0(object2);
        ss ss11 = Lk.c;
        if(ss11 == null) {
            new String("module");
            ss11 = null;
        }
        if(ss11.a) {
            if(arr_b == null) {
                ss ss14 = Lk.c;
                if(ss14 == null) {
                    new String("module");
                    ss14 = null;
                }
                ss14.a("No attestation challenge found");
            }
            else {
                ss ss12 = Lk.c;
                if(ss12 == null) {
                    new String("module");
                    ss12 = null;
                }
                ss12.a("Attestation challenge extracted: " + arr_b.length + " bytes");
                ss ss13 = Lk.c;
                if(ss13 == null) {
                    new String("module");
                    ss13 = null;
                }
                ss13.a("Challenge hex: " + p5.h0(arr_b, "", new n8(4)));
            }
        }
        try {
            Class class2 = Lk.g;
            if(class2 == null) {
                new String("AttestationResultClass");
                class2 = null;
            }
            object4 = class2.getDeclaredConstructor(null).newInstance(null);
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
            ss ss15 = Lk.c;
            if(ss15 == null) {
                new String("module");
                ss15 = null;
            }
            if(ss15.getRemotePreferences("settings").getInt("genAKK", 1) != 1) {
                goto label_180;
            }
            goto label_239;
        }
        catch(Exception exception1) {
            try {
                ss ss16 = Lk.c;
                if(ss16 == null) {
                    new String("module");
                    ss16 = null;
                }
                ss16.a("Failed to read genAKK preference: " + exception1.getMessage());
                goto label_239;
            label_180:
                ss ss17 = Lk.c;
                if(ss17 == null) {
                    new String("module");
                    ss17 = null;
                }
                ss17.a("Attempting real Android KeyStore generation");
            }
            catch(Exception exception0) {
                goto label_616;
            }
        }
        try {
            KeyGenParameterSpec keyGenParameterSpec0 = new KeyGenParameterSpec.Builder("integrity.api.key.alias", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests(new String[]{"SHA-512"}).setAttestationChallenge(arr_b).setDevicePropertiesAttestationIncluded(z).build();
            new String("build(...)");
            KeyPairGenerator keyPairGenerator0 = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            keyPairGenerator0.initialize(keyGenParameterSpec0);
            keyPairGenerator0.generateKeyPair();
            KeyStore keyStore0 = KeyStore.getInstance("AndroidKeyStore");
            keyStore0.load(null);
            Certificate[] arr_certificate = keyStore0.getCertificateChain(keyGenParameterSpec0.getKeystoreAlias());
            if(arr_certificate == null || arr_certificate.length == 0) {
                ss ss18 = Lk.c;
                if(ss18 == null) {
                    new String("module");
                    ss18 = null;
                }
                ss18.a("Failed to get the certificate chain");
                xposedInterface$BeforeHookCallback0.throwAndSkip(new IllegalStateException("Failed to get the certificate chain."));
                return new os();
            }
            Class class3 = Lk.f;
            if(class3 == null) {
                new String("CertificateListClass");
                class3 = null;
            }
            Object object5 = class3.getDeclaredConstructor(null).newInstance(null);
            for(int v4 = 0; v4 < arr_certificate.length; ++v4) {
                Certificate certificate1 = arr_certificate[v4];
                Method method0 = Lk.n;
                if(method0 == null) {
                    new String("certificateListAddMethod");
                    method0 = null;
                }
                Method method1 = Lk.l;
                if(method1 == null) {
                    new String("byteStringFromBytesMethod");
                    method1 = null;
                }
                method0.invoke(object5, method1.invoke(null, certificate1.getEncoded()));
            }
            Field field0 = Lk.r;
            if(field0 == null) {
                new String("attestationResultCertChainField");
                field0 = null;
            }
            field0.set(object4, object5);
            ss ss19 = Lk.c;
            if(ss19 == null) {
                new String("module");
                ss19 = null;
            }
            ss19.a("Successfully generated attestation using real KeyStore with " + arr_certificate.length + " certificates");
            goto label_552;
        }
        catch(Exception exception2) {
            try {
                ss ss20 = Lk.c;
                if(ss20 == null) {
                    new String("module");
                    ss20 = null;
                }
                ss20.a("Failed to generate attestation using real KeyStore: " + exception2.getMessage());
                xposedInterface$BeforeHookCallback0.throwAndSkip(new IllegalStateException("Failed to create the key pair."));
                return new os();
            label_239:
                ss ss21 = Lk.c;
                if(ss21 == null) {
                    new String("module");
                    ss21 = null;
                }
                ss21.a("Using manual certificate generation (genAKK enabled)");
                ss ss22 = Lk.c;
                if(ss22 == null) {
                    new String("module");
                    ss22 = null;
                }
                if(ss22.getRemotePreferences("attConf").getBoolean("forceDisDevAtt", true)) {
                    ss ss23 = Lk.c;
                    if(ss23 == null) {
                        new String("module");
                        ss23 = null;
                    }
                    ss23.a("Device attestation disabled");
                    z = false;
                }
                List list0 = G9.G(new String[]{"leaf.pem", "inter.pem", "root.pem"});
                list1 = new ArrayList();
                iterator2 = list0.iterator();
                while(true) {
                label_258:
                    if(!iterator2.hasNext()) {
                        if(((ArrayList)list1).size() == 3) {
                            ss ss24 = Lk.c;
                            if(ss24 == null) {
                                new String("module");
                                ss24 = null;
                            }
                            ss24.a("Using custom certificate chain from PEM files");
                        }
                        else {
                            ss ss25 = Lk.c;
                            if(ss25 == null) {
                                new String("module");
                                ss25 = null;
                            }
                            ss25.a("Using default certificate chain (loaded " + ((ArrayList)list1).size() + "/3 files)");
                            list1 = k8.a();
                        }
                        break;
                    }
                    goto label_582;
                }
            }
            catch(Exception exception0) {
                goto label_616;
            }
        }
        try {
            ss ss26 = Lk.c;
            if(ss26 == null) {
                new String("module");
                ss26 = null;
            }
            parcelFileDescriptor0 = ss26.openRemoteFile("key.pem");
        }
        catch(Exception exception3) {
            goto label_296;
        }
        try {
            bufferedReader0 = new BufferedReader(new InputStreamReader(new FileInputStream(parcelFileDescriptor0.getFileDescriptor()), Q8.a), 0x2000);
        }
        catch(Throwable throwable0) {
            goto label_291;
        }
        try {
            s2 = cl.N(bufferedReader0);
            goto label_283;
        }
        catch(Throwable throwable1) {
            try {
                Pr.l(bufferedReader0, throwable1);
                throw throwable1;
            label_283:
                Pr.l(bufferedReader0, null);
                ss ss27 = Lk.c;
                if(ss27 == null) {
                    new String("module");
                    ss27 = null;
                }
                ss27.a("Loaded private key from key.pem");
                goto label_293;
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_291:
            Pr.l(parcelFileDescriptor0, throwable0);
            throw throwable0;
        label_293:
            Pr.l(parcelFileDescriptor0, null);
        }
        catch(Exception exception3) {
            try {
            label_296:
                ss ss28 = Lk.c;
                if(ss28 == null) {
                    new String("module");
                    ss28 = null;
                }
                ss28.a("Failed to load key.pem: " + exception3.getMessage());
                s2 = null;
            }
            catch(Exception exception0) {
                goto label_616;
            }
        }
        try {
            ss ss29 = Lk.c;
            if(ss29 == null) {
                new String("module");
                ss29 = null;
            }
            sharedPreferences0 = ss29.getRemotePreferences("attConf");
            new String("getRemotePreferences(...)");
        }
        catch(Exception exception4) {
            goto label_381;
        }
        try {
            new String("getInputStream(...)");
            s3 = "079f7365cdfad604ce51f903a8a15f778e5fff97d1a3cec00dd913cbd31a3071";
            Pr.l(new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.boot.vbmeta.digest").getInputStream(), Q8.a), 0x2000), null);
        }
        catch(Exception unused_ex) {
            s3 = null;
        }
        try {
            String s4 = Build.VERSION.SECURITY_PATCH;
            new String("SECURITY_PATCH");
            Integer integer1 = BF.X(uF.g0(BF.W(s4, "-", ""), 6));
            v5 = integer1 == null ? 202410 : ((int)integer1);
            new String("SECURITY_PATCH");
            Integer integer2 = BF.X(uF.g0((BF.W(s4, "-", "") + "01"), 8));
            v6 = integer2 == null ? 20241001 : ((int)integer2);
        }
        catch(Exception exception4) {
            goto label_381;
        }
        try {
            Object object6 = Build.VERSION.class.getField("VENDOR_PATCH_LEVEL").get(null);
            s5 = null;
            if(object6 instanceof String) {
                s5 = (String)object6;
            }
        }
        catch(Exception unused_ex) {
        }
        try {
            if(s5 == null) {
                v7 = v6;
            }
            else {
                Integer integer3 = BF.X(BF.W(s5, "-", ""));
                v7 = integer3 == null ? v6 : ((int)integer3);
            }
            switch(Build.VERSION.SDK_INT) {
                case 24: {
                    v8 = 70000;
                    break;
                }
                case 25: {
                    v8 = 71000;
                    break;
                }
                case 26: {
                    v8 = 80000;
                    break;
                }
                case 27: {
                    v8 = 81000;
                    break;
                }
                case 28: {
                    v8 = 90000;
                    break;
                }
                case 29: {
                    v8 = 100000;
                    break;
                }
                case 30: {
                    v8 = 110000;
                    break;
                }
                case 0x1F: {
                    v8 = 120000;
                    break;
                }
                case 0x20: {
                    v8 = 120100;
                    break;
                }
                case 33: {
                    v8 = 130000;
                    break;
                }
                case 34: {
                    v8 = 140000;
                    break;
                }
                case 35: {
                    v8 = 150000;
                    break;
                }
                case 36: {
                    v8 = 160000;
                    break;
                }
                default: {
                    v8 = 0;
                }
            }
            int v9 = sharedPreferences0.getInt("osVersion", v8);
            int v10 = sharedPreferences0.getInt("osPatchLevel", v5);
            int v11 = sharedPreferences0.getInt("vendorPatchLevel", v7);
            int v12 = sharedPreferences0.getInt("bootPatchLevel", v6);
            String s6 = Build.BRAND;
            String s7 = sharedPreferences0.getString("deviceBrand", s6);
            String s8 = Build.DEVICE;
            String s9 = sharedPreferences0.getString("deviceName", s8);
            String s10 = Build.PRODUCT;
            String s11 = sharedPreferences0.getString("deviceProduct", s10);
            String s12 = Build.MANUFACTURER;
            String s13 = sharedPreferences0.getString("deviceManufacturer", s12);
            String s14 = Build.MODEL;
            String s15 = sharedPreferences0.getString("deviceModel", s14);
            String s16 = sharedPreferences0.getString("bootKeyHex", "0000000000000000000000000000000000000000000000000000000000000000");
            if(s3 == null) {
                s3 = "0000000000000000000000000000000000000000000000000000000000000000";
            }
            String s17 = sharedPreferences0.getString("bootHashHex", s3);
            v50 = new v5(v9, v10, v11, v12, (s7 == null ? s6 : s7), (s9 == null ? s8 : s9), (s11 == null ? s10 : s11), (s13 == null ? s12 : s13), (s15 == null ? s14 : s15), (s16 == null ? "0000000000000000000000000000000000000000000000000000000000000000" : s16), (s17 == null ? "0000000000000000000000000000000000000000000000000000000000000000" : s17), 0x3800);
            goto label_387;
        }
        catch(Exception exception4) {
            try {
            label_381:
                ss30 = Lk.c;
                if(ss30 == null) {
                    goto label_383;
                }
                goto label_385;
            }
            catch(Exception exception0) {
                goto label_616;
            }
            try {
            label_383:
                new String("module");
                ss30 = null;
            }
            catch(Exception exception5) {
                exception9 = exception5;
                goto label_617;
            }
            try {
            label_385:
                ss30.a("Failed to load attConf preferences, using default ANDROID_15: " + exception4.getMessage());
                v50 = w5.a;
            label_387:
                arr_b1 = Fd.F(("-----BEGIN CERTIFICATE-----\n" + ((String)F9.O(list1)) + "\n-----END CERTIFICATE-----"), s2, v50, z, arr_b);
                class4 = Lk.f;
                if(class4 == null) {
                    goto label_390;
                }
                goto label_392;
            }
            catch(Exception exception0) {
                goto label_616;
            }
        }
        try {
        label_390:
            new String("CertificateListClass");
            class4 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_392:
            object7 = class4.getDeclaredConstructor(null).newInstance(null);
            method2 = Lk.n;
            if(method2 == null) {
                goto label_395;
            }
            goto label_397;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_395:
            new String("certificateListAddMethod");
            method2 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_397:
            method3 = Lk.l;
            if(method3 == null) {
                goto label_399;
            }
            goto label_401;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_399:
            new String("byteStringFromBytesMethod");
            method3 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_401:
            method2.invoke(object7, method3.invoke(null, arr_b1));
            v13 = 0;
            iterator3 = list1.iterator();
            while(true) {
            label_404:
                if(!iterator3.hasNext()) {
                    field1 = Lk.r;
                    if(field1 == null) {
                        break;
                    }
                    goto label_409;
                }
                goto label_563;
            }
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
            new String("attestationResultCertChainField");
            field1 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_409:
            field1.set(object4, object7);
            ss31 = Lk.c;
            if(ss31 == null) {
                goto label_412;
            }
            goto label_414;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_412:
            new String("module");
            ss31 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_414:
            ss31.a("Successfully created manual attestation with " + (list1.size() + 1) + " certificates");
            ss32 = Lk.c;
            if(ss32 == null) {
                goto label_417;
            }
            goto label_419;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_417:
            new String("module");
            ss32 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
    label_419:
        if(ss32.a) {
            try {
                certificateFactory0 = CertificateFactory.getInstance("X.509");
                arrayList0 = new ArrayList();
                ss ss33 = Lk.c;
                if(ss33 == null) {
                    new String("module");
                    ss33 = null;
                }
                ss33.a("Adding attestation cert to P7B");
            }
            catch(Exception exception6) {
                goto label_546;
            }
            try {
                Certificate certificate2 = certificateFactory0.generateCertificate(new ByteArrayInputStream(arr_b1));
                arrayList0.add(certificate2);
                ss ss34 = Lk.c;
                if(ss34 == null) {
                    new String("module");
                    ss34 = null;
                }
                ss34.a("Added attestation cert to P7B:");
                ss ss35 = Lk.c;
                if(ss35 == null) {
                    new String("module");
                    ss35 = null;
                }
                ss35.a("  Subject: " + ((X509Certificate)certificate2).getSubjectDN());
                ss ss36 = Lk.c;
                if(ss36 == null) {
                    new String("module");
                    ss36 = null;
                }
                ss36.a("  Issuer: " + ((X509Certificate)certificate2).getIssuerDN());
                ss ss37 = Lk.c;
                if(ss37 == null) {
                    new String("module");
                    ss37 = null;
                }
                ss37.a("  Serial: " + ((X509Certificate)certificate2).getSerialNumber());
                goto label_456;
            }
            catch(Exception exception7) {
                try {
                    ss ss38 = Lk.c;
                    if(ss38 == null) {
                        new String("module");
                        ss38 = null;
                    }
                    ss38.a("Failed to parse attestation certificate: " + exception7.getClass().getSimpleName() + ": " + exception7.getMessage());
                label_456:
                    ss ss39 = Lk.c;
                    if(ss39 == null) {
                        new String("module");
                        ss39 = null;
                    }
                    ss39.a("Adding chain certificates to P7B");
                    v14 = 0;
                    iterator4 = list1.iterator();
                    while(true) {
                    label_463:
                        if(!iterator4.hasNext()) {
                            if(!arrayList0.isEmpty()) {
                                jm jm0 = new jm(arrayList0);
                                I7 i70 = new I7();
                                i70.a(jm0);
                                arr_b2 = i70.b(new G7(new byte[0])).a();
                                Member member1 = xposedInterface$BeforeHookCallback0.getMember();
                                if(member1 == null) {
                                    object9 = null;
                                }
                                else {
                                    Class class5 = member1.getDeclaringClass();
                                    if(class5 == null) {
                                        object9 = null;
                                    }
                                    else {
                                        ClassLoader classLoader1 = class5.getClassLoader();
                                        if(classLoader1 == null) {
                                            object9 = null;
                                        }
                                        else {
                                            Class class6 = classLoader1.loadClass("android.app.ActivityThread");
                                            Object object8 = class6.getDeclaredMethod("getApplication", null).invoke(class6.getDeclaredMethod("currentActivityThread", null).invoke(null, null), null);
                                            object9 = object8.getClass().getMethod("getApplicationInfo", null).invoke(object8, null);
                                        }
                                    }
                                }
                                if(object9 != null) {
                                    new String("null cannot be cast to non-null type kotlin.String");
                                    File file0 = new File(((String)object9.getClass().getField("dataDir").get(object9)), "app_ps");
                                    if(!file0.exists()) {
                                        file0.mkdirs();
                                    }
                                    file1 = new File(file0, "attest_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".p7b");
                                    fileOutputStream0 = new FileOutputStream(file1);
                                    break;
                                }
                                goto label_501;
                            }
                            goto label_507;
                        }
                        goto label_513;
                    }
                }
                catch(Exception exception6) {
                    goto label_546;
                }
            }
            try {
                fileOutputStream0.write(arr_b2);
                goto label_494;
            }
            catch(Throwable throwable2) {
                try {
                    Pr.l(fileOutputStream0, throwable2);
                    throw throwable2;
                label_494:
                    Pr.l(fileOutputStream0, null);
                    ss ss40 = Lk.c;
                    if(ss40 == null) {
                        new String("module");
                        ss40 = null;
                    }
                    ss40.a("Saved attestation chain to: " + file1.getAbsolutePath());
                    goto label_552;
                label_501:
                    ss ss41 = Lk.c;
                    if(ss41 == null) {
                        new String("module");
                        ss41 = null;
                    }
                    ss41.a("Could not determine app data directory");
                    goto label_552;
                label_507:
                    ss ss42 = Lk.c;
                    if(ss42 == null) {
                        new String("module");
                        ss42 = null;
                    }
                    ss42.a("No valid certificates to create P7B");
                    goto label_552;
                label_513:
                    Object object10 = iterator4.next();
                    if(v14 < 0) {
                        G9.I();
                        throw null;
                    }
                    s18 = (String)object10;
                }
                catch(Exception exception6) {
                    goto label_546;
                }
            }
            try {
                Certificate certificate3 = certificateFactory0.generateCertificate(new ByteArrayInputStream(Lk.Y(s18)));
                arrayList0.add(certificate3);
                X509Certificate x509Certificate0 = (X509Certificate)certificate3;
                ss ss43 = Lk.c;
                if(ss43 == null) {
                    new String("module");
                    ss43 = null;
                }
                ss43.a("Added chain cert " + v14 + " to P7B:");
                ss ss44 = Lk.c;
                if(ss44 == null) {
                    new String("module");
                    ss44 = null;
                }
                ss44.a("  Subject: " + x509Certificate0.getSubjectDN());
                ss ss45 = Lk.c;
                if(ss45 == null) {
                    new String("module");
                    ss45 = null;
                }
                ss45.a("  Issuer: " + x509Certificate0.getIssuerDN());
                ++v14;
                goto label_463;
            }
            catch(Exception exception8) {
                try {
                    ss ss46 = Lk.c;
                    if(ss46 == null) {
                        new String("module");
                        ss46 = null;
                    }
                    ss46.a("Failed to parse chain certificate " + v14 + ": " + exception8.getClass().getSimpleName() + ": " + exception8.getMessage());
                    ++v14;
                    goto label_463;
                }
                catch(Exception exception6) {
                }
            }
            try {
            label_546:
                ss ss47 = Lk.c;
                if(ss47 == null) {
                    new String("module");
                    ss47 = null;
                }
                ss47.a("Failed to save P7B file: " + exception6.getMessage());
            }
            catch(Exception exception5) {
                exception9 = exception5;
                goto label_617;
            }
        }
        try {
        label_552:
            field2 = Lk.q;
            if(field2 == null) {
                goto label_554;
            }
            goto label_556;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_554:
            new String("attestationResultSelfRefField");
            field2 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_556:
            field2.set(object4, object4);
            method4 = Lk.k;
            if(method4 == null) {
                goto label_559;
            }
            goto label_561;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
        label_559:
            new String("optionalOfMethod");
            method4 = null;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_561:
            xposedInterface$BeforeHookCallback0.returnAndSkip(method4.invoke(null, object4));
        }
        catch(Exception exception0) {
            goto label_616;
        }
        return new os();
        try {
        label_563:
            Object object11 = iterator3.next();
            if(v13 < 0) {
                G9.I();
                throw null;
            }
            byte[] arr_b3 = Lk.Y(((String)object11));
            Method method5 = Lk.n;
            if(method5 == null) {
                new String("certificateListAddMethod");
                method5 = null;
            }
            Method method6 = Lk.l;
            if(method6 == null) {
                new String("byteStringFromBytesMethod");
                method6 = null;
            }
            method5.invoke(object7, method6.invoke(null, arr_b3));
            ++v13;
            goto label_404;
        }
        catch(Exception exception5) {
            exception9 = exception5;
            goto label_617;
        }
        try {
        label_582:
            Object object12 = iterator2.next();
            s19 = (String)object12;
        }
        catch(Exception exception0) {
            goto label_616;
        }
        try {
            ss ss48 = Lk.c;
            if(ss48 == null) {
                new String("module");
                ss48 = null;
            }
            parcelFileDescriptor1 = ss48.openRemoteFile(s19);
        }
        catch(Exception exception10) {
            goto label_609;
        }
        try {
            bufferedReader1 = new BufferedReader(new InputStreamReader(new FileInputStream(parcelFileDescriptor1.getFileDescriptor()), Q8.a), 0x2000);
        }
        catch(Throwable throwable3) {
            goto label_604;
        }
        try {
            s20 = cl.N(bufferedReader1);
            goto label_595;
        }
        catch(Throwable throwable4) {
            try {
                Pr.l(bufferedReader1, throwable4);
                throw throwable4;
            label_595:
                Pr.l(bufferedReader1, null);
                ((ArrayList)list1).add(uF.h0(BF.W(BF.W(BF.W(BF.W(s20, "-----BEGIN CERTIFICATE-----", ""), "-----END CERTIFICATE-----", ""), "\n", ""), "\r", "")).toString());
                ss ss49 = Lk.c;
                if(ss49 == null) {
                    new String("module");
                    ss49 = null;
                }
                ss49.a("Loaded certificate from " + s19);
                goto label_606;
            }
            catch(Throwable throwable3) {
            }
        }
        try {
        label_604:
            Pr.l(parcelFileDescriptor1, throwable3);
            throw throwable3;
        label_606:
            Pr.l(parcelFileDescriptor1, null);
            goto label_258;
        }
        catch(Exception exception10) {
            try {
            label_609:
                ss ss50 = Lk.c;
                if(ss50 == null) {
                    new String("module");
                    ss50 = null;
                }
                ss50.a("Failed to load " + s19 + ": " + exception10.getMessage());
                goto label_258;
            }
            catch(Exception exception0) {
            }
        }
    label_616:
        exception9 = exception0;
    label_617:
        ss ss51 = Lk.c;
        if(ss51 == null) {
            new String("module");
        }
        else {
            ss1 = ss51;
        }
        ss1.a("Failed to create attestation result: " + exception9.getMessage());
        xposedInterface$BeforeHookCallback0.throwAndSkip(new IllegalStateException("Failed to create the key pair."));
        return new os();
    }

    public static final int m(float f) {
        return Pr.z(((float)Math.ceil(f)));
    }

    public static int n(int v, int v1) {
        if(v < v1) {
            return -1;
        }
        return v == v1 ? 0 : 1;
    }

    public abstract Typeface o(Context arg1, Wi[] arg2);

    public Typeface p(Context context0, InputStream inputStream0) {
        File file1;
        File file0 = context0.getCacheDir();
        if(file0 != null) {
            String s = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
            int v = 0;
            while(v < 100) {
                file1 = new File(file0, s + v);
                try {
                    if(!file1.createNewFile()) {
                        goto label_7;
                    }
                    goto label_10;
                }
                catch(IOException unused_ex) {
                }
            label_7:
                ++v;
            }
        }
        file1 = null;
    label_10:
        if(file1 == null) {
            return null;
        }
        try {
            return Lk.p0(file1, inputStream0) ? Typeface.createFromFile(file1.getPath()) : null;
        }
        catch(RuntimeException unused_ex) {
            return null;
        }
        finally {
            file1.delete();
        }
    }

    public static final void q(Fj fj0, jK jK0) {
        int v = jK0.I.size();
        for(int v1 = 0; v1 < v; ++v1) {
            lK lK0 = (lK)jK0.I.get(v1);
            if(lK0 instanceof nK) {
                bw bw0 = new bw();
                bw0.d = ((nK)lK0).A;
                bw0.n = true;
                bw0.c();
                bw0.s.d(((nK)lK0).B);
                bw0.c();
                bw0.c();
                bw0.b = ((nK)lK0).C;
                bw0.c();
                bw0.c = ((nK)lK0).D;
                bw0.c();
                bw0.g = ((nK)lK0).E;
                bw0.c();
                bw0.e = ((nK)lK0).F;
                bw0.c();
                bw0.f = ((nK)lK0).G;
                bw0.o = true;
                bw0.c();
                bw0.h = ((nK)lK0).H;
                bw0.o = true;
                bw0.c();
                bw0.i = ((nK)lK0).I;
                bw0.o = true;
                bw0.c();
                bw0.j = ((nK)lK0).J;
                bw0.o = true;
                bw0.c();
                bw0.k = ((nK)lK0).K;
                bw0.p = true;
                bw0.c();
                bw0.l = ((nK)lK0).L;
                bw0.p = true;
                bw0.c();
                bw0.m = ((nK)lK0).M;
                bw0.p = true;
                bw0.c();
                fj0.e(v1, bw0);
            }
            else if(lK0 instanceof jK) {
                Fj fj1 = new Fj();
                fj1.k = ((jK)lK0).z;
                fj1.c();
                fj1.l = ((jK)lK0).A;
                fj1.s = true;
                fj1.c();
                fj1.o = ((jK)lK0).D;
                fj1.s = true;
                fj1.c();
                fj1.p = ((jK)lK0).E;
                fj1.s = true;
                fj1.c();
                fj1.q = ((jK)lK0).F;
                fj1.s = true;
                fj1.c();
                fj1.r = ((jK)lK0).G;
                fj1.s = true;
                fj1.c();
                fj1.m = ((jK)lK0).B;
                fj1.s = true;
                fj1.c();
                fj1.n = ((jK)lK0).C;
                fj1.s = true;
                fj1.c();
                fj1.f = ((jK)lK0).H;
                fj1.g = true;
                fj1.c();
                Jk.q(fj1, ((jK)lK0));
                fj0.e(v1, fj1);
            }
        }
    }

    public static void r(Activity activity0, Xo xo0) {
        if(activity0 instanceof dp) {
            fp fp0 = ((dp)activity0).b();
            if(fp0 != null) {
                fp0.d(xo0);
            }
        }
    }

    public static final boolean s(int v, int v1) {
        return v == v1;
    }

    public static final boolean t(int v, int v1) {
        return v == v1;
    }

    public static final boolean u(int v, int v1) {
        return v == v1;
    }

    public static final boolean v(int v, int v1) {
        return v == v1;
    }

    public Wi w(Wi[] arr_wi) {
        Wi wi0 = null;
        int v1 = 0x7FFFFFFF;
        for(int v = 0; v < arr_wi.length; ++v) {
            Wi wi1 = arr_wi[v];
            int v2 = wi1.d + Math.abs(wi1.c - 400) * 2;
            if(wi0 == null || v1 > v2) {
                wi0 = wi1;
                v1 = v2;
            }
        }
        return wi0;
    }

    public static final boolean x(ui ui0, x1 x10) {
        switch(ui0.E0().ordinal()) {
            case 1: {
                ui ui1 = CM.t(ui0);
                if(ui1 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                return Jk.x(ui1, x10) || Jk.y(ui0, ui1, 1, x10);
            }
            case 0: 
            case 2: {
                return Jk.K(ui0, x10);
            }
            case 3: {
                return ui0.D0().a ? ((Boolean)x10.n(ui0)).booleanValue() : Jk.K(ui0, x10);
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    public static final boolean y(ui ui0, ui ui1, int v, x1 x10) {
        if(Jk.M(ui0, ui1, v, x10)) {
            return true;
        }
        Boolean boolean0 = (Boolean)Wl.Q(ui0, v, new ru(ui0, ui1, v, x10, 0));
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public static final VA z(View view0) {
        Ah ah0 = new Ah(NC.W(NC.V(view0, hK.N), hK.O));
        return !ah0.hasNext() ? null : ((VA)ah0.next());
    }
}

