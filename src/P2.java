import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;

public abstract class P2 {
    public static final Rf a;
    public static final qF b;
    public static final qF c;
    public static final qF d;
    public static final qF e;
    public static final qF f;

    static {
        P2.a = qJ.y(o1.C);
        P2.b = new qF(o1.D);  // initializer: Lvy;-><init>(LZi;)V
        P2.c = new qF(o1.E);  // initializer: Lvy;-><init>(LZi;)V
        P2.d = new qF(o1.F);  // initializer: Lvy;-><init>(LZi;)V
        P2.e = new qF(o1.G);  // initializer: Lvy;-><init>(LZi;)V
        P2.f = new qF(o1.H);  // initializer: Lvy;-><init>(LZi;)V
    }

    public static final void a(n2 n20, Ca ca0, cb cb0, int v) {
        boolean z1;
        cb0.W(1396852028);
        Context context0 = n20.getContext();
        cb0.V(0xE2A708A4);
        Wv wv0 = cb0.L();
        h1 h10 = Xa.a;
        if(wv0 == h10) {
            wv0 = ol.G(new Configuration(context0.getResources().getConfiguration()), B1.j0);
            cb0.h0(wv0);
        }
        cb0.r(false);
        cb0.V(0xD0799293);
        boolean z = cb0.f(wv0);
        J2 j20 = cb0.L();
        if(z || j20 == h10) {
            j20 = new J2(wv0, 0);
            cb0.h0(j20);
        }
        cb0.r(false);
        n20.R = j20;
        cb0.V(0xE2A708A4);
        Y3 y30 = cb0.L();
        if(y30 == h10) {
            y30 = new Y3();  // initializer: Ljava/lang/Object;-><init>()V
            cb0.h0(y30);
        }
        cb0.r(false);
        e2 e20 = n20.l();
        if(e20 == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        cb0.V(0xE2A708A4);
        Te te0 = cb0.L();
        VA vA0 = e20.b;
        if(te0 == h10) {
            View view0 = (View)n20.getParent();
            Object object0 = view0.getTag(0x7F07002B);  // id:compose_view_saveable_id_tag
            LinkedHashMap linkedHashMap0 = null;
            String s = object0 instanceof String ? ((String)object0) : null;
            if(s == null) {
                s = String.valueOf(view0.getId());
            }
            String s1 = "HA" + ':' + s;
            UA uA0 = vA0.a();
            Bundle bundle0 = uA0.a(s1);
            if(bundle0 != null) {
                linkedHashMap0 = new LinkedHashMap();
                for(Object object1: bundle0.keySet()) {
                    linkedHashMap0.put(((String)object1), bundle0.getParcelableArrayList(((String)object1)));
                }
            }
            IA iA0 = new IA(linkedHashMap0, g2.Z);
            try {
                z1 = false;
                uA0.c(s1, new ra(1, iA0));
                z1 = true;
            }
            catch(IllegalArgumentException unused_ex) {
            }
            Te te1 = new Te(iA0, new mc(z1, uA0, s1));
            cb0.h0(te1);
            te0 = te1;
        }
        cb0.r(false);
        H1 h11 = new H1(1, te0);
        qJ.e(PJ.a, h11, cb0);
        Configuration configuration0 = (Configuration)wv0.getValue();
        cb0.V(0xE309A0BA);
        cb0.V(0xE2A708A4);
        Pk pk0 = cb0.L();
        if(pk0 == h10) {
            pk0 = new Pk();
            cb0.h0(pk0);
        }
        cb0.r(false);
        cb0.V(0xE2A708A4);
        Configuration configuration1 = cb0.L();
        if(configuration1 == h10) {
            configuration1 = new Configuration();
            if(configuration0 != null) {
                configuration1.setTo(configuration0);
            }
            cb0.h0(configuration1);
        }
        cb0.r(false);
        cb0.V(0xE2A708A4);
        O2 o20 = cb0.L();
        if(o20 == h10) {
            o20 = new O2(configuration1, pk0);
            cb0.h0(o20);
        }
        cb0.r(false);
        qJ.e(pk0, new N2(context0, 0, o20), cb0);
        cb0.r(false);
        Configuration configuration2 = (Configuration)wv0.getValue();
        qJ.d(new yy[]{P2.a.a(configuration2), P2.b.a(context0), P2.d.a(e20.a), P2.e.a(vA0), JA.a.a(te0), P2.f.a(n20), P2.c.a(pk0)}, CM.j(cb0, 0x57B729FC, new K2(n20, y30, ca0, 0)), cb0, 56);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new L2(n20, ca0, v, 0);
        }
    }

    public static final void b(String s) {
        throw new IllegalStateException(("CompositionLocal " + s + " not present").toString());
    }
}

