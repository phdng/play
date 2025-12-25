import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Path;
import android.net.Uri.Builder;
import android.net.Uri;
import android.os.Binder;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.b;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.node.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import jeb.synthetic.TWR;

public abstract class Wl {
    public static final yg a;
    public static final int[] b;
    public static final Object[] c;
    public static final Class[] d;
    public static final q2 e;
    public static final te f;
    public static final yg g;
    public static final Qm h;
    public static final MA i;
    public static final Qm j;
    public static final kF k;
    public static Ok l;

    static {
        Wl.a = new yg("RESUME_TOKEN", 1);
        Wl.b = new int[0];
        Wl.c = new Object[0];
        Wl.d = new Class[]{Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
        Wl.e = new q2(2);
        Wl.f = new te(1.0f, 1.0f);
        Wl.g = new yg("NULL", 1);
        Wl.h = new Qm(29);
        Wl.i = new MA(0);
        Wl.j = new Qm(28);
        Wl.k = new kF();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public static E4 A(Context context0, Li li0) {
        Cursor cursor0;
        PackageManager packageManager0 = context0.getPackageManager();
        context0.getResources();
        String s = (String)li0.b;
        ProviderInfo providerInfo0 = packageManager0.resolveContentProvider(s, 0);
        if(providerInfo0 == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + s);
        }
        String s1 = providerInfo0.packageName;
        String s2 = (String)li0.c;
        if(!s1.equals(s2)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + s + ", but package was not " + s2);
        }
        Signature[] arr_signature = packageManager0.getPackageInfo(providerInfo0.packageName, 0x40).signatures;
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_signature.length; ++v) {
            arrayList0.add(arr_signature[v].toByteArray());
        }
        q2 q20 = Wl.e;
        Collections.sort(arrayList0, q20);
        List list0 = (List)li0.e;
        if(list0 == null) {
            list0 = Collections.emptyList();
        }
    alab1:
        for(int v1 = 0; true; ++v1) {
            cursor0 = null;
            if(v1 >= list0.size()) {
                providerInfo0 = null;
                break;
            }
            ArrayList arrayList1 = new ArrayList(((Collection)list0.get(v1)));
            Collections.sort(arrayList1, q20);
            if(arrayList0.size() == arrayList1.size()) {
                int v2 = 0;
                while(v2 < arrayList0.size()) {
                    if(!Arrays.equals(((byte[])arrayList0.get(v2)), ((byte[])arrayList1.get(v2)))) {
                        continue alab1;
                    }
                    ++v2;
                }
                break;
            }
        }
        if(providerInfo0 == null) {
            return new E4(1, null);
        }
        String s3 = providerInfo0.authority;
        ArrayList arrayList2 = new ArrayList();
        Uri uri0 = new Uri.Builder().scheme("content").authority(s3).build();
        Uri uri1 = new Uri.Builder().scheme("content").authority(s3).appendPath("file").build();
        try {
            cursor0 = Ki.a(context0.getContentResolver(), uri0, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{((String)li0.d)}, null, null);
            if(cursor0 != null && cursor0.getCount() > 0) {
                int v3 = cursor0.getColumnIndex("result_code");
                arrayList2 = new ArrayList();
                int v4 = cursor0.getColumnIndex("_id");
                int v5 = cursor0.getColumnIndex("file_id");
                int v6 = cursor0.getColumnIndex("font_ttc_index");
                int v7 = cursor0.getColumnIndex("font_weight");
                int v8 = cursor0.getColumnIndex("font_italic");
                while(cursor0.moveToNext()) {
                    int v9 = v3 == -1 ? 0 : cursor0.getInt(v3);
                    int v10 = v6 == -1 ? 0 : cursor0.getInt(v6);
                    arrayList2.add(new Wi((v5 == -1 ? ContentUris.withAppendedId(uri0, cursor0.getLong(v4)) : ContentUris.withAppendedId(uri1, cursor0.getLong(v5))), v10, (v7 == -1 ? 400 : cursor0.getInt(v7)), v8 != -1 && cursor0.getInt(v8) == 1, v9));
                }
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return new E4(0, ((Wi[])arrayList2.toArray(new Wi[0])));
    }

    public static final QA B(eL eL0) {
        NA nA0 = new NA();  // initializer: Ljava/lang/Object;-><init>()V
        F5 f50 = ((za)eL0).f();
        Ks ks0 = eL0 instanceof Sj ? ((za)(((Sj)eL0))).d() : Ic.B;
        aL aL0 = (aL)f50.a.get("androidx.lifecycle.internal.SavedStateHandlesVM");
        if(!QA.class.isInstance(aL0)) {
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            linkedHashMap0.putAll(((LinkedHashMap)ks0.A));
            linkedHashMap0.put(B1.n0, "androidx.lifecycle.internal.SavedStateHandlesVM");
            try {
                aL0 = new QA();
            }
            catch(AbstractMethodError unused_ex) {
                nA0.b();
                throw null;
            }
            aL aL1 = (aL)f50.a.put("androidx.lifecycle.internal.SavedStateHandlesVM", aL0);
        }
        return (QA)aL0;
    }

    public static String C(int v, int v1) {
        StringBuilder stringBuilder0;
        switch(v) {
            case 0x40: {
                stringBuilder0 = new StringBuilder("[APPLICATION ");
                break;
            }
            case 0x80: {
                stringBuilder0 = new StringBuilder("[CONTEXT ");
                break;
            }
            case 0xC0: {
                stringBuilder0 = new StringBuilder("[PRIVATE ");
                break;
            }
            default: {
                stringBuilder0 = new StringBuilder("[UNIVERSAL ");
            }
        }
        stringBuilder0.append(v1);
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }

    public static final void D(xc xc0, Throwable throwable0) {
        try {
            zc zc0 = (zc)xc0.c(B1.O);
            if(zc0 != null) {
                zc0.e(xc0, throwable0);
                return;
            }
        }
        catch(Throwable throwable1) {
            if(throwable0 != throwable1) {
                RuntimeException runtimeException0 = new RuntimeException("Exception while trying to handle coroutine exception", throwable1);
                Fd.k(runtimeException0, throwable0);
                throwable0 = runtimeException0;
            }
            Fd.A(xc0, throwable0);
            return;
        }
        Fd.A(xc0, throwable0);
    }

    public static int E(byte[] arr_b) {
        if(arr_b == null) {
            return 0;
        }
        int v = arr_b.length;
        int v1;
        for(v1 = v + 1; true; v1 = v1 * 0x101 ^ arr_b[v]) {
            --v;
            if(v < 0) {
                break;
            }
        }
        return v1;
    }

    public static final float[] F(float[] arr_f) {
        float f = arr_f[0];
        float f1 = arr_f[3];
        float f2 = arr_f[6];
        float f3 = arr_f[1];
        float f4 = arr_f[4];
        float f5 = arr_f[7];
        float f6 = arr_f[2];
        float f7 = arr_f[5];
        float f8 = arr_f[8];
        float f9 = f4 * f8 - f5 * f7;
        float f10 = f5 * f6 - f3 * f8;
        float f11 = f3 * f7 - f4 * f6;
        float f12 = f2 * f11 + (f1 * f10 + f * f9);
        float[] arr_f1 = new float[arr_f.length];
        arr_f1[0] = f9 / f12;
        arr_f1[1] = f10 / f12;
        arr_f1[2] = f11 / f12;
        arr_f1[3] = (f2 * f7 - f1 * f8) / f12;
        arr_f1[4] = (f8 * f - f2 * f6) / f12;
        arr_f1[5] = (f6 * f1 - f7 * f) / f12;
        arr_f1[6] = (f1 * f5 - f2 * f4) / f12;
        arr_f1[7] = (f2 * f3 - f5 * f) / f12;
        arr_f1[8] = (f * f4 - f1 * f3) / f12;
        return arr_f1;
    }

    public static final js G(cb cb0, js js0) {
        if(js0.a(g2.V)) {
            return js0;
        }
        cb0.V(1219399079);
        O o0 = new O(2, cb0);
        js js1 = (js)js0.c(gs.a, o0);
        cb0.r(false);
        return js1;
    }

    public static final float[] H(float[] arr_f, float[] arr_f1) {
        float f = arr_f[0];
        float f1 = arr_f1[0];
        float f2 = arr_f[3];
        float f3 = arr_f1[1];
        float f4 = arr_f[6];
        float f5 = arr_f1[2];
        float f6 = arr_f[1];
        float f7 = arr_f[4];
        float f8 = arr_f[7];
        float f9 = arr_f[2];
        float f10 = arr_f[5];
        float f11 = arr_f[8];
        float f12 = arr_f1[3];
        float f13 = arr_f1[4];
        float f14 = f4 * arr_f1[5] + (f2 * f13 + f * f12);
        float f15 = f8 * arr_f1[5] + (f7 * f13 + f6 * f12);
        float f16 = arr_f1[5] * f11 + (f13 * f10 + f12 * f9);
        float f17 = arr_f1[6];
        float f18 = arr_f1[7];
        return new float[]{f4 * f5 + (f2 * f3 + f * f1), f8 * f5 + (f7 * f3 + f6 * f1), f5 * f11 + (f3 * f10 + f1 * f9), f14, f15, f16, f4 * arr_f1[8] + (f2 * f18 + f * f17), f8 * arr_f1[8] + (f7 * f18 + f6 * f17), f11 * arr_f1[8] + (f10 * f18 + f9 * f17)};
    }

    public static final float[] I(float[] arr_f, float[] arr_f1) {
        float f = arr_f[0];
        float f1 = arr_f1[0] * f;
        float f2 = arr_f[1];
        float f3 = arr_f1[1] * f2;
        float f4 = arr_f[2];
        return new float[]{f1, f3, arr_f1[2] * f4, arr_f1[3] * f, arr_f1[4] * f2, arr_f1[5] * f4, f * arr_f1[6], f2 * arr_f1[7], f4 * arr_f1[8]};
    }

    public static final void J(float[] arr_f, float[] arr_f1) {
        float f = arr_f1[0];
        float f1 = arr_f1[1];
        float f2 = arr_f1[2];
        arr_f1[0] = arr_f[6] * f2 + (arr_f[3] * f1 + arr_f[0] * f);
        arr_f1[1] = arr_f[7] * f2 + (arr_f[4] * f1 + arr_f[1] * f);
        arr_f1[2] = arr_f[8] * f2 + (arr_f[5] * f1 + arr_f[2] * f);
    }

    public static final float K(float[] arr_f, float f, float f1, float f2) {
        return arr_f[6] * f2 + (arr_f[3] * f1 + arr_f[0] * f);
    }

    public static final float L(float[] arr_f, float f, float f1, float f2) {
        return arr_f[7] * f2 + (arr_f[4] * f1 + arr_f[1] * f);
    }

    public static final float M(float[] arr_f, float f, float f1, float f2) {
        return arr_f[8] * f2 + (arr_f[5] * f1 + arr_f[2] * f);
    }

    public static final void N(VH vH0, ZH zH0, Yt yt0) {
        ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
        try {
            ZD zD1 = zD0.j();
            try {
                pI pI0 = vH0.d();
                if(pI0 == null) {
                    return;
                }
                iI iI0 = vH0.e;
                if(iI0 == null) {
                    return;
                }
                in in0 = vH0.c();
                if(in0 == null) {
                    return;
                }
                kH kH0 = vH0.a;
                boolean z = vH0.b();
                Lk.I0(zH0, kH0, pI0.a, in0, iI0, z, yt0);
            }
            finally {
                ZD.p(zD1);
            }
        }
        finally {
            zD0.c();
        }
    }

    public static boolean O(zy zy0, zy zy1) {
        if(zy0.z.z.length == zy1.z.z.length) {
            A5[] arr_a5 = zy0.j();
            A5[] arr_a51 = zy1.j();
            if(arr_a5.length == arr_a51.length) {
                for(int v = 0; v != arr_a5.length; ++v) {
                    A5 a50 = arr_a5[v];
                    A5 a51 = arr_a51[v];
                    if(a50 != a51 && (a50 == null || a51 == null || !a50.z.n(a51.z) || !qJ.r(a50.A).equals(qJ.r(a51.A)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final rv P(a a0) {
        rv rv0 = a0.H;
        if(rv0 == null) {
            throw new IllegalStateException("LayoutNode should be attached to an owner");
        }
        return rv0;
    }

    public static final Object Q(ui ui0, int v, bj bj0) {
        Object object0;
        is is0 = ui0.z;
        if(!is0.L) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        is is1 = is0.D;
        a a0 = Lm.V(ui0);
    alab1:
        while(true) {
            is is2 = null;
            object0 = null;
            if(a0 == null) {
                break;
            }
            if((((is)a0.V.f).C & 0x400) != 0) {
                while(is1 != null) {
                    if((is1.B & 0x400) != 0) {
                        is2 = is1;
                        bt bt0 = null;
                        while(is2 != null) {
                            if(is2 instanceof ui) {
                                break alab1;
                            }
                            if((is2.B & 0x400) != 0 && is2 instanceof ke) {
                                is is3 = ((ke)is2).N;
                                int v1 = 0;
                                while(is3 != null) {
                                    if((is3.B & 0x400) != 0) {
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
                                    is2 = Lm.o(bt0);
                                }
                            }
                            else {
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
        if(((ui)is2) != null && Jk.j(((Vn)((ui)is2).n(l6.a)), ((Vn)ui0.n(l6.a)))) {
            return null;
        }
        int v2 = 5;
        Vn vn0 = (Vn)ui0.n(l6.a);
        if(vn0 != null) {
            if(!fi.a(v, 5)) {
                v2 = 6;
                if(!fi.a(v, 6) && !fi.a(v, 3) && !fi.a(v, 4)) {
                    if(fi.a(v, 1)) {
                        v2 = 2;
                    }
                    else {
                        if(!fi.a(v, 2)) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                        v2 = 1;
                    }
                }
            }
            po po0 = vn0.a;
            if(((Co)po0.a.d.getValue()).j <= 0) {
                return bj0.n(Vn.f);
            }
            Ko ko0 = po0.a;
            if(((Collection)((Co)ko0.d.getValue()).g).isEmpty()) {
                return bj0.n(Vn.f);
            }
            int v3 = vn0.g(v2) ? Math.min(((Co)ko0.d.getValue()).j - 1, ((Do)F9.U(((List)((Co)ko0.d.getValue()).g))).a + po0.b) : Math.max(0, ((Uv)ko0.c.b).g() - po0.b);
            az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
            vn0.b.getClass();
            Sn sn0 = new Sn(v3, v3);
            bt bt1 = vn0.b.a;
            bt1.b(sn0);
            az0.z = sn0;
            while(object0 == null && vn0.f(((Sn)az0.z), v2)) {
                Sn sn1 = (Sn)az0.z;
                int v4 = sn1.a;
                boolean z = vn0.g(v2);
                int v5 = sn1.b;
                if(z) {
                    ++v5;
                }
                else {
                    --v4;
                }
                Sn sn2 = new Sn(v4, v5);
                bt1.b(sn2);
                bt1.l(((Sn)az0.z));
                az0.z = sn2;
                a a1 = ko0.m;
                if(a1 != null) {
                    a1.j();
                }
                object0 = bj0.n(new Un(vn0, az0, v2));
            }
            bt1.l(((Sn)az0.z));
            a a2 = ko0.m;
            if(a2 != null) {
                a2.j();
                return object0;
            }
        }
        return object0;
    }

    public static void R(EditorInfo editorInfo0, CharSequence charSequence0, int v, int v1) {
        if(editorInfo0.extras == null) {
            editorInfo0.extras = new Bundle();
        }
        SpannableStringBuilder spannableStringBuilder0 = charSequence0 == null ? null : new SpannableStringBuilder(charSequence0);
        editorInfo0.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", spannableStringBuilder0);
        editorInfo0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", v);
        editorInfo0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", v1);
    }

    public static void S(dj dj0, Q q0, Q q1) {
        try {
            Fd.J(Lk.E0(Lk.r0(q0, q1, dj0)), PJ.a, null);
        }
        catch(Throwable throwable0) {
            q1.l(new Dz(throwable0));
            throw throwable0;
        }
    }

    public static v T(r r0, String s) {
        if(s.length() != 0 && s.charAt(0) == 35) {
            try {
                int v = (s.length() - 1) / 2;
                byte[] arr_b = new byte[v];
                for(int v1 = 0; v1 != v; ++v1) {
                    arr_b[v1] = (byte)(qJ.B(s.charAt(v1 * 2 + 2)) | qJ.B(s.charAt(v1 * 2 + 1)) << 4);
                }
                return v.o(arr_b);
            }
            catch(IOException unused_ex) {
                throw new u("can\'t recode value for oid " + r0.z, 0);
            }
        }
        if(s.length() != 0 && s.charAt(0) == 92) {
            s = s.substring(1);
        }
        if(!r0.n(J5.t) && !r0.n(J5.u)) {
            if(r0.n(J5.r)) {
                return new k(s);
            }
            if(!r0.n(J5.o) && !r0.n(J5.p) && !r0.n(J5.q) && !r0.n(J5.s)) {
                char[] arr_c = s.toCharArray();
                ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                try {
                    tF.d(arr_c, byteArrayOutputStream0);
                    return new kd(byteArrayOutputStream0.toByteArray());
                }
                catch(IOException unused_ex) {
                    throw new IllegalStateException("cannot encode string to byte array!");
                }
            }
            return new fd(s);
        }
        return new ad(s);
    }

    public static o7 a(int v, int v1, int v2) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if(v != -2) {
            switch(v) {
                case -1: {
                    if(v1 != 1) {
                        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                    }
                    return new sb(1, 2, null);
                }
                case 0: {
                    return v1 == 1 ? new o7(0, null) : new sb(1, v1, null);
                }
                default: {
                    if(v != 0x7FFFFFFF) {
                        return v1 == 1 ? new o7(v, null) : new sb(v, v1, null);
                    }
                    return new o7(0x7FFFFFFF, null);
                }
            }
        }
        if(v1 == 1) {
            y8.h.getClass();
            return new o7(x8.b, null);
        }
        return new sb(1, v1, null);
    }

    public static final void b(ZH zH0, bj bj0, js js0, yI yI0, Y9 y90, bj bj1, Ns ns0, j7 j70, boolean z, int v, int v1, Rk rk0, Um um0, boolean z1, boolean z2, ej ej0, cb cb0, int v2, int v3) {
        ZH zH1;
        boolean z10;
        VH vH3;
        VH vH2;
        se se1;
        li li2;
        Gi gi1;
        MH mH1;
        long v15;
        qi qi1;
        li li1;
        TI tI2;
        R4 r42;
        Jg jg1;
        sI sI1;
        h1 h13;
        h1 h12;
        MH mH0;
        h1 h11;
        int v11;
        cb0.W(-958708118);
        int v4 = 2;
        int v5 = (v2 & 14) == 0 ? (cb0.f(zH0) ? 4 : 2) | v2 : v2;
        int v6 = 16;
        if((v2 & 0x70) == 0) {
            v5 |= (cb0.h(bj0) ? 0x20 : 16);
        }
        int v7 = 0x80;
        if((v2 & 0x380) == 0) {
            v5 |= (cb0.f(js0) ? 0x100 : 0x80);
        }
        int v8 = 0x400;
        if((v2 & 0x1C00) == 0) {
            v5 |= (cb0.f(yI0) ? 0x800 : 0x400);
        }
        int v9 = 0x2000;
        if((v2 & 0xE000) == 0) {
            v5 |= (cb0.f(y90) ? 0x4000 : 0x2000);
        }
        int v10 = 0x10000;
        if((v2 & 0x70000) == 0) {
            v5 |= (cb0.h(bj1) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x380000) == 0) {
            v5 |= (cb0.f(ns0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x1C00000) == 0) {
            v5 |= (cb0.f(j70) ? 0x800000 : 0x400000);
        }
        if((v2 & 0xE000000) == 0) {
            v5 |= (cb0.g(z) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x70000000) == 0) {
            v5 |= (cb0.d(v) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 14) == 0) {
            if(cb0.d(v1)) {
                v4 = 4;
            }
            v11 = v3 | v4;
        }
        else {
            v11 = v3;
        }
        if((v3 & 0x70) == 0) {
            if(cb0.f(rk0)) {
                v6 = 0x20;
            }
            v11 |= v6;
        }
        if((v3 & 0x380) == 0) {
            if(cb0.f(um0)) {
                v7 = 0x100;
            }
            v11 |= v7;
        }
        if((v3 & 0x1C00) == 0) {
            if(cb0.g(z1)) {
                v8 = 0x800;
            }
            v11 |= v8;
        }
        if((0xE000 & v3) == 0) {
            if(cb0.g(z2)) {
                v9 = 0x4000;
            }
            v11 |= v9;
        }
        if((v3 & 0x70000) == 0) {
            if(cb0.h(ej0)) {
                v10 = 0x20000;
            }
            v11 |= v10;
        }
        if((v5 & 0x5B6DB6DB) == 306783378 && (v11 & 0x5B6DB) == 74898 && cb0.D()) {
            cb0.Q();
        }
        else {
            cb0.S();
            if((v2 & 1) != 0 && !cb0.B()) {
                cb0.Q();
            }
            cb0.s();
            cb0.V(0xE2A708A4);
            qi qi0 = cb0.L();
            h1 h10 = Xa.a;
            if(qi0 == h10) {
                qi0 = new qi();
                cb0.h0(qi0);
            }
            cb0.r(false);
            Object object0 = cb0.k(mb.l);
            se se0 = (se)cb0.k(mb.e);
            Gi gi0 = (Gi)cb0.k(mb.h);
            long v12 = ((tI)cb0.k(uI.a)).b;
            li li0 = (li)cb0.k(mb.f);
            Object object1 = cb0.k(mb.q);
            le le0 = (le)cb0.k(mb.m);
            Xu xu0 = v != 1 || z || !rk0.a ? Xu.z : Xu.A;
            Object[] arr_object = {xu0};
            G7 g70 = MH.f;
            cb0.V(0xEFBBAF61);
            boolean z3 = cb0.f(xu0);
            K k0 = cb0.L();
            if(z3 || k0 == h10) {
                k0 = new K(10, xu0);
                cb0.h0(k0);
            }
            cb0.r(false);
            Object object2 = Ik.O(arr_object, g70, k0, cb0, 4);
            cb0.V(0x1E7B2B64);
            boolean z4 = cb0.f(zH0);
            boolean z5 = cb0.f(y90);
            TI tI0 = cb0.L();
            sI sI0 = zH0.c;
            R4 r40 = zH0.a;
            if(z4 || z5 || tI0 == h10) {
                TI tI1 = Fd.t(y90, r40);
                if(sI0 == null) {
                    h11 = h10;
                    mH0 = (MH)object2;
                    tI0 = tI1;
                }
                else {
                    h11 = h10;
                    mH0 = (MH)object2;
                    int v13 = tI1.b.d(((int)(sI0.a >> 0x20)));
                    int v14 = tI1.b.d(((int)(sI0.a & 0xFFFFFFFFL)));
                    P4 p40 = new P4(tI1.a);
                    p40.a(new IE(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, iH.c, null, 0xEFFF), Math.min(v13, v14), Math.max(v13, v14));
                    tI0 = new TI(p40.c(), tI1.b);
                }
                cb0.h0(tI0);
            }
            else {
                h11 = h10;
                mH0 = (MH)object2;
            }
            cb0.r(false);
            R4 r41 = tI0.a;
            Ky ky0 = cb0.A();
            if(ky0 == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            ky0.a |= 1;
            cb0.V(0x44FAF204);
            boolean z6 = cb0.f(le0);
            VH vH0 = cb0.L();
            Jg jg0 = Jg.z;
            if(z6) {
                h12 = h11;
            label_131:
                jg1 = jg0;
                li1 = li0;
                qi1 = qi0;
                sI1 = sI0;
                v15 = v12;
                h13 = h12;
                r42 = r41;
                mH1 = mH0;
                tI2 = tI0;
                VH vH1 = new VH(new kH(r41, yI0, 0x7FFFFFFF, 1, z, 1, se0, gi0, jg1), ky0, le0);
                cb0.h0(vH1);
                vH0 = vH1;
            }
            else {
                h12 = h11;
                if(vH0 == h12) {
                    goto label_131;
                }
                else {
                    h13 = h12;
                    sI1 = sI0;
                    jg1 = jg0;
                    r42 = r41;
                    tI2 = tI0;
                    li1 = li0;
                    qi1 = qi0;
                    v15 = v12;
                    mH1 = mH0;
                }
            }
            cb0.r(false);
            vH0.s = bj0;
            vH0.v.l(v15);
            vH0.r.b = um0;
            vH0.r.c = li1;
            vH0.j = r40;
            kH kH0 = vH0.a;
            if(!Jk.j(kH0.a, r42) || !Jk.j(kH0.b, yI0) || kH0.e != z || !Jk.v(kH0.f, 1) || kH0.c != 0x7FFFFFFF || kH0.d != 1 || !Jk.j(kH0.g, se0) || !Jk.j(kH0.i, jg1)) {
                gi1 = gi0;
                se1 = se0;
                li2 = li1;
                kH0 = new kH(r42, yI0, 0x7FFFFFFF, 1, z, 1, se1, gi1, jg1);
            }
            else {
                gi1 = gi0;
                if(kH0.h == gi1) {
                    li2 = li1;
                    se1 = se0;
                }
                else {
                    se1 = se0;
                    li2 = li1;
                    kH0 = new kH(r42, yI0, 0x7FFFFFFF, 1, z, 1, se1, gi1, jg1);
                }
            }
            vH2 = vH0;
            boolean z7 = true;
            if(vH2.a != kH0) {
                vH2.p = true;
            }
            vH2.a = kH0;
            iI iI0 = vH2.e;
            G7 g71 = vH2.d;
            g71.getClass();
            boolean z8 = Jk.j(sI1, ((hg)g71.B).c());
            boolean z9 = Jk.j(((ZH)g71.A).a, r40);
            long v16 = zH0.b;
            if(z9) {
                vH3 = vH2;
                if(sI.a(((ZH)g71.A).b, v16)) {
                    z10 = false;
                }
                else {
                    ((hg)g71.B).f(sI.e(v16), sI.d(v16));
                    z10 = true;
                }
                z7 = false;
            }
            else {
                g71.B = new hg(r40, v16);
                vH3 = vH2;
                z10 = false;
            }
            if(sI1 == null) {
                ((hg)g71.B).d = -1;
                ((hg)g71.B).e = -1;
            }
            else {
                long v17 = sI1.a;
                if(!sI.b(v17)) {
                    ((hg)g71.B).e(sI.e(v17), sI.d(v17));
                }
            }
            long v18 = 0L;
            if(z7 || !z10 && !z8) {
                ((hg)g71.B).d = -1;
                ((hg)g71.B).e = -1;
                zH1 = ZH.a(zH0, null, 0L, 3);
            }
            else {
                zH1 = zH0;
            }
            ZH zH2 = (ZH)g71.A;
            g71.A = zH1;
            if(iI0 != null) {
                iI0.a(zH2, zH1);
            }
            cb0.V(0xE2A708A4);
            NJ nJ0 = cb0.L();
            if(nJ0 == h13) {
                nJ0 = new NJ();
                cb0.h0(nJ0);
            }
            cb0.r(false);
            long v19 = System.currentTimeMillis();
            if(nJ0.f) {
                nJ0.e = v19;
                nJ0.a(zH0);
            }
            else {
                Long long0 = nJ0.e;
                if(long0 != null) {
                    v18 = (long)long0;
                }
                if(v19 > v18 + 5000L) {
                    nJ0.e = v19;
                    nJ0.a(zH0);
                }
            }
            cb0.V(0xE2A708A4);
            PH pH0 = cb0.L();
            if(pH0 == h13) {
                pH0 = new PH(nJ0);
                cb0.h0(pH0);
            }
            cb0.r(false);
            Yt yt0 = tI2.b;
            pH0.b = yt0;
            pH0.c = vH3.t;
            pH0.d = vH3;
            pH0.e.setValue(zH0);
            pH0.f = (X1)cb0.k(mb.d);
            pH0.g = (R3)cb0.k(mb.n);
            pH0.h = (Vw)cb0.k(mb.i);
            pH0.i = qi1;
            pH0.j.setValue(Boolean.valueOf(!z2));
            cb0.V(0x2E20B340);
            cb0.V(0xE2A708A4);
            ob ob0 = cb0.L();
            if(ob0 == h13) {
                ob ob1 = new ob(qJ.C(cb0));
                cb0.h0(ob1);
                ob0 = ob1;
            }
            cb0.r(false);
            Ob ob2 = ob0.z;
            W6 w60 = C4.i(cb0, false, 0xE2A708A4);
            if(w60 == h13) {
                w60 = new W6();
                cb0.h0(w60);
            }
            cb0.r(false);
            js js1 = gs.a;
            hc hc0 = new hc(vH3, ((eI)object0), z1, z2, zH0, rk0, yt0, pH0, ob2, w60);
            js js2 = b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(qi1), hc0), z1, ns0);
            cb0.V(-55007276);
            if(((eI)object0) != null) {
                qJ.f(cb0, new Zb(vH3, ol.K(Boolean.valueOf(z1 && !z2), cb0), ((eI)object0), pH0, rk0, yt0, null), PJ.a);
            }
            cb0.r(false);
            js js3 = YF.a(js1, 0x845FED, new jC(new fc(vH3, 1), null));
            ic ic0 = new ic(vH3, qi1, z2, pH0, yt0);
            if(z1) {
                js3 = Wl.v(js3, new gl(ic0, 3, ns0));
            }
            gC gC0 = new gC(pH0.t, pH0.s, null);
            js js4 = js3.d(new SuspendPointerInputElement(pH0.t, pH0.s, gC0, 4)).d(new PointerHoverIconModifierElement(false));
            js js5 = androidx.compose.ui.draw.a.a(js1, new d4(vH3, zH0, yt0, 3));
            js js6 = androidx.compose.ui.layout.a.d(js1, new ic(vH3, z1, ((oL)object1), pH0, zH0, yt0));
            js js7 = uC.a(js1, true, new nc(tI2, zH0, z1, rk0, z2, vH3, yt0, pH0, qi1));
            js js8 = !z1 || z2 ? js1 : Wl.v(js1, new ao(j70, vH3, zH0, yt0, 2));
            qJ.e(pH0, new ac(pH0, 0), cb0);
            qJ.e(rk0, new A3(((eI)object0), vH3, zH0, rk0, 2), cb0);
            js js9 = Wl.v(js1, new DH(vH3, pH0, zH0, !z2, v == 1, yt0, nJ0, vH3.t, rk0.e));
            js js10 = androidx.compose.ui.layout.a.d(Wl.v(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(js0.d(js2), new N2(li2, 21, vH3)), new N2(vH3, 8, pH0)).d(js9), new LH(mH1, z1, ns0)).d(js4).d(js7), new fc(vH3, 0));
            boolean z11 = z1 && vH3.b() && ((Boolean)vH3.q.getValue()).booleanValue();
            if(z11) {
                js1 = Wl.v(js1, new z4(3, pH0));
            }
            Wl.c(js10, pH0, CM.j(cb0, 0xE9B00DE0, new ec(ej0, vH3, yI0, v1, v, mH1, zH0, y90, js8, js5, js6, js1, w60, pH0, z11, z2, bj1, yt0, se1)), cb0, 0x1C0);
        }
        Ky ky1 = cb0.v();
        if(ky1 != null) {
            ky1.d = new h6(zH0, bj0, js0, yI0, y90, bj1, ns0, j70, z, v, v1, rk0, um0, z1, z2, ej0, v2, v3);
        }
    }

    public static final void c(js js0, PH pH0, Ca ca0, cb cb0, int v) {
        cb0.W(-20551815);
        cb0.V(0x2BB5B5D7);
        Ur ur0 = M6.c(B1.A, true, cb0);
        cb0.V(-1323940314);
        int v1 = cb0.P;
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
        pl.L(cb0, Sa.e, ur0);
        pl.L(cb0, Sa.d, xw0);
        D2 d20 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v1)) {
            C4.q(v1, cb0, v1, d20);
        }
        C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
        cb0.V(0x89A76B73);
        ca0.k(cb0, ((int)((v >> 3 & 0x70 | 8) >> 3 & 14)));
        cb0.r(false);
        cb0.r(false);
        cb0.r(true);
        cb0.r(false);
        cb0.r(false);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(js0, pH0, ca0, v, 5);
        }
    }

    public static final void d(Zi zi0, De de0, Ca ca0, cb cb0, int v) {
        cb0.W(-2032877254);
        int v1 = (v & 14) == 0 ? (cb0.h(zi0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.f(de0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (cb0.h(ca0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !cb0.D()) {
            Object object0 = cb0.k(P2.f);
            Object object1 = cb0.k(mb.e);
            jn jn0 = (jn)cb0.k(mb.k);
            ab ab0 = Fd.I(cb0);
            Ws ws0 = ol.K(ca0, cb0);
            Object object2 = Ik.O(new Object[0], null, o1.I, cb0, 6);
            cb0.V(0x1E7B2B64);
            boolean z = cb0.f(((View)object0));
            boolean z1 = cb0.f(((se)object1));
            Ge ge0 = cb0.L();
            if(z || z1 || ge0 == Xa.a) {
                Ge ge1 = new Ge(zi0, de0, ((View)object0), jn0, ((se)object1), ((UUID)object2));
                Ca ca1 = new Ca(0x1D1A4619, true, new a3(ws0, 1));
                Ce ce0 = ge1.F;
                ce0.h(ab0);
                ce0.G.setValue(ca1);
                ce0.I = true;
                if(ce0.C == null && !ce0.isAttachedToWindow()) {
                    throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                }
                ce0.c();
                cb0.h0(ge1);
                ge0 = ge1;
            }
            cb0.r(false);
            qJ.e(ge0, new X2(ge0, 0), cb0);
            qJ.i(new Y2(ge0, zi0, de0, jn0, 0), cb0);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(zi0, de0, ca0, v, 0);
        }
    }

    public static final x3 e() {
        return new x3(new Path());
    }

    public static final void f(PH pH0, cb cb0, int v) {
        cb0.W(-1436003720);
        if(pH0.d != null && ((Boolean)pH0.d.o.getValue()).booleanValue()) {
            R4 r40 = pH0.d == null ? null : pH0.d.a.a;
            if(r40 != null && r40.a.length() > 0) {
                cb0.V(0x44FAF204);
                boolean z = cb0.f(pH0);
                NH nH0 = cb0.L();
                h1 h10 = Xa.a;
                if(z || nH0 == h10) {
                    nH0 = new NH(pH0, 0);
                    cb0.h0(nH0);
                }
                cb0.r(false);
                se se0 = (se)cb0.k(mb.e);
                int v1 = pH0.b.d(((int)(pH0.i().b >> 0x20)));
                pI pI0 = pH0.d == null ? null : pH0.d.d();
                int v2 = Lk.m0(v1, 0, pI0.a.a.a.a.length());
                Vy vy0 = pI0.a.c(v2);
                long v3 = pl.d(se0.O(qH.b) / 2.0f + vy0.a, vy0.d);
                sc sc0 = new sc(nH0, pH0, null);
                js js0 = YF.a(gs.a, nH0, sc0);
                cb0.V(0xEFBC4181);
                boolean z1 = cb0.e(v3);
                U2 u20 = cb0.L();
                if(z1 || u20 == h10) {
                    u20 = new U2(v3, 1);
                    cb0.h0(u20);
                }
                cb0.r(false);
                W2.a(v3, uC.a(js0, false, u20), cb0, 0x180);
            }
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Ua(v, 1, pH0);
        }
    }

    public static final void g(js js0, Ca ca0, cb cb0, int v) {
        cb0.W(0xB9CB0778);
        int v1 = (v & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.h(ca0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !cb0.D()) {
            c3 c30 = c3.b;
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
            ky0.d = new d3(js0, ca0, v, 0);
        }
    }

    public static final void h(PH pH0, boolean z, cb cb0, int v) {
        cb0.W(626339208);
        if(z) {
            VH vH0 = pH0.d;
            oI oI0 = null;
            if(vH0 != null) {
                pI pI0 = vH0.d();
                if(pI0 != null) {
                    oI oI1 = pI0.a;
                    if(!(pH0.d == null ? true : pH0.d.p)) {
                        oI0 = oI1;
                    }
                }
            }
            if(oI0 != null) {
                if(!sI.b(pH0.i().b)) {
                    int v1 = pH0.b.d(((int)(pH0.i().b >> 0x20)));
                    int v2 = pH0.b.d(((int)(pH0.i().b & 0xFFFFFFFFL)));
                    Az az0 = oI0.a(v1);
                    Az az1 = oI0.a(Math.max(v2 - 1, 0));
                    cb0.V(0xE24B38C1);
                    if(pH0.d != null && ((Boolean)pH0.d.m.getValue()).booleanValue()) {
                        pl.g(true, az0, pH0, cb0, 0x206);
                    }
                    cb0.r(false);
                    if(pH0.d != null && ((Boolean)pH0.d.n.getValue()).booleanValue()) {
                        pl.g(false, az1, pH0, cb0, 0x206);
                    }
                }
                VH vH1 = pH0.d;
                if(vH1 != null) {
                    boolean z1 = Jk.j(pH0.q.a.a, pH0.i().a.a);
                    Wv wv0 = vH1.l;
                    if(!z1) {
                        wv0.setValue(Boolean.FALSE);
                    }
                    if(vH1.b()) {
                        if(((Boolean)wv0.getValue()).booleanValue()) {
                            pH0.m();
                        }
                        else {
                            pH0.j();
                        }
                    }
                }
            }
        }
        else {
            pH0.j();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new oc(pH0, z, v);
        }
    }

    public static final boolean i(kf kf0, long v) {
        if(kf0.z.L) {
            vl vl0 = (vl)Lm.V(kf0).V.c;
            if(vl0.f0.L) {
                int v1 = (int)(vl0.B >> 0x20);
                int v2 = (int)(vl0.B & 0xFFFFFFFFL);
                long v3 = pl.K(vl0);
                float f = Wt.d(v3);
                float f1 = Wt.e(v3);
                float f2 = Wt.d(v);
                if(f <= f2 && f2 <= ((float)v1) + f) {
                    float f3 = Wt.e(v);
                    return f1 <= f3 && f3 <= ((float)v2) + f1;
                }
            }
        }
        return false;
    }

    public static final void j(VH vH0) {
        iI iI0 = vH0.e;
        if(iI0 != null) {
            ZH zH0 = ZH.a(((ZH)vH0.d.A), null, 0L, 3);
            vH0.t.n(zH0);
            eI eI0 = iI0.a;
            AtomicReference atomicReference0 = eI0.b;
            while(true) {
                if(atomicReference0.compareAndSet(iI0, null)) {
                    eI0.a.d = false;
                    eI0.a.e = mC.V;
                    eI0.a.f = mC.W;
                    eI0.a.k = null;
                    eI0.a.a(fI.A);
                    break;
                }
                if(atomicReference0.get() != iI0) {
                    break;
                }
            }
        }
        vH0.e = null;
    }

    public static final void k(eI eI0, VH vH0, ZH zH0, Rk rk0, Yt yt0) {
        az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
        d4 d40 = new d4(vH0.d, vH0.t, az0, 16);
        eI0.a.d = true;
        eI0.a.g = zH0;
        eI0.a.h = rk0;
        eI0.a.e = d40;
        eI0.a.f = vH0.u;
        eI0.a.a(fI.z);
        iI iI0 = new iI(eI0, eI0.a);
        eI0.b.set(iI0);
        az0.z = iI0;
        vH0.e = iI0;
        Wl.N(vH0, zH0, yt0);
    }

    public static S9 l(S9 s90) {
        lL lL0 = Lm.h;
        r1 r10 = r1.B;
        if(P9.a(s90.b, P9.a)) {
            Lz lz0 = (Lz)s90;
            lL lL1 = lz0.d;
            if(!Wl.u(lL1, lL0)) {
                float[] arr_f = lL0.a();
                float[] arr_f1 = Wl.H(Wl.q(((float[])r10.A), lL1.a(), arr_f), lz0.i);
                return new Lz(lz0.a, lz0.h, lL0, arr_f1, lz0.k, lz0.n, lz0.e, lz0.f, lz0.g, -1);
            }
        }
        return s90;
    }

    public static boolean m(mM mM0, mM mM1) {
        zy[] arr_zy = (zy[])mM0.C.clone();
        zy[] arr_zy1 = (zy[])mM1.C.clone();
        if(arr_zy.length != arr_zy1.length) {
            return false;
        }
        int v = arr_zy[0].i() == null || arr_zy1[0].i() == null ? 0 : !arr_zy[0].i().z.n(arr_zy1[0].i().z);
    alab1:
        for(int v1 = 0; v1 != arr_zy.length; ++v1) {
            zy zy0 = arr_zy[v1];
            if(v == 0) {
                for(int v3 = 0; true; ++v3) {
                    if(v3 == arr_zy1.length) {
                        return false;
                    }
                    zy zy2 = arr_zy1[v3];
                    if(zy2 != null && Wl.O(zy0, zy2)) {
                        arr_zy1[v3] = null;
                        break;
                    }
                }
            }
            else {
                int v2 = arr_zy1.length - 1;
                while(v2 >= 0) {
                    zy zy1 = arr_zy1[v2];
                    if(zy1 != null && Wl.O(zy0, zy1)) {
                        arr_zy1[v2] = null;
                        continue alab1;
                    }
                    --v2;
                }
                return false;
            }
        }
        return true;
    }

    public static final boolean n(Object object0, Object object1) {
        return object0.getClass() == object1.getClass();
    }

    public static final int o(int[] arr_v, int v, int v1) {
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

    public static final boolean p(Object object0) {
        if(object0 instanceof lE) {
            if(((lE)object0).b() != B1.Y && ((lE)object0).b() != B1.j0 && ((lE)object0).b() != B1.c0) {
                return false;
            }
            Object object1 = ((lE)object0).getValue();
            return object1 == null ? true : Wl.p(object1);
        }
        if(object0 instanceof hj && object0 instanceof Serializable) {
            return false;
        }
        Class[] arr_class = Wl.d;
        for(int v = 0; v < 7; ++v) {
            if(arr_class[v].isInstance(object0)) {
                return true;
            }
        }
        return false;
    }

    public static final float[] q(float[] arr_f, float[] arr_f1, float[] arr_f2) {
        Wl.J(arr_f, arr_f1);
        Wl.J(arr_f, arr_f2);
        float[] arr_f3 = {arr_f2[0] / arr_f1[0], arr_f2[1] / arr_f1[1], arr_f2[2] / arr_f1[2]};
        return Wl.H(Wl.F(arr_f), Wl.I(arr_f3, arr_f));
    }

    public static final js r(js js0, cD cD0) {
        return androidx.compose.ui.graphics.a.a(js0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, cD0, true, 0x1E7FF);
    }

    public static final js s(js js0) {
        return androidx.compose.ui.graphics.a.a(js0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 0x1EFFF);
    }

    public static byte[] t(byte[] arr_b) {
        return arr_b == null ? null : ((byte[])arr_b.clone());
    }

    public static final boolean u(lL lL0, lL lL1) {
        return lL0 == lL1 ? true : Math.abs(lL0.a - lL1.a) < 0.001f && Math.abs(lL0.b - lL1.b) < 0.001f;
    }

    public static final js v(js js0, ej ej0) {
        return js0.d(new Wa(ej0));
    }

    public static Handler w(Looper looper0) {
        if(Build.VERSION.SDK_INT >= 28) {
            return Nj.a(looper0);
        }
        try {
            return (Handler)Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper0, 0, Boolean.TRUE);
        }
        catch(IllegalAccessException | InstantiationException | NoSuchMethodException illegalAccessException0) {
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", illegalAccessException0);
            return new Handler(looper0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(throwable0 instanceof RuntimeException) {
                throw (RuntimeException)throwable0;
            }
            if(!(throwable0 instanceof Error)) {
                throw new RuntimeException(throwable0);
            }
            throw (Error)throwable0;
        }
    }

    public static final KA x(Ks ks0) {
        LinkedHashMap linkedHashMap0 = (LinkedHashMap)ks0.A;
        VA vA0 = (VA)linkedHashMap0.get(Wl.h);
        if(vA0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        eL eL0 = (eL)linkedHashMap0.get(Wl.i);
        if(eL0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle0 = (Bundle)linkedHashMap0.get(Wl.j);
        String s = (String)linkedHashMap0.get(B1.n0);
        if(s == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        TA tA0 = vA0.a().b();
        PA pA0 = tA0 instanceof PA ? ((PA)tA0) : null;
        if(pA0 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call");
        }
        QA qA0 = Wl.B(eL0);
        KA kA0 = (KA)qA0.d.get(s);
        if(kA0 == null) {
            pA0.b();
            Bundle bundle1 = pA0.c == null ? null : pA0.c.getBundle(s);
            Bundle bundle2 = pA0.c;
            if(bundle2 != null) {
                bundle2.remove(s);
            }
            if(pA0.c != null && pA0.c.isEmpty()) {
                pA0.c = null;
            }
            kA0 = Ik.m(bundle1, bundle0);
            qA0.d.put(s, kA0);
        }
        return kA0;
    }

    public static final Object y(long v, Qb qb0) {
        PJ pJ0 = PJ.a;
        if(Long.compare(v, 0L) <= 0) {
            return pJ0;
        }
        U7 u70 = new U7(1, Lk.E0(qb0));
        u70.r();
        if(v < 0x7FFFFFFFFFFFFFFFL) {
            vc vc0 = u70.D.c(B1.N);
            ie ie0 = vc0 instanceof ie ? ((ie)vc0) : null;
            if(ie0 == null) {
                ie0 = Nd.a;
            }
            ie0.f(v, u70);
        }
        Object object0 = u70.q();
        return object0 == Fc.z ? object0 : pJ0;
    }

    public static final Object z(Th th0, Tx tx0, boolean z, Qb qb0) {
        CancellationException cancellationException0;
        Fc fc0;
        Object object0;
        Uh uh0;
        if(qb0 instanceof Uh) {
            uh0 = (Uh)qb0;
            int v = uh0.H;
            if((v & 0x80000000) == 0) {
                uh0 = new Uh(qb0);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                uh0.H = v ^ 0x80000000;
            }
        }
        else {
            uh0 = new Uh(qb0);  // initializer: LQb;-><init>(LPb;)V
        }
        try {
            object0 = uh0.G;
            fc0 = Fc.z;
            cancellationException0 = null;
            switch(uh0.H) {
                case 0: {
                    goto label_14;
                }
                case 1: {
                    goto label_17;
                }
                case 2: {
                    goto label_23;
                }
            }
        }
        catch(Throwable throwable0) {
            goto label_51;
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_14:
        Lk.M0(object0);
        try {
            n7 n70 = tx0.iterator();
            goto label_30;
        label_17:
            z = uh0.F;
            n7 n71 = uh0.E;
            tx0 = uh0.D;
            Th th1 = uh0.C;
            Lk.M0(object0);
            goto label_41;
        label_23:
            z = uh0.F;
            n71 = uh0.E;
            tx0 = uh0.D;
            th1 = uh0.C;
            Lk.M0(object0);
            while(true) {
                n70 = n71;
                th0 = th1;
            label_30:
                uh0.C = th0;
                uh0.D = tx0;
                uh0.E = n70;
                uh0.F = z;
                uh0.H = 1;
                Object object1 = n70.b(uh0);
                if(object1 == fc0) {
                    return fc0;
                }
                th1 = th0;
                n71 = n70;
                object0 = object1;
            label_41:
                if(!((Boolean)object0).booleanValue()) {
                    goto label_60;
                }
                Object object2 = n71.c();
                uh0.C = th1;
                uh0.D = tx0;
                uh0.E = n71;
                uh0.F = z;
                uh0.H = 2;
                if(th1.a(object2, uh0) == fc0) {
                    break;
                }
            }
            return fc0;
        }
        catch(Throwable throwable0) {
        label_51:
            if(z) {
                if(throwable0 instanceof CancellationException) {
                    cancellationException0 = (CancellationException)throwable0;
                }
                if(cancellationException0 == null) {
                    cancellationException0 = new CancellationException("Channel was consumed, consumer had failed");
                    cancellationException0.initCause(throwable0);
                }
                tx0.a(cancellationException0);
            }
            throw throwable0;
        }
    label_60:
        if(z) {
            tx0.a(null);
        }
        return PJ.a;
    }
}

