import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;

public final class Uu {
    public static final HashMap a;
    public static final fe b;

    static {
        HashMap hashMap0 = new HashMap();
        Uu.a = hashMap0;
        HashMap hashMap1 = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        Uu.b = new fe();  // initializer: Ljava/lang/Object;-><init>()V
        hashMap0.put(Pt.e, "SHA1");
        hashMap0.put(pt.d, "SHA224");
        hashMap0.put(pt.a, "SHA256");
        hashMap0.put(pt.b, "SHA384");
        hashMap0.put(pt.c, "SHA512");
        hashMap0.put(ZG.b, "RIPEMD128");
        hashMap0.put(ZG.a, "RIPEMD160");
        hashMap0.put(ZG.c, "RIPEMD256");
        hashMap1.put(yv.a, "RSA/ECB/PKCS1Padding");
        hashMap1.put(Mc.c, "ECGOST3410");
        hashMap2.put(yv.z, "DESEDEWrap");
        hashMap2.put(yv.A, "RC2Wrap");
        hashMap2.put(pt.q, "AESWrap");
        hashMap2.put(pt.s, "AESWrap");
        hashMap2.put(pt.u, "AESWrap");
        hashMap2.put(qt.a, "CamelliaWrap");
        hashMap2.put(qt.b, "CamelliaWrap");
        hashMap2.put(qt.c, "CamelliaWrap");
        hashMap2.put(Bm.a, "SEEDWrap");
        hashMap2.put(yv.n, "DESede");
        hashMap4.put(yv.z, 0xC0);
        hashMap4.put(pt.q, 0x80);
        hashMap4.put(pt.s, 0xC0);
        hashMap4.put(pt.u, 0x100);
        hashMap4.put(qt.a, 0x80);
        hashMap4.put(qt.b, 0xC0);
        hashMap4.put(qt.c, 0x100);
        hashMap4.put(Bm.a, 0x80);
        hashMap4.put(yv.n, 0xC0);
        hashMap3.put(pt.o, "AES");
        hashMap3.put(pt.p, "AES");
        hashMap3.put(pt.r, "AES");
        hashMap3.put(pt.t, "AES");
        hashMap3.put(yv.n, "DESede");
        hashMap3.put(yv.o, "RC2");
    }

    public final Signature a(A1 a10) {
        MessageDigest messageDigest0;
        String s1;
        Signature signature0;
        String s;
        Uu.b.getClass();
        g g0 = a10.A;
        r r0 = a10.z;
        if(g0 == null || (bd.A == g0 || bd.A.i(g0.d()) || !r0.n(yv.g))) {
            s = fe.a.containsKey(r0) ? ((String)fe.a.get(r0)) : r0.z;
        }
        else {
            Cy cy0 = Cy.i(g0);
            A1 a11 = cy0.A;
            boolean z = a11.z.n(yv.f);
            A1 a12 = cy0.z;
            if(z) {
                r r1 = A1.i(a11.A).z;
                boolean z1 = r1.n(a12.z);
                r r2 = a12.z;
                s = z1 ? fe.a(r2) + "WITHRSAANDMGF1" : fe.a(r2) + "WITHRSAANDMGF1USING" + fe.a(r1);
            }
            else {
                s = fe.a(a12.z) + "WITHRSAAND" + a11.z.z;
            }
        }
        try {
            signature0 = Signature.getInstance(s);
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            if(!s.endsWith("WITHRSAANDMGF1")) {
                throw noSuchAlgorithmException0;
            }
            signature0 = Signature.getInstance((s.substring(0, s.indexOf(87)) + "WITHRSASSA-PSS"));
        }
        if(r0.n(yv.g)) {
            y y0 = y.u(a10.A);
            if(y0 != null && y0.size() != 0) {
                Cy cy1 = Cy.i(y0);
                if(!cy1.A.z.n(yv.f)) {
                    goto label_57;
                }
                A1 a13 = A1.i(cy1.A.A);
                A1 a14 = cy1.z;
                boolean z2 = a14.equals(a13);
                r r3 = a14.z;
                if(!z2) {
                    goto label_57;
                }
                try {
                    boolean z3 = r3.n(pt.n);
                    g g1 = a14.A;
                    if(z3) {
                        s1 = "SHAKE256-" + m.r(g1).s();
                    }
                    else if(r3.n(pt.m)) {
                        s1 = "SHAKE128-" + m.r(g1).s();
                    }
                    else {
                        s1 = (String)Xr.a.get(r3);
                        if(s1 == null) {
                            s1 = r3.z;
                        }
                    }
                    messageDigest0 = MessageDigest.getInstance(s1);
                    goto label_56;
                }
                catch(NoSuchAlgorithmException noSuchAlgorithmException1) {
                }
                HashMap hashMap0 = Uu.a;
                if(hashMap0.get(r3) == null) {
                    throw noSuchAlgorithmException1;
                }
                else {
                    messageDigest0 = MessageDigest.getInstance(((String)hashMap0.get(r3)));
                }
            label_56:
                if(cy1.B.s().intValue() != messageDigest0.getDigestLength()) {
                    try {
                    label_57:
                        AlgorithmParameters algorithmParameters0 = AlgorithmParameters.getInstance("PSS");
                        algorithmParameters0.init(y0.g());
                        signature0.setParameter(algorithmParameters0.getParameterSpec(PSSParameterSpec.class));
                        return signature0;
                    }
                    catch(IOException iOException0) {
                        throw new GeneralSecurityException("unable to process PSS parameters: " + iOException0.getMessage());
                    }
                }
            }
        }
        return signature0;
    }
}

