import java.util.LinkedHashMap;

public final class Ai extends ke implements gi, gn, vC, vj {
    public ti O;
    public final Ci P;
    public final yi Q;
    public final Bi R;
    public final Ei S;
    public final W6 T;
    public final X6 U;

    public Ai(Ns ns0) {
        Ci ci0 = new Ci();  // initializer: Lis;-><init>()V
        new LinkedHashMap();
        this.D0(ci0);
        this.P = ci0;
        yi yi0 = new yi();  // initializer: Lis;-><init>()V
        yi0.M = ns0;
        this.D0(yi0);
        this.Q = yi0;
        Bi bi0 = new Bi();  // initializer: Lis;-><init>()V
        this.D0(bi0);
        this.R = bi0;
        Ei ei0 = new Ei();  // initializer: Lis;-><init>()V
        this.D0(ei0);
        this.S = ei0;
        W6 w60 = new W6();
        this.T = w60;
        X6 x60 = new X6(w60);
        this.D0(x60);
        this.U = x60;
    }

    @Override  // vj
    public final void E(Jt jt0) {
        this.S.E(jt0);
    }

    @Override  // vC
    public final void q0(tC tC0) {
        this.P.q0(tC0);
    }

    @Override  // gi
    public final void s(ti ti0) {
        if(!Jk.j(this.O, ti0)) {
            boolean z = ti0.a();
            eo eo0 = null;
            if(z) {
                qJ.O(this.s0(), null, 0, new zi(this, null), 3);
            }
            if(this.L) {
                Jk.E(this);
            }
            yi yi0 = this.Q;
            Ns ns0 = yi0.M;
            if(ns0 != null) {
                if(z) {
                    hi hi0 = yi0.N;
                    if(hi0 != null) {
                        yi0.D0(ns0, new ii(hi0));
                        yi0.N = null;
                    }
                    hi hi1 = new hi();  // initializer: Ljava/lang/Object;-><init>()V
                    yi0.D0(ns0, hi1);
                    yi0.N = hi1;
                }
                else {
                    hi hi2 = yi0.N;
                    if(hi2 != null) {
                        yi0.D0(ns0, new ii(hi2));
                        yi0.N = null;
                    }
                }
            }
            Ei ei0 = this.S;
            if(z != ei0.M) {
                if(!z) {
                    bj bj0 = ei0.L ? ((bj)ei0.n(Di.a)) : null;
                    if(bj0 != null) {
                        bj0.n(null);
                    }
                }
                else if(ei0.N != null && ei0.N.H0().L) {
                    bj bj1 = ei0.L ? ((bj)ei0.n(Di.a)) : null;
                    if(bj1 != null) {
                        bj1.n(ei0.N);
                    }
                }
                ei0.M = z;
            }
            Bi bi0 = this.R;
            if(z) {
                bi0.getClass();
                az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
                ol.H(bi0, new j2(az0, 8, bi0));
                eo eo1 = (eo)az0.z;
                if(eo1 != null) {
                    eo1.a();
                    eo0 = eo1;
                }
                bi0.M = eo0;
            }
            else {
                eo eo2 = bi0.M;
                if(eo2 != null) {
                    eo2.b();
                }
                bi0.M = null;
            }
            bi0.N = z;
            this.P.M = z;
            this.O = ti0;
        }
    }

    @Override  // gn
    public final void u(in in0) {
        this.U.N = in0;
    }
}

