import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.text.EmojiConsistency;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan.VerbatimBuilder;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import androidx.compose.ui.node.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

public abstract class Pr {
    public static final i4 a;
    public static final Object[] b;
    public static final qy c;
    public static final qy d;
    public static final qy e;
    public static final qy f;
    public static final qy g;
    public static final qy h;
    public static final qy i;
    public static final te j;
    public static final qy k;
    public static final qy l;
    public static final qy m;
    public static final Object n;
    public static final Qm o;
    public static final Object p;
    public static final z3 q;
    public static Method r;
    public static Method s;
    public static boolean t;
    public static Ok u;
    public static Ok v;

    static {
        Pr.a = new i4();  // initializer: Ljava/lang/Object;-><init>()V
        Pr.b = new Object[0];
        Pr.c = new qy("list-item-type");
        Pr.d = new qy("bullet-list-item-level");
        Pr.e = new qy("ordered-list-item-number");
        Pr.f = new qy("heading-level");
        Pr.g = new qy("link-destination");
        Pr.h = new qy("paragraph-is-in-tight-list");
        Pr.i = new qy("code-block-info");
        Pr.j = new te(1.0f, 1.0f);
        Pr.k = new qy("image-destination");
        Pr.l = new qy("image-replacement-text-is-link");
        Pr.m = new qy("image-size");
        Pr.n = new Object();
        Pr.o = new Qm(21);
        Pr.p = new Object();
        Pr.q = new z3(0x3F0);
    }

    public static final long A(long v, float f) {
        return Lm.b(Math.max(0.0f, tc.b(v) - f), Math.max(0.0f, tc.c(v) - f));
    }

    public static final SpannableString B(R4 r40, ue ue0, DE dE0) {
        ArrayList arrayList0;
        int v7;
        String s = r40.a;
        SpannableString spannableString0 = new SpannableString(s);
        List list0 = r40.b;
        if(list0 != null) {
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                Q4 q40 = (Q4)list0.get(v2);
                IE iE0 = (IE)q40.a;
                long v3 = iE0.a.a();
                bI bI0 = iE0.a;
                if(!M9.d(v3, bI0.a())) {
                    bI0 = v3 == M9.h ? aI.a : new aa(v3);
                }
                long v4 = bI0.a();
                int v5 = q40.b;
                Ik.V(spannableString0, v4, v5, q40.c);
                int v6 = q40.c;
                Ik.W(spannableString0, iE0.b, ue0, v5, q40.c);
                Vi vi0 = iE0.c;
                Ti ti0 = iE0.d;
                if(vi0 != null || ti0 != null) {
                    if(vi0 == null) {
                        vi0 = Vi.B;
                    }
                    v7 = v6;
                    spannableString0.setSpan(new StyleSpan(Lm.H(vi0, (ti0 == null ? 0 : ti0.a))), v5, v7, 33);
                }
                else {
                    v7 = v6;
                }
                iH iH0 = iE0.m;
                if(iH0 != null) {
                    int v8 = iH0.a;
                    if((v8 | 1) == v8) {
                        spannableString0.setSpan(new UnderlineSpan(), v5, v7, 33);
                    }
                    if((v8 | 2) == v8) {
                        spannableString0.setSpan(new StrikethroughSpan(), v5, v7, 33);
                    }
                }
                cI cI0 = iE0.j;
                if(cI0 != null) {
                    spannableString0.setSpan(new ScaleXSpan(cI0.a), v5, v7, 33);
                }
                Ip ip0 = iE0.k;
                if(ip0 != null) {
                    spannableString0.setSpan(Jp.a.a(ip0), v5, v7, 33);
                }
                long v9 = iE0.l;
                if(v9 != M9.h) {
                    spannableString0.setSpan(new BackgroundColorSpan(Fd.M(v9)), v5, v7, 33);
                }
            }
        }
        int v10 = s.length();
        Jg jg0 = Jg.z;
        List list1 = r40.d;
        if(list1 == null) {
            arrayList0 = jg0;
        }
        else {
            arrayList0 = new ArrayList(list1.size());
            int v11 = list1.size();
            for(int v12 = 0; v12 < v11; ++v12) {
                Object object0 = list1.get(v12);
                Q4 q41 = (Q4)object0;
                if(q41.a instanceof wK && S4.c(0, v10, q41.b, q41.c)) {
                    arrayList0.add(object0);
                }
            }
        }
        int v13 = arrayList0.size();
        for(int v14 = 0; v14 < v13; ++v14) {
            Q4 q42 = (Q4)arrayList0.get(v14);
            wK wK0 = (wK)q42.a;
            if(!(wK0 instanceof wK)) {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
            wK0.getClass();
            spannableString0.setSpan(new TtsSpan.VerbatimBuilder(null).build(), q42.b, q42.c, 33);
        }
        int v15 = s.length();
        if(list1 != null) {
            jg0 = new ArrayList(list1.size());
            int v16 = list1.size();
            for(int v17 = 0; v17 < v16; ++v17) {
                Object object1 = list1.get(v17);
                Q4 q43 = (Q4)object1;
                if(q43.a instanceof ZJ && S4.c(0, v15, q43.b, q43.c)) {
                    ((ArrayList)jg0).add(object1);
                }
            }
        }
        int v18 = jg0.size();
        for(int v = 0; v < v18; ++v) {
            Q4 q44 = (Q4)jg0.get(v);
            ZJ zJ0 = (ZJ)q44.a;
            WeakHashMap weakHashMap0 = (WeakHashMap)dE0.b;
            URLSpan uRLSpan0 = weakHashMap0.get(zJ0);
            if(uRLSpan0 == null) {
                zJ0.getClass();
                uRLSpan0 = new URLSpan(null);
                weakHashMap0.put(zJ0, uRLSpan0);
            }
            spannableString0.setSpan(uRLSpan0, q44.b, q44.c, 33);
        }
        return spannableString0;
    }

