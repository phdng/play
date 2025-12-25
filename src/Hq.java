import android.content.Context;
import java.util.List;

public final class Hq implements dj {
    public final Object A;
    public final int z;

    public Hq(int v, Object object0) {
        this.z = v;
        this.A = object0;
        super();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        PJ pJ0 = PJ.a;
        Object object2 = this.A;
        switch(this.z) {
            case 0: {
                cb cb0 = (cb)object0;
                if((((Number)object1).intValue() & 3) == 2 && cb0.D()) {
                    cb0.Q();
                    return pJ0;
                }
                yB yB0 = cl.O(cb0);
                js js0 = cl.U(gs.a, yB0);
                cb0.V(0xE32F0E82);
                Ur ur0 = ba.a(e5.c, cb0);
                cb0.V(-1323940314);
                int v = cb0.P;
                xw xw0 = cb0.n();
                Ta.i.getClass();
                lb lb0 = Sa.b;
                Ca ca0 = Ik.K(js0);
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
                if(cb0.O || !Jk.j(cb0.L(), v)) {
                    C4.q(v, cb0, v, d20);
                }
                C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
                StringBuilder stringBuilder0 = new StringBuilder("Certificate:\n    Data:\n");
                stringBuilder0.append("        Version: " + ((l8)object2).k);
                stringBuilder0.append('\n');
                stringBuilder0.append("        Serial Number: " + ((l8)object2).e);
                stringBuilder0.append('\n');
                stringBuilder0.append("        Signature Algorithm: " + ((l8)object2).j);
                stringBuilder0.append('\n');
                stringBuilder0.append("        Issuer: " + ((l8)object2).b);
                stringBuilder0.append("\n        Validity\n");
                stringBuilder0.append("            Not Before: " + ((l8)object2).c);
                stringBuilder0.append('\n');
                stringBuilder0.append("            Not After : " + ((l8)object2).d);
                stringBuilder0.append('\n');
                stringBuilder0.append("        Subject: " + ((l8)object2).a);
                stringBuilder0.append("\n        Subject Public Key Info:\n");
                stringBuilder0.append("            Public Key Algorithm: " + ((l8)object2).i);
                stringBuilder0.append('\n');
                List list0 = ((l8)object2).l;
                if(!list0.isEmpty()) {
                    stringBuilder0.append("        X509v3 Key Usage:\n");
                    for(Object object3: list0) {
                        stringBuilder0.append("            " + ((String)object3));
                        stringBuilder0.append('\n');
                    }
                }
                List list1 = ((l8)object2).m;
                if(!list1.isEmpty()) {
                    stringBuilder0.append("        X509v3 Extended Key Usage:\n");
                    for(Object object4: list1) {
                        stringBuilder0.append("            " + ((String)object4));
                        stringBuilder0.append('\n');
                    }
                }
                List list2 = ((l8)object2).n;
                if(!list2.isEmpty()) {
                    stringBuilder0.append("        X509v3 Subject Alternative Name:\n");
                    for(Object object5: list2) {
                        stringBuilder0.append("            " + ((String)object5));
                        stringBuilder0.append('\n');
                    }
                }
                String s = ((l8)object2).o;
                if(s != null) {
                    stringBuilder0.append("        X509v3 Basic Constraints:\n");
                    stringBuilder0.append("            " + s);
                    stringBuilder0.append('\n');
                }
                Gz gz0 = ((l8)object2).p;
                if(gz0 != null) {
                    stringBuilder0.append("        Revocation Status:\n");
                    stringBuilder0.append("            Status: " + gz0.a);
                    stringBuilder0.append('\n');
                    String s1 = gz0.b;
                    if(s1 != null) {
                        stringBuilder0.append("            Reason: " + s1);
                        stringBuilder0.append('\n');
                    }
                    String s2 = gz0.c;
                    if(s2 != null) {
                        stringBuilder0.append("            Comment: " + s2);
                        stringBuilder0.append('\n');
                    }
                    String s3 = gz0.d;
                    if(s3 != null) {
                        stringBuilder0.append("            Expires: " + s3);
                        stringBuilder0.append('\n');
                    }
                }
                stringBuilder0.append("        SHA256 Fingerprint: " + ((l8)object2).g);
                stringBuilder0.append('\n');
                yI yI0 = ((EJ)cb0.k(FJ.a)).l;
                kI.b(stringBuilder0.toString(), null, 0L, 0x141300000L, null, null, pG.c, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 0xC00, 0, 0xFFB6);
                C4.s(cb0, false, true, false, false);
                return pJ0;
            }
            case 1: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                ol.f(((ND)object2), null, null, ((cb)object0), 6);
                return pJ0;
            }
            default: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                ((cb)object0).V(0x17BDD910);
                boolean z = ((cb)object0).h(((Context)object2));
                Oq oq0 = ((cb)object0).L();
                if(z || oq0 == Xa.a) {
                    oq0 = new Oq(((Context)object2), 1);
                    ((cb)object0).h0(oq0);
                }
                ((cb)object0).r(false);
                CM.g(oq0, null, false, null, null, null, null, null, null, Ka.l, ((cb)object0), 0x30000000, 510);
                return pJ0;
            }
        }
    }
}

