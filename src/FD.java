import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.Hashtable;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.Vector;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class Fd {
    public static final Pb[] a;
    public static final h1 b;
    public static final yg c;
    public static final yg d;
    public static final yg e;
    public static final yg f;
    public static final yg g;
    public static final yg h;
    public static final Qm i;
    public static final yg j;
    public static final yg k;
    public static final lh l;
    public static Ok m;

    static {
        Fd.a = new Pb[0];
        Fd.b = new h1(8);
        Fd.c = new yg("CLOSED", 1);
        Fd.d = new yg("UNDEFINED", 1);
        Fd.e = new yg("REUSABLE_CLAIMED", 1);
        Fd.f = new yg("REMOVED_TASK", 1);
        Fd.g = new yg("CLOSED_EMPTY", 1);
        Fd.h = new yg("NO_OWNER", 1);
        Fd.i = new Qm(27);
        Fd.j = new yg("NONE", 1);
        Fd.k = new yg("PENDING", 1);
        Fd.l = new lh(0, 0);
    }

    public static final void A(xc xc0, Throwable throwable0) {
        Throwable throwable2;
        for(Object object0: Ac.a) {
            zc zc0 = (zc)object0;
            try {
                zc0.e(xc0, throwable0);
            }
            catch(Throwable throwable1) {
                if(throwable0 == throwable1) {
                    throwable2 = throwable0;
                }
                else {
                    throwable2 = new RuntimeException("Exception while trying to handle coroutine exception", throwable1);
                    Fd.k(throwable2, throwable0);
                }
                Thread thread0 = Thread.currentThread();
                thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable2);
            }
        }
        try {
            Fd.k(throwable0, new Be(xc0));
        }
        catch(Throwable unused_ex) {
        }
        Thread thread1 = Thread.currentThread();
        thread1.getUncaughtExceptionHandler().uncaughtException(thread1, throwable0);
    }

    public static final byte[] B(String s) {
        ArrayList arrayList0 = uF.Y(s);
        ArrayList arrayList1 = new ArrayList(H9.J(arrayList0));
        for(Object object0: arrayList0) {
            Lm.z(16);
            arrayList1.add(((byte)Integer.parseInt(((String)object0), 16)));
        }
        return F9.Z(arrayList1);
    }

    public static final int C(n5 n50, Object object0, int v) {
        int v2;
        int v1 = n50.B;
        if(v1 == 0) {
            return -1;
        }
        try {
            v2 = Lm.w(n50.z, v1, v);
        }
        catch(IndexOutOfBoundsException unused_ex) {
            throw new ConcurrentModificationException();
        }
        if(v2 < 0) {
            return v2;
        }
        if(Jk.j(object0, n50.A[v2])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && n50.z[v3] == v; ++v3) {
            if(Jk.j(object0, n50.A[v3])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && n50.z[v4] == v; --v4) {
            if(Jk.j(object0, n50.A[v4])) {
                return v4;
            }
        }
        return ~v3;
    }

    public static final long D(long v, long v1, float f) {
        long v2 = M9.b(v, Z9.t);
        long v3 = M9.b(v1, Z9.t);
        return M9.b(Fd.a(Jk.G(M9.i(v2), M9.i(v3), f), Jk.G(M9.h(v2), M9.h(v3), f), Jk.G(M9.f(v2), M9.f(v3), f), f * M9.e(v3) + (1.0f - f) * M9.e(v2), Z9.t), M9.g(v1));
    }

    public static final float E(long v) {
        S9 s90 = M9.g(v);
        if(!P9.a(s90.b, P9.a)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + P9.b(s90.b)).toString());
        }
        double f = (double)M9.i(v);
        double f1 = ((Lz)s90).p.a(f);
        double f2 = (double)M9.h(v);
        double f3 = ((Lz)s90).p.a(f2);
        double f4 = (double)M9.f(v);
        float f5 = (float)(((Lz)s90).p.a(f4) * 0.0722 + (f3 * 0.7152 + f1 * 0.2126));
        if(f5 <= 0.0f) {
            return 0.0f;
        }
        return f5 >= 1.0f ? 0.0f : f5;
    }

    public static final byte[] F(String s, String s1, v5 v50, boolean z, byte[] arr_b) {
        i8 i80;
        byte[] arr_b4;
        oD oD0;
        Signature signature0;
        A1 a10;
        byte[] arr_b3;
        int v16;
        nM nM3;
        PrivateKey privateKey0;
        KeyPair keyPair1;
        Object object1;
        rw rw0;
        String s2;
        KeyPair keyPair0;
        X509Certificate x509Certificate0 = (X509Certificate)CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(s.getBytes(Q8.a)));
        mM mM0 = mM.i(x509Certificate0.getSubjectX500Principal().getEncoded());
        if(s1 == null) {
            KeyPairGenerator keyPairGenerator0 = KeyPairGenerator.getInstance("EC");
            keyPairGenerator0.initialize(new ECGenParameterSpec("secp256r1"));
            keyPair0 = keyPairGenerator0.generateKeyPair();
        }
        else {
            wv wv0 = new wv(new StringReader(s1));
            do {
                s2 = wv0.readLine();
            }
            while(s2 != null && !s2.startsWith("-----BEGIN "));
            if(s2 == null) {
                rw0 = null;
            }
            else {
                String s3 = s2.substring(11);
                int v = s3.indexOf(45);
                if(v <= 0 || !s3.endsWith("-----") || s3.length() - v != 5) {
                    rw0 = null;
                }
                else {
                    String s4 = s3.substring(0, v);
                    StringBuffer stringBuffer0 = new StringBuffer();
                    ArrayList arrayList0 = new ArrayList();
                    String s5;
                    while((s5 = wv0.readLine()) != null) {
                        int v1 = s5.indexOf(58);
                        if(v1 >= 0) {
                            qw qw0 = new qw();  // initializer: Ljava/lang/Object;-><init>()V
                            qw0.a = s5.substring(0, v1);
                            qw0.b = s5.substring(v1 + 1).trim();
                            arrayList0.add(qw0);
                        }
                        else {
                            if(s5.indexOf("-----END " + s4) != -1) {
                                break;
                            }
                            stringBuffer0.append(s5.trim());
                        }
                    }
                    if(s5 == null) {
                        throw new IOException("-----END " + s4 + " not found");
                    }
                    String s6 = stringBuffer0.toString();
                    ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(s6.length() / 4 * 3);
                    try {
                        c6.a.a(s6, byteArrayOutputStream0);
                    }
                    catch(Exception exception0) {
                        throw new u("unable to decode base64 string: " + exception0.getMessage(), exception0, 1);
                    }
                    byte[] arr_b1 = byteArrayOutputStream0.toByteArray();
                    rw0 = new rw();  // initializer: Ljava/lang/Object;-><init>()V
                    rw0.a = s4;
                    rw0.b = Collections.unmodifiableList(arrayList0);
                    rw0.c = arr_b1;
                }
            }
            if(rw0 == null) {
                object1 = null;
            }
            else {
                String s7 = rw0.a;
                Object object0 = wv0.z.get(s7);
                if(object0 == null) {
                    throw new IOException("unrecognised object: " + s7);
                }
                object1 = ((sw)object0).a(rw0);
            }
            wv0.close();
            if(object1 instanceof tv) {
                lm lm0 = new lm();
                tv tv0 = (tv)object1;
                try {
                    KeyFactory keyFactory0 = lm0.a(tv0.b.A);
                    keyPair1 = new KeyPair(keyFactory0.generatePublic(new X509EncodedKeySpec(tv0.a.g())), keyFactory0.generatePrivate(new PKCS8EncodedKeySpec(tv0.b.g())));
                }
                catch(Exception exception1) {
                    throw new g8("unable to convert key pair: " + exception1.getMessage(), exception1, 1);
                }
                privateKey0 = keyPair1.getPrivate();
            }
            else if(object1 instanceof Nx) {
                lm lm1 = new lm();
                Nx nx0 = (Nx)object1;
                try {
                    privateKey0 = lm1.a(nx0.A).generatePrivate(new PKCS8EncodedKeySpec(nx0.g()));
                }
                catch(Exception exception2) {
                    throw new g8("unable to convert key pair: " + exception2.getMessage(), exception2, 1);
                }
            }
            else {
                throw new IllegalArgumentException("Unable to parse private key from PEM");
            }
            if(!Jk.j(privateKey0.getAlgorithm(), "EC") && !Jk.j(privateKey0.getAlgorithm(), "ECDSA")) {
                throw new IllegalArgumentException(("Private key must be an EC key, got: " + privateKey0.getAlgorithm()).toString());
            }
            keyPair0 = new KeyPair(x509Certificate0.getPublicKey(), privateKey0);
        }
        Date date0 = new Date();
        Calendar calendar0 = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        calendar0.clear();
        calendar0.set(0x800, 0, 1, 0, 0, 0);
        Date date1 = calendar0.getTime();
        BigInteger bigInteger0 = BigInteger.ONE;
        J5 j50 = mM.E;
        j50.getClass();
        nM nM0 = new nM("CN=Android Keystore Key", ',');
        G7 g70 = new G7(27, false);
        g70.B = new Vector();
        g70.A = j50;
        while(nM0.a()) {
            String s8 = nM0.b();
            if(s8.indexOf(43) > 0) {
                nM nM1 = new nM(s8, '+');
                nM nM2 = new nM(nM1.b(), '=');
                String s9 = nM2.b();
                if(!nM2.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                String s10 = nM2.b();
                r r0 = j50.U(s9.trim());
                if(nM1.a()) {
                    Vector vector0 = new Vector();
                    nM3 = nM0;
                    Vector vector1 = new Vector();
                    vector0.addElement(r0);
                    vector1.addElement(qJ.w0(s10));
                    while(nM1.a()) {
                        nM nM4 = new nM(nM1.b(), '=');
                        String s11 = nM4.b();
                        if(!nM4.a()) {
                            throw new IllegalArgumentException("badly formatted directory string");
                        }
                        String s12 = nM4.b();
                        vector0.addElement(j50.U(s11.trim()));
                        vector1.addElement(qJ.w0(s12));
                    }
                    int v2 = vector0.size();
                    r[] arr_r = new r[v2];
                    for(int v3 = 0; v3 != v2; ++v3) {
                        arr_r[v3] = (r)vector0.elementAt(v3);
                    }
                    int v4 = vector1.size();
                    String[] arr_s = new String[v4];
                    for(int v5 = 0; v5 != v4; ++v5) {
                        arr_s[v5] = (String)vector1.elementAt(v5);
                    }
                    g[] arr_g = new g[v4];
                    for(int v6 = 0; v6 != v4; ++v6) {
                        r r1 = arr_r[v6];
                        String s13 = arr_s[v6];
                        ((J5)g70.A).getClass();
                        arr_g[v6] = Wl.T(r1, s13);
                    }
                    A5[] arr_a5 = new A5[v2];
                    for(int v7 = 0; v7 != v2; ++v7) {
                        r r2 = arr_r[v7];
                        g g0 = arr_g[v7];
                        A5 a50 = new A5();  // initializer: Ljava/lang/Object;-><init>()V
                        a50.z = r2;
                        a50.A = g0;
                        arr_a5[v7] = a50;
                    }
                    Vector vector2 = (Vector)g70.B;
                    zy zy0 = new zy();  // initializer: Ljava/lang/Object;-><init>()V
                    hd hd0 = new hd(arr_a5, true);  // initializer: Lz;-><init>([Lg;Z)V
                    hd0.C = -1;
                    zy0.z = hd0;
                    vector2.addElement(zy0);
                }
                else {
                    nM3 = nM0;
                    g70.j(r0, qJ.w0(s10));
                }
            }
            else {
                nM3 = nM0;
                nM nM5 = new nM(s8, '=');
                String s14 = nM5.b();
                if(!nM5.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                String s15 = nM5.b();
                g70.j(j50.U(s14.trim()), qJ.w0(s15));
            }
            nM0 = nM3;
        }
        Vector vector3 = (Vector)g70.B;
        int v8 = vector3.size();
        zy[] arr_zy = new zy[v8];
        for(int v9 = 0; v9 != v8; ++v9) {
            arr_zy[v9] = (zy)vector3.elementAt(v9);
        }
        mM mM1 = new mM(j50, ((zy[])new mM(((J5)g70.A), arr_zy).C.clone()));
        mM1.B = j50;
        MF mF0 = MF.i(keyPair0.getPublic().getEncoded());
        MI mI0 = new MI(date0);
        MI mI1 = new MI(date1);
        bK bK0 = new bK();  // initializer: Ljava/lang/Object;-><init>()V
        bK0.a = new U5(true, 0, new m(2L), 1);
        bK0.b = new m(bigInteger0);
        bK0.d = mM0;
        bK0.e = mI0;
        bK0.f = mI1;
        bK0.g = mM1;
        bK0.h = mF0;
        kh kh0 = new kh();  // initializer: Ljava/lang/Object;-><init>()V
        kh0.a = new Hashtable();
        kh0.b = new Vector();
        r r3 = ih.D;
        Tm tm0 = new Tm();  // initializer: Ljava/lang/Object;-><init>()V
        int v10 = 4;
        for(int v11 = 3; v11 >= 1 && (0xFF << v11 * 8 & 0x80) == 0; --v11) {
            --v10;
        }
        byte[] arr_b2 = new byte[v10];
        for(int v12 = 0; v12 < v10; ++v12) {
            arr_b2[v12] = (byte)(0x80 >> v12 * 8 & 0xFF);
        }
        int v13 = 0;
        for(int v14 = 3; v14 >= 0; --v14) {
            if(v14 == 0) {
                v13 = 0x80;
                break;
            }
            int v15 = 0x80 >> v14 * 8;
            if(v15 != 0) {
                v13 = v15 & 0xFF;
                break;
            }
        }
        if(v13 == 0) {
            v16 = 0;
        }
        else {
            int v17;
            for(v17 = 1; true; ++v17) {
                v13 <<= 1;
                if((v13 & 0xFF) == 0) {
                    break;
                }
            }
            v16 = 8 - v17;
        }
        tm0.z = new Vc(arr_b2, v16);  // initializer: Lc;-><init>([BI)V
        try {
            kh0.a(r3, tm0);
        }
        catch(IOException iOException0) {
            throw new g8("cannot encode extension: " + iOException0.getMessage(), iOException0, 0);
        }
        r r4 = new r("1.3.6.1.4.1.11129.2.1.17");
        h h0 = new h();
        h0.a(new m(200L));
        h0.a(new i(1));
        h0.a(new m(200L));
        h0.a(new i(1));
        if(arr_b == null) {
            arr_b3 = new byte[0x20];
            for(int v18 = 0; v18 < 0x20; ++v18) {
                arr_b3[v18] = (byte)v18;
            }
        }
        else {
            arr_b3 = arr_b;
        }
        h0.a(new dd(arr_b3));  // initializer: Ls;-><init>([B)V
        h0.a(new dd(new byte[0]));  // initializer: Ls;-><init>([B)V
        h h1 = new h();
        h h2 = new h();
        h h3 = new h();
        h h4 = new h();
        h4.a(new dd(v50.l.getBytes(Q8.a)));  // initializer: Ls;-><init>([B)V
        h4.a(new m(v50.m));
        gd gd0 = new gd(h4);  // initializer: Ly;-><init>(Lh;)V
        gd0.B = -1;
        h3.a(gd0);
        hd hd1 = new hd(h3, true);  // initializer: Lz;-><init>(Lh;Z)V
        hd1.C = -1;
        h2.a(hd1);
        h h5 = new h();
        h5.a(new dd(Fd.B(v50.n)));  // initializer: Ls;-><init>([B)V
        hd hd2 = new hd(h5, true);  // initializer: Lz;-><init>(Lh;Z)V
        hd2.C = -1;
        h2.a(hd2);
        gd gd1 = new gd(h2);  // initializer: Ly;-><init>(Lh;)V
        gd1.B = -1;
        h1.a(new U5(true, 709, new dd(gd1.g()), 1));  // initializer: Ls;-><init>([B)V
        h1.a(new U5(true, 701, new m(System.currentTimeMillis()), 1));
        gd gd2 = new gd(h1);  // initializer: Ly;-><init>(Lh;)V
        gd2.B = -1;
        h0.a(gd2);
        h h6 = new h();
        h h7 = new h();
        h7.a(new m(2L));
        hd hd3 = new hd(h7, true);  // initializer: Lz;-><init>(Lh;Z)V
        hd3.C = -1;
        h6.a(new U5(true, 1, hd3, 1));
        h6.a(new U5(true, 2, new m(3L), 1));
        h6.a(new U5(true, 3, new m(0x100L), 1));
        h h8 = new h();
        h8.a(new m(4L));
        hd hd4 = new hd(h8, true);  // initializer: Lz;-><init>(Lh;Z)V
        hd4.C = -1;
        h6.a(new U5(true, 5, hd4, 1));
        h6.a(new U5(true, 10, new m(1L), 1));
        h6.a(new U5(true, 503, bd.A, 1));
        h6.a(new U5(true, 702, new m(0L), 1));
        h h9 = new h();
        h9.a(new dd(Fd.B(v50.j)));  // initializer: Ls;-><init>([B)V
        h9.a(e.C);
        h9.a(new i(0));
        h9.a(new dd(Fd.B(v50.k)));  // initializer: Ls;-><init>([B)V
        gd gd3 = new gd(h9);  // initializer: Ly;-><init>(Lh;)V
        gd3.B = -1;
        h6.a(new U5(true, 704, gd3, 1));
        h6.a(new U5(true, 705, new m(((long)v50.a)), 1));
        h6.a(new U5(true, 706, new m(((long)v50.b)), 1));
        if(z) {
            h6.a(new U5(true, 710, new dd(v50.e.getBytes(Q8.a)), 1));  // initializer: Ls;-><init>([B)V
            h6.a(new U5(true, 711, new dd(v50.f.getBytes(Q8.a)), 1));  // initializer: Ls;-><init>([B)V
            h6.a(new U5(true, 712, new dd(v50.g.getBytes(Q8.a)), 1));  // initializer: Ls;-><init>([B)V
            h6.a(new U5(true, 716, new dd(v50.h.getBytes(Q8.a)), 1));  // initializer: Ls;-><init>([B)V
            h6.a(new U5(true, 717, new dd(v50.i.getBytes(Q8.a)), 1));  // initializer: Ls;-><init>([B)V
        }
        h6.a(new U5(true, 718, new m(((long)v50.c)), 1));
        h6.a(new U5(true, 0x2CF, new m(((long)v50.d)), 1));
        gd gd4 = new gd(h6);  // initializer: Ly;-><init>(Lh;)V
        gd4.B = -1;
        h0.a(gd4);
        gd gd5 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        gd5.B = -1;
        ih ih0 = new ih(r4, false, new dd(gd5));
        Hashtable hashtable0 = kh0.a;
        if(!hashtable0.containsKey(r4)) {
            kh0.b.addElement(r4);
            hashtable0.put(r4, ih0);
            km km0 = new km();
            PrivateKey privateKey1 = keyPair0.getPrivate();
            try {
                String s16 = tF.e(km0.a);
                km0.c = km.d.contains(s16) ? Nx.i(privateKey1.getEncoded()).A : ee.b(km0.a);
                a10 = km0.c;
                signature0 = km0.b.a(a10);
                signature0.initSign(privateKey1);
                oD0 = new oD();  // initializer: Ljava/io/OutputStream;-><init>()V
                oD0.z = signature0;
            }
            catch(GeneralSecurityException generalSecurityException0) {
                E7 e70 = new E7("cannot create signer: " + generalSecurityException0.getMessage());
                e70.A = generalSecurityException0;
                throw e70;
            }
            bK0.c = a10;
            if(!kh0.b.isEmpty()) {
                Vector vector4 = kh0.b;
                int v19 = vector4.size();
                ih[] arr_ih = new ih[v19];
                for(int v20 = 0; v20 != vector4.size(); ++v20) {
                    arr_ih[v20] = (ih)kh0.a.get(vector4.elementAt(v20));
                }
                jh jh0 = new jh();  // initializer: Ljava/lang/Object;-><init>()V
                jh0.z = new Hashtable();
                jh0.A = new Vector();
                for(int v21 = 0; v21 != v19; ++v21) {
                    ih ih1 = arr_ih[v21];
                    jh0.A.addElement(ih1.z);
                    jh0.z.put(ih1.z, ih1);
                }
                bK0.i = jh0;
                ih ih2 = (ih)jh0.z.get(ih.E);
                if(ih2 != null && ih2.A) {
                    bK0.j = true;
                }
            }
            try {
                sG sG0 = bK0.a();
                sG0.d().l(oD0);
                oD0.close();
                try {
                    arr_b4 = signature0.sign();
                }
                catch(SignatureException signatureException0) {
                    throw new qA("exception obtaining signature: " + signatureException0.getMessage(), signatureException0);
                }
                h h10 = new h();
                h10.a(sG0);
                h10.a(a10);
                h10.a(new Vc(arr_b4, 0));  // initializer: Lc;-><init>([BI)V
                gd gd6 = new gd(h10);  // initializer: Ly;-><init>(Lh;)V
                gd6.B = -1;
                i80 = i8.i(gd6);
                i80.A.getClass();
            }
            catch(IOException unused_ex) {
                throw new IllegalArgumentException("cannot produce certificate signature");
            }
            try {
                return ((X509Certificate)CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(i80.g()))).getEncoded();
            }
            catch(IOException iOException1) {
                nm nm0 = new nm("exception parsing certificate: " + iOException1.getMessage());  // initializer: Ljava/security/cert/CertificateParsingException;-><init>(Ljava/lang/String;)V
                nm0.z = iOException1;
                throw nm0;
            }
            catch(NoSuchProviderException noSuchProviderException0) {
                mm mm0 = new mm("cannot find required provider:" + noSuchProviderException0.getMessage());  // initializer: Ljava/security/cert/CertificateException;-><init>(Ljava/lang/String;)V
                mm0.z = noSuchProviderException0;
                throw mm0;
            }
        }
        throw new IllegalArgumentException("extension " + r4 + " already added");
    }

    public static final long G(long v, int v1, int v2) {
        int v3 = xb.j(v) + v1;
        int v4 = 0;
        if(v3 < 0) {
            v3 = 0;
        }
        int v5 = xb.h(v);
        if(v5 != 0x7FFFFFFF) {
            v5 += v1;
            if(v5 < 0) {
                v5 = 0;
            }
        }
        int v6 = xb.i(v) + v2;
        if(v6 < 0) {
            v6 = 0;
        }
        int v7 = xb.g(v);
        if(v7 != 0x7FFFFFFF) {
            int v8 = v7 + v2;
            if(v8 >= 0) {
                v4 = v8;
            }
            v7 = v4;
        }
        return Fd.d(v3, v5, v6, v7);
    }

    public static long H(long v, int v1, int v2, int v3) {
        if((v3 & 1) != 0) {
            v1 = 0;
        }
        if((v3 & 2) != 0) {
            v2 = 0;
        }
        return Fd.G(v, v1, v2);
    }

    public static final ab I(cb cb0) {
        cb0.V(0xBA8383F4);
        cb0.T(206, qJ.p);
        if(cb0.O) {
            ED eD0 = cb0.H;
            int v = eD0.t;
            int v1 = eD0.o(v);
            int[] arr_v = eD0.b;
            int v2 = v1 * 5 + 1;
            int v3 = arr_v[v2];
            if((v3 & 0x8000000) == 0) {
                arr_v[v2] = v3 | 0x8000000;
                if(!Lk.f(arr_v, v1)) {
                    eD0.J(eD0.w(eD0.b, v));
                }
            }
        }
        Object object0 = cb0.F();
        Za za0 = object0 instanceof Za ? ((Za)object0) : null;
        if(za0 == null) {
            za0 = new Za(new ab(cb0, cb0.P, cb0.p, cb0.B, cb0.g.N));
            cb0.i0(za0);
        }
        xw xw0 = cb0.n();
        za0.z.f.setValue(xw0);
        cb0.r(false);
        cb0.r(false);
        return za0.z;
    }

    public static final void J(Pb pb0, Object object0, bj bj0) {
        Object object2;
        xc xc0;
        Object object1;
        if(pb0 instanceof He) {
            He he0 = (He)pb0;
            Throwable throwable0 = Ez.a(object0);
            if(throwable0 != null) {
                object1 = new ma(throwable0, false);
            }
            else if(bj0 != null) {
                object1 = new na(object0, bj0);
            }
            else {
                object1 = object0;
            }
            Qb qb0 = he0.D;
            qb0.i();
            yc yc0 = he0.C;
            if(yc0.h()) {
                he0.E = object1;
                he0.B = 1;
                yc0.g(qb0.i(), he0);
                return;
            }
            eh eh0 = HI.a();
            if(eh0.o()) {
                he0.E = object1;
                he0.B = 1;
                eh0.j(he0);
                return;
            }
            eh0.l(true);
            try {
                om om0 = (om)qb0.i().c(B1.T);
                if(om0 == null || om0.b()) {
                    xc0 = qb0.i();
                    object2 = qJ.y0(xc0, he0.F);
                    LJ lJ0 = object2 == qJ.E ? null : CM.D(qb0, xc0, object2);
                    goto label_34;
                }
                else {
                    CancellationException cancellationException0 = ((xm)om0).G();
                    he0.b(object1, cancellationException0);
                    he0.l(new Dz(cancellationException0));
                }
                goto label_48;
            }
            catch(Throwable throwable1) {
                goto label_51;
            }
            try {
            label_34:
                qb0.l(object0);
                goto label_43;
            }
            catch(Throwable throwable2) {
                try {
                    if(lJ0 == null) {
                        qJ.i0(xc0, object2);
                    }
                    else if(lJ0.e0()) {
                        qJ.i0(xc0, object2);
                    }
                    throw throwable2;
                label_43:
                    if(lJ0 == null) {
                        qJ.i0(xc0, object2);
                    }
                    else if(lJ0.e0()) {
                        qJ.i0(xc0, object2);
                    }
                    while(true) {
                    label_48:
                        if(!eh0.s()) {
                            goto label_56;
                        }
                    }
                }
                catch(Throwable throwable1) {
                }
            }
            try {
            label_51:
                he0.f(throwable1, null);
            }
            catch(Throwable throwable3) {
                eh0.i(true);
                throw throwable3;
            }
        label_56:
            eh0.i(true);
            return;
        }
        pb0.l(object0);
    }

    public static void K(Pb pb0, Object object0) {
        Fd.J(pb0, object0, null);
    }

    public static final Gy L(r1 r10, Ob ob0, XE xE0, Float float0) {
        y8.h.getClass();
        G7 g70 = new G7(r10, 22, Hg.z);
        bF bF0 = Fd.i(float0);
        di di0 = new di(xE0, ((Sh)g70.A), bF0, float0, null);
        xc xc0 = CM.s(ob0.k(), ((xc)g70.B), true);
        Zd zd0 = Le.a;
        if(xc0 != zd0 && xc0.c(B1.N) == null) {
            xc0 = xc0.q(zd0);
        }
        UE uE0 = new UE(xc0, true);  // initializer: LQ;-><init>(Lxc;Z)V
        uE0.d0(4, uE0, di0);
        return new Gy(bF0);
    }

    public static final int M(long v) {
        return (int)(M9.b(v, Z9.c) >>> 0x20);
    }

    public static final String N(Pb pb0) {
        if(pb0 instanceof He) {
            return pb0.toString();
        }
        String s = pb0 + '@' + Fd.y(pb0);
        return Ez.a(s) == null ? s : pb0.getClass().getName() + '@' + Fd.y(pb0);
    }

    public static final long O(long v, long v1) {
        int v2 = sI.e(v);
        int v3 = sI.d(v);
        if(sI.e(v1) < sI.d(v) && sI.e(v) < sI.d(v1)) {
            if(sI.e(v1) <= sI.e(v) && sI.d(v) <= sI.d(v1)) {
                v2 = sI.e(v1);
                return Lk.c(v2, v2);
            }
            if(sI.e(v) <= sI.e(v1) && sI.d(v1) <= sI.d(v)) {
                return Lk.c(v2, v3 - sI.c(v1));
            }
            return v2 >= sI.d(v1) || sI.e(v1) > v2 ? Lk.c(v2, sI.e(v1)) : Lk.c(sI.e(v1), v3 - sI.c(v1));
        }
        return v3 <= sI.e(v1) ? Lk.c(v2, v3) : Lk.c(v2 - sI.c(v1), v3 - sI.c(v1));
    }

    public static final Object P(xc xc0, Object object0, Object object1, dj dj0, Pb pb0) {
        Object object2 = qJ.y0(xc0, object1);
        try {
            RE rE0 = new RE(pb0, xc0);
            qJ.o(2, dj0);
            return dj0.k(object0, rE0);
        }
        finally {
            qJ.i0(xc0, object2);
        }
    }

    public static final long a(float f, float f1, float f2, float f3, S9 s90) {
        float f4 = s90.b(0);
        if(f <= s90.a(0) && f4 <= f) {
            float f5 = s90.b(1);
            if(f1 <= s90.a(1) && f5 <= f1) {
                float f6 = s90.b(2);
                if(f2 <= s90.a(2) && f6 <= f2 && 0.0f <= f3 && f3 <= 1.0f) {
                    if(s90.c()) {
                        return (((long)(((int)(f * 255.0f + 0.5f)) << 16 | ((int)(f3 * 255.0f + 0.5f)) << 24 | ((int)(f1 * 255.0f + 0.5f)) << 8 | ((int)(f2 * 255.0f + 0.5f)))) & 0xFFFFFFFFL) << 0x20;
                    }
                    if(((int)(s90.b >> 0x20)) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int v = s90.c;
                    if(v == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    int v1 = Nh.a(f);
                    return (((long)Nh.a(f1)) & 0xFFFFL) << 0x20 | (((long)v1) & 0xFFFFL) << 0x30 | (((long)Nh.a(f2)) & 0xFFFFL) << 16 | (((long)(((int)(Math.max(0.0f, Math.min(f3, 1.0f)) * 1023.0f + 0.5f)))) & 0x3FFL) << 6 | ((long)v) & 0x3FL;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f + ", green = " + f1 + ", blue = " + f2 + ", alpha = " + f3 + " outside the range for " + s90).toString());
    }

    public static final long b(long v) [...] // Inlined contents

    public static long c(int v, int v1, int v2) [...] // Potential decryptor

    public static final long d(int v, int v1, int v2, int v3) {
        if(v1 < v) {
            throw new IllegalArgumentException(("maxWidth(" + v1 + ") must be >= than minWidth(" + v + ')').toString());
        }
        if(v3 < v2) {
            throw new IllegalArgumentException(("maxHeight(" + v3 + ") must be >= than minHeight(" + v2 + ')').toString());
        }
        if(v < 0 || v2 < 0) {
            throw new IllegalArgumentException(("minWidth(" + v + ") and minHeight(" + v2 + ") must be >= 0").toString());
        }
        return h1.h(v, v1, v2, v3);
    }

    public static long e(int v, int v1, int v2) {
        if((v2 & 2) != 0) {
            v = 0x7FFFFFFF;
        }
        if((v2 & 8) != 0) {
            v1 = 0x7FFFFFFF;
        }
        return Fd.d(0, v, 0, v1);
    }

    public static final ue f(Context context0) {
        Pi pi0;
        float f = context0.getResources().getConfiguration().fontScale;
        if(((Boolean)Si.a.getValue()).booleanValue()) {
            pi0 = new op(f);
            return new ue(context0.getResources().getDisplayMetrics().density, f, pi0);
        }
        pi0 = Qi.a(f);
        if(pi0 == null) {
            pi0 = new op(f);
        }
        return new ue(context0.getResources().getDisplayMetrics().density, f, pi0);
    }

    public static final long g(float f, float f1) [...] // Potential decryptor

    public static final long h(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static final bF i(Object object0) {
        if(object0 == null) {
            object0 = Wl.g;
        }
        return new bF(object0);
    }

    public static final q3 j() {
        return new q3(new Paint(7));
    }

    public static void k(Throwable throwable0, Throwable throwable1) {
        if(throwable0 != throwable1) {
            if(hm.a == null || ((int)hm.a) >= 19) {
                throwable0.addSuppressed(throwable1);
            }
            else {
                Method method0 = Ww.a;
                if(method0 != null) {
                    method0.invoke(throwable0, throwable1);
                }
            }
        }
    }

    public static final long l(long v, long v1) {
        long v2 = M9.b(v, M9.g(v1));
        float f = M9.e(v1);
        float f1 = M9.e(v2);
        float f2 = f * (1.0f - f1) + f1;
        float f3 = M9.i(v2);
        float f4 = M9.i(v1);
        float f5 = 0.0f;
        int v3 = Float.compare(f2, 0.0f);
        float f6 = M9.h(v2);
        float f7 = M9.h(v1);
        float f8 = M9.f(v2);
        float f9 = M9.f(v1);
        if(v3 != 0) {
            f5 = (f9 * f * (1.0f - f1) + f8 * f1) / f2;
        }
        return Fd.a((v3 == 0 ? 0.0f : (f4 * f * (1.0f - f1) + f3 * f1) / f2), (v3 == 0 ? 0.0f : (f7 * f * (1.0f - f1) + f6 * f1) / f2), f5, f2, M9.g(v1));
    }

    public static final long m(long v, long v1) {
        return pl.a(Lk.m0(((int)(v1 >> 0x20)), xb.j(v), xb.h(v)), Lk.m0(((int)(v1 & 0xFFFFFFFFL)), xb.i(v), xb.g(v)));
    }

    public static final int n(long v, int v1) {
        return Lk.m0(v1, xb.i(v), xb.g(v));
    }

    public static final int o(long v, int v1) {
        return Lk.m0(v1, xb.j(v), xb.h(v));
    }

    public static Ni p(Context context0) {
        h1 h10 = Build.VERSION.SDK_INT >= 28 ? new Ld(20) : new h1(20);  // initializer: Lh1;-><init>(I)V
        ProviderInfo providerInfo0 = null;
        PackageManager packageManager0 = context0.getPackageManager();
        cl.p(packageManager0, "Package manager required to locate emoji font provider");
        for(Object object0: packageManager0.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0)) {
            ProviderInfo providerInfo1 = ((ResolveInfo)object0).providerInfo;
            if(providerInfo1 != null && (providerInfo1.applicationInfo != null && (providerInfo1.applicationInfo.flags & 1) == 1)) {
                providerInfo0 = providerInfo1;
                break;
            }
        }
        if(providerInfo0 == null) {
            return null;
        }
        try {
            String s = providerInfo0.authority;
            String s1 = providerInfo0.packageName;
            android.content.pm.Signature[] arr_signature = h10.j(packageManager0, s1);
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_signature.length; ++v) {
                arrayList0.add(arr_signature[v].toByteArray());
            }
            Li li0 = new Li(s, s1, "emojicompat-emoji-font", Collections.singletonList(arrayList0));
            return li0 == null ? null : new Ni(new Mi(context0, li0));
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.wtf("emoji2.text.DefaultEmojiConfig", packageManager$NameNotFoundException0);
            return null;
        }
    }

    public static final Gi q(Context context0) {
        h1 h10 = new h1(2);
        context0.getApplicationContext();
        return Build.VERSION.SDK_INT < 0x1F ? new Gi(h10, new m3(0)) : new Gi(h10, new m3(context0.getResources().getConfiguration().fontWeightAdjustment));
    }

    public static final Sh r(Sh sh0) {
        if(!(sh0 instanceof ZE)) {
            if(sh0 instanceof We) {
                ((We)sh0).getClass();
                return sh0;
            }
            return new We(sh0);
        }
        return sh0;
    }

    public static final boolean s(int v, int v1) {
        return v == v1;
    }

    public static final TI t(Y9 y90, R4 r40) {
        y90.getClass();
        return new TI(r40, new lh(r40.a.length(), r40.a.length()));
    }

    public static final Object u(TB tB0, long v, dj dj0) {
    alab1:
        while(true) {
            if(tB0.B >= v && !tB0.c()) {
                return tB0;
            }
            Object object0 = rb.z.get(tB0);
            yg yg0 = Fd.c;
            if(object0 == yg0) {
                return yg0;
            }
            TB tB1 = (TB)(((rb)object0));
            if(tB1 == null) {
                tB1 = (TB)dj0.k(((long)(tB0.B + 1L)), tB0);
                while(true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = rb.z;
                    if(atomicReferenceFieldUpdater0.compareAndSet(tB0, null, tB1)) {
                        if(tB0.c()) {
                            tB0.d();
                        }
                        break;
                    }
                    if(atomicReferenceFieldUpdater0.get(tB0) == null) {
                        continue;
                    }
                    continue alab1;
                }
            }
            tB0 = tB1;
        }
    }

    public static final Object v(Sh sh0, dj dj0, Qb qb0) {
        Zh zh1;
        F f1;
        az az1;
        dj dj1;
        ai ai0;
        if(qb0 instanceof ai) {
            ai0 = (ai)qb0;
            int v = ai0.G;
            if((v & 0x80000000) == 0) {
                ai0 = new ai(qb0);  // initializer: LQb;-><init>(LPb;)V
            }
            else {
                ai0.G = v ^ 0x80000000;
            }
        }
        else {
            ai0 = new ai(qb0);  // initializer: LQb;-><init>(LPb;)V
        }
        Object object0 = ai0.F;
        Fc fc0 = Fc.z;
        yg yg0 = Wl.g;
        switch(ai0.G) {
            case 0: {
                Lk.M0(object0);
                az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
                az0.z = yg0;
                Zh zh0 = new Zh(dj0, az0);
                try {
                    ai0.C = dj0;
                    ai0.D = az0;
                    ai0.E = zh0;
                    ai0.G = 1;
                    if(sh0.b(zh0, ai0) == fc0) {
                        return fc0;
                    }
                }
                catch(F f0) {
                    dj1 = dj0;
                    az1 = az0;
                    f1 = f0;
                    zh1 = zh0;
                    goto label_39;
                }
                dj1 = dj0;
                az1 = az0;
                break;
            }
            case 1: {
                try {
                    zh1 = ai0.E;
                    az1 = ai0.D;
                    dj1 = ai0.C;
                    Lk.M0(object0);
                    break;
                }
                catch(F f1) {
                }
            label_39:
                if(f1.z != zh1) {
                    throw f1;
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        fc0 = az1.z;
        if(fc0 == yg0) {
            throw new NoSuchElementException("Expected at least one element matching the predicate " + dj1);
        }
        return fc0;
    }

    public static final Ok w() {
        Ok ok0 = Fd.m;
        if(ok0 != null) {
            return ok0;
        }
        Nk nk0 = new Nk("Filled.Clear");
        GE gE0 = new GE(M9.b);
        aw aw0 = new aw(0);
        aw0.g(19.0f, 6.41f);
        aw0.e(17.59f, 5.0f);
        aw0.e(12.0f, 10.59f);
        aw0.e(6.41f, 5.0f);
        aw0.e(5.0f, 6.41f);
        aw0.e(10.59f, 12.0f);
        aw0.e(5.0f, 17.59f);
        aw0.e(6.41f, 19.0f);
        aw0.e(12.0f, 13.41f);
        aw0.e(17.59f, 19.0f);
        aw0.e(19.0f, 17.59f);
        aw0.e(13.41f, 12.0f);
        aw0.a();
        Nk.a(nk0, aw0.a, gE0);
        Ok ok1 = nk0.b();
        Fd.m = ok1;
        return ok1;
    }

    public static final int x(cb cb0) {
        return cb0.P;
    }

    public static final String y(Object object0) {
        return Integer.toHexString(System.identityHashCode(object0));
    }

    public static final U7 z(Pb pb0) {
        U7 u70;
        Object object0;
        if(!(pb0 instanceof He)) {
            return new U7(1, pb0);
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = He.G;
            object0 = atomicReferenceFieldUpdater0.get(((He)pb0));
            yg yg0 = Fd.e;
            if(object0 == null) {
                atomicReferenceFieldUpdater0.set(((He)pb0), yg0);
                u70 = null;
                goto label_12;
            }
            if(object0 instanceof U7) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(((He)pb0), object0, yg0)) {
                        u70 = (U7)object0;
                    }
                    else {
                        continue;
                    }
                label_12:
                    if(u70 != null) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = U7.F;
                        Object object1 = atomicReferenceFieldUpdater1.get(u70);
                        if(object1 instanceof ka && ((ka)object1).d != null) {
                            u70.n();
                            return new U7(2, pb0);
                        }
                        U7.E.set(u70, 0x1FFFFFFF);
                        atomicReferenceFieldUpdater1.set(u70, d1.z);
                        return u70 == null ? new U7(2, pb0) : u70;
                    }
                    return new U7(2, pb0);
                }
                while(atomicReferenceFieldUpdater0.get(((He)pb0)) == object0);
            }
            else if(object0 != yg0 && !(object0 instanceof Throwable)) {
                break;
            }
        }
        throw new IllegalStateException(("Inconsistent state " + object0).toString());
    }
}

