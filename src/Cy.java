public final class Cy extends o {
    public A1 A;
    public m B;
    public m C;
    public static final A1 D;
    public static final A1 E;
    public static final m F;
    public static final m G;
    public A1 z;

    static {
        A1 a10 = new A1(Pt.e, bd.A);
        Cy.D = a10;
        Cy.E = new A1(yv.f, a10);
        Cy.F = new m(20L);
        Cy.G = new m(1L);
    }

    @Override  // g
    public final v d() {
        h h0 = new h(4);
        A1 a10 = this.z;
        if(!a10.equals(Cy.D)) {
            h0.a(new U5(true, 0, a10, 1));
        }
        A1 a11 = this.A;
        if(!a11.equals(Cy.E)) {
            h0.a(new U5(true, 1, a11, 1));
        }
        m m0 = this.B;
        if(!m0.n(Cy.F)) {
            h0.a(new U5(true, 2, m0, 1));
        }
        m m1 = this.C;
        if(!m1.n(Cy.G)) {
            h0.a(new U5(true, 3, m1, 1));
        }
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static Cy i(Object object0) {
        if(object0 instanceof Cy) {
            return (Cy)object0;
        }
        if(object0 != null) {
            y y0 = y.u(object0);
            Cy cy0 = new Cy();  // initializer: Ljava/lang/Object;-><init>()V
            cy0.z = Cy.D;
            cy0.A = Cy.E;
            cy0.B = Cy.F;
            cy0.C = Cy.G;
            for(int v = 0; v != y0.size(); ++v) {
                C c0 = (C)y0.v(v);
                int v1 = c0.B;
                b b0 = y.A;
                switch(v1) {
                    case 0: {
                        cy0.z = A1.i(((y)b0.k(c0, true)));
                        break;
                    }
                    case 1: {
                        cy0.A = A1.i(((y)b0.k(c0, true)));
                        break;
                    }
                    default: {
                        b b1 = m.B;
                        switch(v1) {
                            case 2: {
                                cy0.B = (m)b1.k(c0, true);
                                break;
                            }
                            case 3: {
                                cy0.C = (m)b1.k(c0, true);
                                break;
                            }
                            default: {
                                throw new IllegalArgumentException("unknown tag");
                            }
                        }
                    }
                }
            }
            return cy0;
        }
        return null;
    }
}

