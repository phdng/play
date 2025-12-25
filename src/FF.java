public final class Ff extends ke implements ib, wx {
    public ni O;
    public boolean P;
    public Ns Q;
    public OA R;
    public CB S;
    public AB T;
    public final U U;
    public final K V;
    public final uK W;
    public boolean X;
    public final eG Y;
    public final o7 Z;
    public xf a0;
    public pB b0;
    public Xu c0;
    public zf d0;
    public final Df e0;
    public final pf f0;

    public Ff(pB pB0, Xu xu0, boolean z, Ns ns0, OA oA0, CB cB0, AB aB0) {
        this.O = ni.e0;
        this.P = z;
        this.Q = ns0;
        this.R = oA0;
        this.S = cB0;
        this.T = aB0;
        this.U = new U(this, 0);
        this.V = new K(1, this);
        this.W = new uK();
        eG eG0 = new eG(new X(this, null));
        this.D0(eG0);
        this.Y = eG0;
        this.Z = Wl.a(0x7FFFFFFF, 0, 6);
        this.b0 = pB0;
        this.c0 = xu0;
        this.d0 = Lm.f;
        this.e0 = new Df(this);
        this.f0 = xu0 == Xu.z ? vf.b : vf.a;
    }

    public static final Object E0(Ff ff0, Ec ec0, Qb qb0) {
        Y y0;
        if(qb0 instanceof Y) {
            y0 = (Y)qb0;
            int v = y0.G;
            if((v & 0x80000000) == 0) {
                y0 = new Y(ff0, qb0);
            }
            else {
                y0.G = v ^ 0x80000000;
            }
        }
        else {
            y0 = new Y(ff0, qb0);
        }
        Object object0 = y0.E;
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(y0.G) {
            case 0: {
                Lk.M0(object0);
                xf xf0 = ff0.a0;
                if(xf0 == null) {
                    goto label_34;
                }
                else {
                    Ns ns0 = ff0.Q;
                    if(ns0 == null) {
                        ff0.a0 = null;
                        goto label_34;
                    }
                    else {
                        wf wf0 = new wf(xf0);
                        y0.C = ff0;
                        y0.D = ec0;
                        y0.G = 1;
                        if(ns0.a(wf0, y0) != fc0) {
                            ff0.a0 = null;
                            goto label_34;
                        }
                    }
                }
                break;
            }
            case 1: {
                ec0 = y0.D;
                ff0 = y0.C;
                Lk.M0(object0);
                ff0.a0 = null;
            label_34:
                AB aB0 = ff0.T;
                sK sK0 = new sK(sK.b);
                y0.C = null;
                y0.D = null;
                y0.G = 2;
                aB0.j(ec0, sK0, y0);
                if(pJ0 != fc0) {
                    return pJ0;
                }
                break;
            }
            case 2: {
                Lk.M0(object0);
                return pJ0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return fc0;
    }

    public static final Object F0(Ff ff0, Ec ec0, nf nf0, Qb qb0) {
        nf nf1;
        Ec ec1;
        xf xf2;
        Ff ff1;
        xf xf1;
        Z z0;
        if(qb0 instanceof Z) {
            z0 = (Z)qb0;
            int v = z0.I;
            if((v & 0x80000000) == 0) {
                z0 = new Z(ff0, qb0);
            }
            else {
                z0.I = v ^ 0x80000000;
            }
        }
        else {
            z0 = new Z(ff0, qb0);
        }
        Object object0 = z0.G;
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(z0.I) {
            case 0: {
                Lk.M0(object0);
                xf xf0 = ff0.a0;
                if(xf0 == null) {
                    goto label_32;
                }
                else {
                    Ns ns0 = ff0.Q;
                    if(ns0 == null) {
                        goto label_32;
                    }
                    else {
                        wf wf0 = new wf(xf0);
                        z0.C = ff0;
                        z0.D = ec0;
                        z0.E = nf0;
                        z0.I = 1;
                        if(ns0.a(wf0, z0) != fc0) {
                            goto label_32;
                        }
                    }
                }
                break;
            }
            case 1: {
                nf0 = z0.E;
                ec0 = z0.D;
                ff0 = z0.C;
                Lk.M0(object0);
            label_32:
                xf1 = new xf();  // initializer: Ljava/lang/Object;-><init>()V
                Ns ns1 = ff0.Q;
                if(ns1 == null) {
                    goto label_55;
                }
                else {
                    z0.C = ff0;
                    z0.D = ec0;
                    z0.E = nf0;
                    z0.F = xf1;
                    z0.I = 2;
                    if(ns1.a(xf1, z0) != fc0) {
                        ff1 = ff0;
                        xf2 = xf1;
                        ec1 = ec0;
                        nf1 = nf0;
                        goto label_51;
                    }
                }
                break;
            }
            case 2: {
                xf2 = z0.F;
                nf1 = z0.E;
                ec1 = z0.D;
                ff1 = z0.C;
                Lk.M0(object0);
            label_51:
                xf1 = xf2;
                ff0 = ff1;
                nf0 = nf1;
                ec0 = ec1;
            label_55:
                ff0.a0 = xf1;
                CB cB0 = ff0.S;
                Wt wt0 = new Wt(nf0.q);
                z0.C = null;
                z0.D = null;
                z0.E = null;
                z0.F = null;
                z0.I = 3;
                cB0.j(ec0, wt0, z0);
                if(pJ0 != fc0) {
                    return pJ0;
                }
                break;
            }
            case 3: {
                Lk.M0(object0);
                return pJ0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return fc0;
    }

    public static final Object G0(Ff ff0, Ec ec0, of of0, Qb qb0) {
        a0 a00;
        if(qb0 instanceof a0) {
            a00 = (a0)qb0;
            int v = a00.H;
            if((v & 0x80000000) == 0) {
                a00 = new a0(ff0, qb0);
            }
            else {
                a00.H = v ^ 0x80000000;
            }
        }
        else {
            a00 = new a0(ff0, qb0);
        }
        Object object0 = a00.F;
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(a00.H) {
            case 0: {
                Lk.M0(object0);
                xf xf0 = ff0.a0;
                if(xf0 == null) {
                    goto label_36;
                }
                else {
                    Ns ns0 = ff0.Q;
                    if(ns0 == null) {
                        ff0.a0 = null;
                        goto label_36;
                    }
                    else {
                        yf yf0 = new yf(xf0);
                        a00.C = ff0;
                        a00.D = ec0;
                        a00.E = of0;
                        a00.H = 1;
                        if(ns0.a(yf0, a00) != fc0) {
                            ff0.a0 = null;
                            goto label_36;
                        }
                    }
                }
                break;
            }
            case 1: {
                of0 = a00.E;
                ec0 = a00.D;
                ff0 = a00.C;
                Lk.M0(object0);
                ff0.a0 = null;
            label_36:
                AB aB0 = ff0.T;
                sK sK0 = new sK(of0.q);
                a00.C = null;
                a00.D = null;
                a00.E = null;
                a00.H = 2;
                aB0.j(ec0, sK0, a00);
                if(pJ0 != fc0) {
                    return pJ0;
                }
                break;
            }
            case 2: {
                Lk.M0(object0);
                return pJ0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return fc0;
    }

    public final void H0() {
        xf xf0 = this.a0;
        if(xf0 != null) {
            Ns ns0 = this.Q;
            if(ns0 != null) {
                ns0.b(new wf(xf0));
            }
            this.a0 = null;
        }
    }

    @Override  // wx
    public final void W() {
        this.Y.W();
    }

    @Override  // wx
    public final void i0(mx mx0, nx nx0, long v) {
        this.Y.i0(mx0, nx0, v);
    }

    @Override  // is
    public final void x0() {
        this.X = false;
        this.H0();
    }
}

