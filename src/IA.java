import android.content.res.Configuration;
import androidx.compose.foundation.layout.c;

public final class Ia implements dj {
    public static final Ia A;
    public static final Ia B;
    public static final Ia C;
    public static final Ia D;
    public static final Ia E;
    public static final Ia F;
    public static final Ia G;
    public static final Ia H;
    public static final Ia I;
    public static final Ia J;
    public static final Ia K;
    public static final Ia L;
    public static final Ia M;
    public static final Ia N;
    public static final Ia O;
    public static final Ia P;
    public static final Ia Q;
    public static final Ia R;
    public static final Ia S;
    public static final Ia T;
    public static final Ia U;
    public static final Ia V;
    public static final Ia W;
    public static final Ia X;
    public static final Ia Y;
    public static final Ia Z;
    public static final Ia a0;
    public static final Ia b0;
    public static final Ia c0;
    public static final Ia d0;
    public final int z;

    static {
        Ia.A = new Ia(0);
        Ia.B = new Ia(1);
        Ia.C = new Ia(2);
        Ia.D = new Ia(3);
        Ia.E = new Ia(4);
        Ia.F = new Ia(5);
        Ia.G = new Ia(6);
        Ia.H = new Ia(7);
        Ia.I = new Ia(8);
        Ia.J = new Ia(9);
        Ia.K = new Ia(10);
        Ia.L = new Ia(11);
        Ia.M = new Ia(12);
        Ia.N = new Ia(13);
        Ia.O = new Ia(14);
        Ia.P = new Ia(15);
        Ia.Q = new Ia(16);
        Ia.R = new Ia(17);
        Ia.S = new Ia(18);
        Ia.T = new Ia(19);
        Ia.U = new Ia(20);
        Ia.V = new Ia(21);
        Ia.W = new Ia(22);
        Ia.X = new Ia(23);
        Ia.Y = new Ia(24);
        Ia.Z = new Ia(25);
        Ia.a0 = new Ia(26);
        Ia.b0 = new Ia(27);
        Ia.c0 = new Ia(28);
        Ia.d0 = new Ia(29);
    }

