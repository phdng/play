import java.util.ArrayList;

public abstract class C8 implements kj {
    public final int A;
    public final int B;
    public final Sh C;
    public final xc z;

    public C8(Sh sh0, xc xc0, int v, int v1) {
        this.z = xc0;
        this.A = v;
        this.B = v1;
        this.C = sh0;
    }

    public abstract C8 a(xc arg1, int arg2, int arg3);

    @Override  // Sh
    public final Object b(Th th0, Pb pb0) {
        PJ pJ1;
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        if(this.A == -3) {
            xc xc0 = pb0.i();
            xc xc1 = xc0.q(this.z);
            if(Jk.j(xc1, xc0)) {
                pJ1 = this.e(th0, pb0);
                return pJ1 == fc0 ? pJ1 : pJ0;
            }
            if(Jk.j(xc1.c(B1.N), xc0.c(B1.N))) {
                xc xc2 = pb0.i();
                if(!(th0 instanceof KC ? true : th0 instanceof Mt)) {
                    th0 = new w4(th0, xc2);
                }
                B8 b80 = new B8(this, null);
                pJ1 = Fd.P(xc1, th0, xc1.p(0, zC.K), b80, pb0);
                if(pJ1 != fc0) {
                    pJ1 = pJ0;
                }
                return pJ1 == fc0 ? pJ1 : pJ0;
            }
        }
        pJ1 = Lm.B(new z8(th0, this, null), pb0);
        if(pJ1 != fc0) {
            pJ1 = pJ0;
        }
        return pJ1 == fc0 ? pJ1 : pJ0;
    }

    public Sh c() {
        return null;
    }

    @Override  // kj
    public final Sh d(xc xc0, int v, int v1) {
        xc xc1 = this.z;
        xc xc2 = xc0.q(xc1);
        int v2 = this.B;
        int v3 = this.A;
        if(v1 == 1) {
            if(v3 != -3) {
                if(v == -3) {
                    v = v3;
                }
                else if(v3 != -2) {
                    if(v == -2) {
                        v = v3;
                    }
                    else {
                        v += v3;
                        if(v < 0) {
                            v = 0x7FFFFFFF;
                        }
                    }
                }
            }
            v1 = v2;
        }
        return !Jk.j(xc2, xc1) || v != v3 || v1 != v2 ? this.a(xc2, v, v1) : this;
    }

    public abstract Object e(Th arg1, Pb arg2);

    public final String f() {
        String s;
        ArrayList arrayList0 = new ArrayList(4);
        xc xc0 = this.z;
        if(xc0 != Hg.z) {
            arrayList0.add("context=" + xc0);
        }
        int v = this.A;
        if(v != -3) {
            arrayList0.add("capacity=" + v);
        }
        int v1 = this.B;
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    s = "DROP_OLDEST";
                    break;
                }
                case 3: {
                    s = "DROP_LATEST";
                    break;
                }
                default: {
                    s = "null";
                }
            }
            arrayList0.add("onBufferOverflow=" + s);
        }
        return this.getClass().getSimpleName() + '[' + F9.T(arrayList0, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final String toString() {
        return this.C + " -> " + this.f();
    }
}