    public static final Object[] C(Collection collection0) {
        int v = collection0.size();
        Object[] arr_object = Pr.b;
        if(v != 0) {
            Iterator iterator0 = collection0.iterator();
            if(iterator0.hasNext()) {
                arr_object = new Object[v];
                for(int v1 = 0; true; ++v1) {
                    Object object0 = iterator0.next();
                    arr_object[v1] = object0;
                    if(v1 + 1 >= arr_object.length) {
                        if(!iterator0.hasNext()) {
                            break;
                        }
                        int v2 = (v1 + 1) * 3 + 1 >>> 1;
                        if(v2 <= v1 + 1 && v1 + 1 >= 0x7FFFFFFD) {
                            throw new OutOfMemoryError();
                        }
                        arr_object = Arrays.copyOf(arr_object, v2);
                    }
                    else if(!iterator0.hasNext()) {
                        return Arrays.copyOf(arr_object, v1 + 1);
                    }
                }
            }
        }
        return arr_object;
    }

    public static final Object[] D(Collection collection0, Object[] arr_object) {
        arr_object.getClass();
        int v = collection0.size();
        if(v == 0) {
            if(arr_object.length <= 0) {
                return arr_object;
            }
            arr_object[0] = null;
            return arr_object;
        }
        Iterator iterator0 = collection0.iterator();
        if(!iterator0.hasNext()) {
            if(arr_object.length > 0) {
                arr_object[0] = null;
                return arr_object;
            }
            return arr_object;
        }
        Object[] arr_object1 = v > arr_object.length ? ((Object[])Array.newInstance(arr_object.getClass().getComponentType(), v)) : arr_object;
        for(int v1 = 0; true; ++v1) {
            Object object0 = iterator0.next();
            arr_object1[v1] = object0;
            if(v1 + 1 >= arr_object1.length) {
                if(!iterator0.hasNext()) {
                    return arr_object1;
                }
                int v2 = (v1 + 1) * 3 + 1 >>> 1;
                if(v2 <= v1 + 1 && v1 + 1 >= 0x7FFFFFFD) {
                    throw new OutOfMemoryError();
                }
                arr_object1 = Arrays.copyOf(arr_object1, v2);
            }
            else if(!iterator0.hasNext()) {
                if(arr_object1 == arr_object) {
                    arr_object[v1 + 1] = null;
                    return arr_object;
                }
                return Arrays.copyOf(arr_object1, v1 + 1);
            }
        }
    }