    public Ia(int v) {
        this.z = v;
        super();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        aL aL1;
        cL cL0;
        X4 x40;
        Class class0 = Hr.class;
        gs gs0 = gs.a;
        PJ pJ0 = PJ.a;
        switch(this.z) {
            case 0: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                ((cb)object0).V(0x671A9C9B);
                eL eL0 = Gp.a(((cb)object0));
                if(eL0 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                Ks ks0 = eL0 instanceof Sj ? ((za)(((Sj)eL0))).d() : Ic.B;
                ((cb)object0).V(0xAA3355C7);
                if(eL0 instanceof Sj) {
                    x40 = new X4(((za)eL0).f(), ((za)eL0).e(), ks0);
                }
                else {
                    F5 f50 = ((za)eL0).f();
                    if(eL0 instanceof Sj) {
                        cL0 = ((za)(((Sj)eL0))).e();
                    }
                    else {
                        if(dL.a == null) {
                            dL.a = new dL();  // initializer: Ljava/lang/Object;-><init>()V
                        }
                        cL0 = dL.a;
                    }
                    Ks ks1 = eL0 instanceof Sj ? ((za)(((Sj)eL0))).d() : Ic.B;
                    x40 = new X4(f50, cL0, ks1);
                }
                String s = class0.getCanonicalName();
                if(s == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                F5 f51 = (F5)x40.a;
                aL aL0 = (aL)f51.a.get("androidx.lifecycle.ViewModelProvider.DefaultKey:" + s);
                cL cL1 = (cL)x40.b;
                if(class0.isInstance(aL0)) {
                    WA wA0 = cL1 instanceof WA ? ((WA)cL1) : null;
                    if(wA0 != null) {
                        fp fp0 = wA0.d;
                        if(fp0 != null) {
                            Lk.T(aL0, wA0.e, fp0);
                        }
                    }
                }
                else {
                    Ks ks2 = new Ks(((E)x40.c));
                    ks2.m(B1.n0, "androidx.lifecycle.ViewModelProvider.DefaultKey:" + s);
                    try {
                        aL1 = cL1.a(ks2);
                    }
                    catch(AbstractMethodError unused_ex) {
                        aL1 = cL1.b();
                    }
                    aL0 = aL1;
                    aL aL2 = (aL)f51.a.put("androidx.lifecycle.ViewModelProvider.DefaultKey:" + s, aL0);
                }
                ((cb)object0).r(false);
                ((cb)object0).r(false);
                Ws ws0 = ol.j(((Hr)aL0).q, ((cb)object0));
                boolean z = (((Configuration)((cb)object0).k(P2.a)).uiMode & 0x30) == 0x20;
                Boolean boolean0 = Boolean.valueOf(z);
                ((cb)object0).V(1031258776);
                boolean z1 = ((cb)object0).h(((Hr)aL0));
                boolean z2 = ((cb)object0).g(z);
                Ga ga0 = ((cb)object0).L();
                if(z1 || z2 || ga0 == Xa.a) {
                    ga0 = new Ga(((Hr)aL0), z, null);
                    ((cb)object0).h0(ga0);
                }
                ((cb)object0).r(false);
                qJ.f(((cb)object0), ga0, boolean0);
                Fr.o(((Boolean)ws0.getValue()).booleanValue(), CM.j(((cb)object0), 1390910566, new Ha(((Hr)aL0), 1)), ((cb)object0), 0x30);
                return pJ0;
            }
            case 1: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Ik.y(), null, null, 0L, ((cb)object0), 0x30, 12);
                return pJ0;
            }
            case 2: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Requesting Scope", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 3: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(CM.v(), null, null, ((Q9)((cb)object0).k(R9.a)).w, ((cb)object0), 0x30, 4);
                return pJ0;
            }
            case 4: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Version Incompatibility", null, ((Q9)((cb)object0).k(R9.a)).w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFA);
                return pJ0;
            }
            case 5: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("OS Version", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 6: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("6-digit format (e.g., 140000 for Android 14, 81000 for 8.1)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 7: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("OS Patch Level", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 8: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Format: YYYYMM (e.g., 202410)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 9: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Vendor Patch Level", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 10: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Format: YYYYMMDD (e.g., 20241005)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 11: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Boot Patch Level", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 12: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Format: YYYYMMDD (e.g., 20241001)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 13: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Device Brand", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 14: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("e.g., OnePlus, Samsung", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 15: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Device Manufacturer", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 16: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Device Model", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 17: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Device Product", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 18: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Device Name", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 19: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Verified Boot Key", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 20: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Verified Boot Hash", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 21: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Fd.w(), "Close", null, ((Q9)((cb)object0).k(R9.a)).s, ((cb)object0), 0x30, 4);
                return pJ0;
            }
            case 22: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Search packages", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((cb)object0), 6, 0, 0x1FFFE);
                return pJ0;
            }
            case 23: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(pl.z(), "Search", null, 0L, ((cb)object0), 0x30, 12);
                return pJ0;
            }
            case 24: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Fd.w(), "Clear search", null, 0L, ((cb)object0), 0x30, 12);
                return pJ0;
            }
            case 25: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Pr.q(), null, c.l(gs0, 16.0f), 0L, ((cb)object0), 0x1B0, 8);
                return pJ0;
            }
            case 26: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Pr.q(), null, c.l(gs0, 16.0f), 0L, ((cb)object0), 0x1B0, 8);
                return pJ0;
            }
            case 27: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Fk.a(Pr.q(), null, c.l(gs0, 16.0f), 0L, ((cb)object0), 0x1B0, 8);
                return pJ0;
            }
            case 28: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Ok ok0 = pl.c;
                if(ok0 == null) {
                    Nk nk0 = new Nk("Filled.Refresh");
                    GE gE0 = new GE(M9.b);
                    aw aw0 = new aw(0);
                    aw0.g(17.65f, 6.35f);
                    aw0.b(16.200001f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
                    aw0.c(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
                    aw0.i(3.57f, 8.0f, 7.99f, 8.0f);
                    aw0.c(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
                    aw0.d(-2.08f);
                    aw0.c(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
                    aw0.c(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                    aw0.i(2.69f, -6.0f, 6.0f, -6.0f);
                    aw0.c(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                    aw0.e(13.0f, 11.0f);
                    aw0.d(7.0f);
                    aw0.j(4.0f);
                    aw0.f(-2.35f, 2.35f);
                    aw0.a();
                    Nk.a(nk0, aw0.a, gE0);
                    ok0 = nk0.b();
                    pl.c = ok0;
                }
                long v = ((Q9)((cb)object0).k(R9.a)).s;
                Fk.a(ok0, "Refresh revocation status", c.l(gs0, 20.0f), v, ((cb)object0), 0x1B0, 0);
                return pJ0;
            }
            default: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                kI.b("Certificate Details", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((EJ)((cb)object0).k(FJ.a)).g, ((cb)object0), 6, 0, 0xFFFE);
                return pJ0;
            }
        }
    }
}