    public static final Bitmap.Config E(int v) {
        if(Ik.n(v, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if(Ik.n(v, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if(Ik.n(v, 2)) {
            return Bitmap.Config.RGB_565;
        }
        int v1 = Build.VERSION.SDK_INT;
        if(v1 >= 26 && Ik.n(v, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return v1 < 26 || !Ik.n(v, 4) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
    }

    public static final String F(float f) {
        int v = (int)(f * 10.0f);
        return String.valueOf(((float)(f * 10.0f - ((float)v) >= 0.5f ? v + 1 : ((int)(f * 10.0f)))) / 10.0f);
    }

    public static void G(Context context0, Executor executor0, Wx wx0, boolean z) {
        ye ye1;
        IOException iOException3;
        Ae[] arr_ae;
        FileInputStream fileInputStream0;
        byte[] arr_b1;
        boolean z2;
        boolean z1;
        PackageInfo packageInfo0;
        Context context1 = context0.getApplicationContext();
        ApplicationInfo applicationInfo0 = context1.getApplicationInfo();
        AssetManager assetManager0 = context1.getAssets();
        String s = new File(applicationInfo0.sourceDir).getName();
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            packageInfo0 = packageManager0.getPackageInfo("io.github.mhmrdd.libxposed.ps.passit", 0);
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            wx0.a(7, packageManager$NameNotFoundException0);
            ey.c(context0, false);
            return;
        }
        File file0 = context0.getFilesDir();
        if(!z) {
            File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
            if(file1.exists()) {
                try(DataInputStream dataInputStream0 = new DataInputStream(new FileInputStream(file1))) {
                    if(dataInputStream0.readLong() == packageInfo0.lastUpdateTime) {
                        z1 = true;
                    }
                    else {
                        goto label_26;
                    }
                    goto label_27;
                }
                catch(IOException unused_ex) {
                    z1 = false;
                    goto label_29;
                }
                z1 = true;
                goto label_27;
            label_26:
                z1 = false;
            label_27:
                if(z1) {
                    wx0.a(2, null);
                }
            }
            else {
                z1 = false;
            }
        label_29:
            if(z1) {
                context0.getPackageName();
                ey.c(context0, false);
                return;
            }
        }
        context0.getPackageName();
        int v = Build.VERSION.SDK_INT;
        File file2 = new File(new File("/data/misc/profiles/cur/0", "io.github.mhmrdd.libxposed.ps.passit"), "primary.prof");
        ye ye0 = new ye(assetManager0, executor0, wx0, s, file2);
        byte[] arr_b = ye0.c;
        if(arr_b == null) {
            ye0.b(3, v);
            z2 = false;
        }
        else if(file2.canWrite()) {
            try {
                ye0.f = true;
                arr_b1 = qJ.B;
                fileInputStream0 = ye0.a(assetManager0, "dexopt/baseline.prof");
                goto label_56;
            }
            catch(FileNotFoundException fileNotFoundException0) {
                wx0.a(6, fileNotFoundException0);
            }
            catch(IOException iOException0) {
                wx0.a(7, iOException0);
            }
            fileInputStream0 = null;
        label_56:
            if(fileInputStream0 != null) {
                try {
                    try {
                        if(!Arrays.equals(arr_b1, qJ.V(fileInputStream0, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        arr_ae = qJ.b0(fileInputStream0, qJ.V(fileInputStream0, 4), ye0.e);
                        goto label_83;
                    }
                    catch(IOException iOException1) {
                    }
                    catch(IllegalStateException illegalStateException0) {
                        goto label_69;
                    }
                    wx0.a(7, iOException1);
                }
                catch(Throwable throwable0) {
                    goto label_78;
                }
                try {
                    fileInputStream0.close();
                }
                catch(IOException iOException2) {
                    iOException3 = iOException2;
                    wx0.a(7, iOException3);
                }
                arr_ae = null;
                goto label_87;
                try {
                label_69:
                    wx0.a(8, illegalStateException0);
                }
                catch(Throwable throwable0) {
                    goto label_78;
                }
                try {
                    fileInputStream0.close();
                    arr_ae = null;
                    goto label_87;
                }
                catch(IOException iOException4) {
                    iOException3 = iOException4;
                }
                wx0.a(7, iOException3);
                arr_ae = null;
                goto label_87;
                try {
                label_78:
                    fileInputStream0.close();
                }
                catch(IOException iOException5) {
                    wx0.a(7, iOException5);
                }
                throw throwable0;
                try {
                label_83:
                    fileInputStream0.close();
                }
                catch(IOException iOException6) {
                    wx0.a(7, iOException6);
                }
            label_87:
                ye0.g = arr_ae;
            }
            Ae[] arr_ae1 = ye0.g;
            if(arr_ae1 != null && (Build.VERSION.SDK_INT <= 33 && (Build.VERSION.SDK_INT == 24 || Build.VERSION.SDK_INT == 25 || (Build.VERSION.SDK_INT == 0x1F || Build.VERSION.SDK_INT == 0x20 || Build.VERSION.SDK_INT == 33)))) {
                try(FileInputStream fileInputStream1 = ye0.a(assetManager0, "dexopt/baseline.profm")) {
                    if(fileInputStream1 == null) {
                        goto label_111;
                    }
                    else {
                        byte[] arr_b2 = qJ.V(fileInputStream1, 4);
                        if(!Arrays.equals(qJ.C, arr_b2)) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        ye0.g = qJ.Y(fileInputStream1, qJ.V(fileInputStream1, 4), arr_b, arr_ae1);
                        ye1 = ye0;
                    }
                    goto label_112;
                }
                catch(FileNotFoundException fileNotFoundException1) {
                    wx0.a(9, fileNotFoundException1);
                }
                catch(IOException iOException7) {
                    wx0.a(7, iOException7);
                }
                catch(IllegalStateException illegalStateException1) {
                    ye0.g = null;
                    wx0.a(8, illegalStateException1);
                }
            label_111:
                ye1 = null;
            label_112:
                if(ye1 != null) {
                    ye0 = ye1;
                }
            }
            Wx wx1 = ye0.b;
            Ae[] arr_ae2 = ye0.g;
            if(arr_ae2 != null) {
                byte[] arr_b3 = ye0.c;
                if(arr_b3 != null) {
                    if(!ye0.f) {
                        throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
                    }
                    try(ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream()) {
                        byteArrayOutputStream0.write(arr_b1);
                        byteArrayOutputStream0.write(arr_b3);
                        if(qJ.t0(byteArrayOutputStream0, arr_b3, arr_ae2)) {
                            ye0.h = byteArrayOutputStream0.toByteArray();
                            goto label_138;
                        }
                        else {
                            wx1.a(5, null);
                            ye0.g = null;
                        }
                        goto label_141;
                    }
                    catch(IOException iOException8) {
                        wx1.a(7, iOException8);
                    }
                    catch(IllegalStateException illegalStateException2) {
                        wx1.a(8, illegalStateException2);
                    }
                label_138:
                    ye0.g = null;
                }
            }
        label_141:
            byte[] arr_b4 = ye0.h;
            if(arr_b4 == null) {
                z2 = false;
            }
            else {
                if(ye0.f) {
                    try {
                        try(ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b4); FileOutputStream fileOutputStream0 = new FileOutputStream(ye0.d)) {
                            byte[] arr_b5 = new byte[0x200];
                            int v1;
                            while((v1 = byteArrayInputStream0.read(arr_b5)) > 0) {
                                fileOutputStream0.write(arr_b5, 0, v1);
                            }
                            ye0.b(1, null);
                            ye0.h = null;
                            ye0.g = null;
                            z2 = true;
                            goto label_183;
                        }
                        catch(FileNotFoundException fileNotFoundException2) {
                            ye0.b(6, fileNotFoundException2);
                        }
                        catch(IOException iOException9) {
                            ye0.b(7, iOException9);
                        }
                        ye0.h = null;
                        ye0.g = null;
                        z2 = false;
                        goto label_183;
                    }
                    catch(Throwable throwable1) {
                        ye0.h = null;
                        ye0.g = null;
                        throw throwable1;
                    }
                }
                throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
            }
        label_183:
            if(z2) {
                Pr.u(packageInfo0, file0);
            }
        }
        else {
            ye0.b(4, null);
            z2 = false;
        }
        ey.c(context0, z2 && z);
    }

    public static final void a(bj bj0, js js0, bj bj1, cb cb0, int v) {
        cb0.W(0x95ADE287);
        int v1 = (v & 14) == 0 ? (cb0.h(bj0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.f(js0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (cb0.h(bj1) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !cb0.D()) {
            Pr.b(bj0, js0, null, g2.L, bj1, cb0, v1 & 14 | 0xC00 | v1 & 0x70 | v1 << 6 & 0xE000);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(bj0, js0, bj1, v, 2);
        }
    }

    public static final void b(bj bj0, js js0, bj bj1, bj bj2, bj bj3, cb cb0, int v) {
        bj bj4;
        cb0.W(-180024211);
        int v1 = (v & 14) == 0 ? (cb0.h(bj0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (cb0.f(js0) ? 0x20 : 16);
        }
        int v2 = (v & 0x1C00) == 0 ? v1 | 0x180 | (cb0.h(bj2) ? 0x800 : 0x400) : v1 | 0x180;
        if((0xE000 & v) == 0) {
            v2 |= (cb0.h(bj3) ? 0x4000 : 0x2000);
        }
        if((v2 & 0xB6DB) != 9362 || !cb0.D()) {
            int v3 = cb0.P;
            js js1 = Wl.G(cb0, js0);
            Object object0 = cb0.k(mb.e);
            Object object1 = cb0.k(mb.k);
            xw xw0 = cb0.n();
            Object object2 = cb0.k(P2.d);
            Object object3 = cb0.k(P2.e);
            cb0.V(-88752490);
            cb0.V(2030558801);
            int v4 = cb0.P;
            k4 k40 = new k4(((Context)cb0.k(P2.b)), bj0, Fd.I(cb0), ((HA)cb0.k(JA.a)), v4, ((View)cb0.k(P2.f)));
            cb0.r(false);
            cb0.V(0x7076B8D0);
            cb0.R(0x7D, 1, null, null);
            cb0.q = true;
            if(cb0.O) {
                cb0.m(new K(6, k40));
            }
            else {
                cb0.k0();
            }
            Ta.i.getClass();
            pl.L(cb0, Sa.d, xw0);
            pl.L(cb0, D2.E, js1);
            pl.L(cb0, D2.F, ((se)object0));
            pl.L(cb0, D2.G, ((dp)object2));
            pl.L(cb0, D2.H, ((VA)object3));
            pl.L(cb0, D2.I, ((jn)object1));
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v3)) {
                C4.q(v3, cb0, v3, d20);
            }
            pl.L(cb0, D2.C, bj3);
            pl.L(cb0, D2.D, bj2);
            cb0.r(true);
            cb0.r(false);
            cb0.r(false);
            bj4 = null;
        }
        else {
            cb0.Q();
            bj4 = bj1;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new u4(bj0, js0, bj4, bj2, bj3, v, 2);
        }
    }

    public static final void c(String s, bj bj0, js js0, boolean z, boolean z1, yI yI0, Vm vm0, Um um0, boolean z2, int v, int v1, Y9 y90, bj bj1, Ns ns0, j7 j70, ej ej0, cb cb0, int v2, int v3) {
        bj bj2;
        bj bj3;
        cb0.W(0x3857730F);
        int v4 = (v2 & 14) == 0 ? (cb0.f(s) ? 4 : 2) | v2 : v2;
        int v5 = 16;
        if((v2 & 0x70) == 0) {
            v4 |= (cb0.h(bj0) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v4 |= (cb0.f(js0) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v2 & 0x1C00) == 0) {
            v4 |= (cb0.g(z) ? 0x800 : 0x400);
        }
        int v7 = 0x2000;
        if((v2 & 0xE000) == 0) {
            v4 |= (cb0.g(z1) ? 0x4000 : 0x2000);
        }
        int v8 = 0x10000;
        if((v2 & 0x70000) == 0) {
            v4 |= (cb0.f(yI0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x380000) == 0) {
            v4 |= (cb0.f(vm0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x1C00000) == 0) {
            v4 |= (cb0.f(um0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0xE000000) == 0) {
            v4 |= (cb0.g(z2) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x70000000) == 0) {
            v4 |= (cb0.d(v) ? 0x20000000 : 0x10000000);
        }
        int v9 = (v3 & 14) == 0 ? v3 | (cb0.d(v1) ? 4 : 2) : v3;
        if((v3 & 0x70) == 0) {
            if(cb0.f(y90)) {
                v5 = 0x20;
            }
            v9 |= v5;
        }
        int v10 = v9 | 0x180;
        if((v3 & 0x1C00) == 0) {
            if(cb0.f(ns0)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        if((v3 & 0xE000) == 0) {
            if(cb0.f(j70)) {
                v7 = 0x4000;
            }
            v10 |= v7;
        }
        if((v3 & 0x70000) == 0) {
            if(cb0.h(ej0)) {
                v8 = 0x20000;
            }
            v10 |= v8;
        }
        if((0x5B6DB6DB & v4) != 306783378 || (v10 & 0x5B6DB) != 74898 || !cb0.D()) {
            cb0.S();
            if((v2 & 1) == 0 || cb0.B()) {
                bj3 = g2.O;
            }
            else {
                cb0.Q();
                bj3 = bj1;
            }
            cb0.s();
            cb0.V(0xE2A708A4);
            Wv wv0 = cb0.L();
            h1 h10 = Xa.a;
            B1 b10 = B1.j0;
            if(wv0 == h10) {
                wv0 = ol.G(new ZH(s, 0L, 6), b10);
                cb0.h0(wv0);
            }
            cb0.r(false);
            ZH zH0 = (ZH)wv0.getValue();
            ZH zH1 = new ZH(new R4(s, null, 6), zH0.b, zH0.c);
            cb0.V(0xD545EE1);
            boolean z3 = cb0.f(zH1);
            boolean z4 = cb0.f(wv0);
            j2 j20 = cb0.L();
            if(z3 || z4 || j20 == h10) {
                j20 = new j2(zH1, 3, wv0);
                cb0.h0(j20);
            }
            cb0.r(false);
            qJ.i(j20, cb0);
            cb0.V(0x44FAF204);
            boolean z5 = cb0.f(s);
            Wv wv1 = cb0.L();
            if(z5 || wv1 == h10) {
                wv1 = ol.G(s, b10);
                cb0.h0(wv1);
            }
            cb0.r(false);
            Rk rk0 = new Rk(z2, vm0.a, vm0.b, vm0.c, vm0.d);
            cb0.V(0xD546170);
            boolean z6 = cb0.f(wv0);
            boolean z7 = cb0.f(wv1);
            boolean z8 = cb0.h(bj0);
            d4 d40 = cb0.L();
            if((z6 | z7 | z8) != 0 || d40 == h10) {
                d40 = new d4(bj0, wv0, wv1, 1);
                cb0.h0(d40);
            }
            cb0.r(false);
            Wl.b(zH1, d40, js0, yI0, y90, bj3, ns0, j70, !z2, (z2 ? 1 : v), (z2 ? 1 : v1), rk0, um0, z, z1, ej0, cb0, v4 & 0x380 | v4 >> 6 & 0x1C00 | v10 << 9 & 0xE000 | v10 << 9 & 0x70000 | v10 << 9 & 0x380000 | v10 << 9 & 0x1C00000, v4 & 0xE000 | (v4 >> 15 & 0x380 | v4 & 0x1C00) | v10 & 0x70000);
            bj2 = bj3;
        }
        else {
            cb0.Q();
            bj2 = bj1;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new h6(s, bj0, js0, z, z1, yI0, vm0, um0, z2, v, v1, y90, bj2, ns0, j70, ej0, v2, v3);
        }
    }

    public static final long d(float f, boolean z) [...] // Potential decryptor

    public static final void e(View view0, a a0) {
        long v = pl.K(((vl)a0.V.c));
        int v1 = Pr.z(Wt.d(v));
        int v2 = Pr.z(Wt.e(v));
        view0.layout(v1, v2, view0.getMeasuredWidth() + v1, view0.getMeasuredHeight() + v2);
    }

    public static final UK f(a a0) {
        h4 h40 = a0.I;
        if(h40 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return (UK)h40;
    }

    public static final void g(int v, int v1) {
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index (" + v + ") is out of bound of [0, " + v1 + ')');
        }
    }

    public abstract int h(int arg1, jn arg2);

    public abstract boolean i(u0 arg1, q0 arg2);

    public abstract boolean j(u0 arg1, Object arg2, Object arg3);

    public abstract boolean k(u0 arg1, t0 arg2, t0 arg3);

    public static final void l(Closeable closeable0, Throwable throwable0) {
        if(closeable0 != null) {
            if(throwable0 == null) {
                closeable0.close();
                return;
            }
            try {
                closeable0.close();
            }
            catch(Throwable throwable1) {
                Fd.k(throwable0, throwable1);
            }
        }
    }

    public static final Ws m(Ns ns0, cb cb0, int v) {
        cb0.V(0x94620530);
        cb0.V(0xE2A708A4);
        Wv wv0 = cb0.L();
        h1 h10 = Xa.a;
        if(wv0 == h10) {
            wv0 = ol.G(Boolean.FALSE, B1.j0);
            cb0.h0(wv0);
        }
        cb0.r(false);
        cb0.V(0xABACAEBC);
        boolean z = cb0.f(ns0);
        boolean z1 = cb0.f(wv0);
        ki ki0 = cb0.L();
        if(z || z1 || ki0 == h10) {
            ki0 = new ki(ns0, wv0, null);
            cb0.h0(ki0);
        }
        cb0.r(false);
        qJ.f(cb0, ki0, ns0);
        cb0.r(false);
        return wv0;
    }

    public static int n(Comparable comparable0, Comparable comparable1) {
        if(comparable0 == comparable1) {
            return 0;
        }
        return comparable0 == null ? -1 : comparable0.compareTo(comparable1);
    }

    public static final Object o(ib ib0, vy vy0) {
        if(!((is)ib0).z.L) {
            throw new IllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        ww ww0 = (ww)Lm.V(ib0).T;
        ww0.getClass();
        return CM.A(ww0, vy0);
    }

    public static void p(Canvas canvas0, boolean z) {
        int v = Build.VERSION.SDK_INT;
        if(v >= 29) {
            Z7.a.a(canvas0, z);
            return;
        }
        if(!Pr.t) {
            try {
                Class class0 = Canvas.class;
                if(v == 28) {
                    Class class1 = new Class[0].getClass();
                    Method method0 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, class1);
                    Pr.r = (Method)method0.invoke(class0, "insertReorderBarrier");
                    Pr.s = (Method)method0.invoke(class0, "insertInorderBarrier");
                }
                else {
                    Pr.r = class0.getDeclaredMethod("insertReorderBarrier", null);
                    Pr.s = class0.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method1 = Pr.r;
                if(method1 != null) {
                    method1.setAccessible(true);
                }
                Method method2 = Pr.s;
                if(method2 != null) {
                    method2.setAccessible(true);
                }
            }
            catch(IllegalAccessException | InvocationTargetException | NoSuchMethodException unused_ex) {
            }
            Pr.t = true;
        }
        try {
            if(z) {
                Method method3 = Pr.r;
                if(method3 != null) {
                    method3.invoke(canvas0, null);
                }
            }
            if(!z) {
                Method method4 = Pr.s;
                if(method4 != null) {
                    method4.invoke(canvas0, null);
                }
            }
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
        }
    }

    public static final Ok q() {
        Ok ok0 = Pr.u;
        if(ok0 != null) {
            return ok0;
        }
        Nk nk0 = new Nk("Filled.CheckCircle");
        GE gE0 = new GE(M9.b);
        aw aw0 = new aw(0);
        aw0.g(12.0f, 2.0f);
        aw0.b(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        aw0.i(4.48f, 10.0f, 10.0f, 10.0f);
        aw0.i(10.0f, -4.48f, 10.0f, -10.0f);
        aw0.h(17.52f, 2.0f, 12.0f, 2.0f);
        aw0.a();
        aw0.g(10.0f, 17.0f);
        aw0.f(-5.0f, -5.0f);
        aw0.f(1.41f, -1.41f);
        aw0.e(10.0f, 14.17f);
        aw0.f(7.59f, -7.59f);
        aw0.e(19.0f, 8.0f);
        aw0.f(-9.0f, 9.0f);
        aw0.a();
        Nk.a(nk0, aw0.a, gE0);
        Ok ok1 = nk0.b();
        Pr.u = ok1;
        return ok1;
    }

    public static Set r() {
        Set set0 = EmojiConsistency.getEmojiConsistencySet();
        if(set0 == null) {
            return Collections.emptySet();
        }
        for(Object object0: set0) {
            if(!(object0 instanceof int[])) {
                return Collections.emptySet();
            }
            if(false) {
                break;
            }
        }
        return set0;
    }

    public static final void s(Kf kf0) {
        if(((is)kf0).z.L) {
            Lm.U(kf0, 1).M0();
        }
    }

    public static final boolean t(int v) {
        return v == 1 || v == 2;
    }

    public static void u(PackageInfo packageInfo0, File file0) {
        File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        try(DataOutputStream dataOutputStream0 = new DataOutputStream(new FileOutputStream(file1))) {
            dataOutputStream0.writeLong(packageInfo0.lastUpdateTime);
        }
        catch(IOException unused_ex) {
        }
    }

    public static xc v(xc xc0, xc xc1) {
        return xc1 == Hg.z ? xc0 : ((xc)xc1.p(xc0, new da(1)));
    }

    public abstract void w(t0 arg1, t0 arg2);

    public abstract void x(t0 arg1, Thread arg2);

    public static final void y(U7 u70, Pb pb0, boolean z) {
        Object object0 = U7.F.get(u70);
        Throwable throwable0 = u70.d(object0);
        Dz dz0 = throwable0 == null ? u70.e(object0) : new Dz(throwable0);
        if(z) {
            He he0 = (He)pb0;
            xc xc0 = he0.D.i();
            Object object1 = qJ.y0(xc0, he0.F);
            LJ lJ0 = object1 == qJ.E ? null : CM.D(he0.D, xc0, object1);
            try {
                he0.D.l(dz0);
            }
            catch(Throwable throwable1) {
                if(lJ0 == null || lJ0.e0()) {
                    qJ.i0(xc0, object1);
                }
                throw throwable1;
            }
            if(lJ0 == null || lJ0.e0()) {
                qJ.i0(xc0, object1);
            }
        }
        else {
            pb0.l(dz0);
        }
    }

    public static int z(float f) {
        if(Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }
}

