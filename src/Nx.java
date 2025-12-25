import java.util.Enumeration;

public final class Nx extends o {
    public A1 A;
    public s B;
    public z C;
    public Vc D;
    public m z;

    public Nx(A1 a10, o o0) {
        this.z = new m(p6.a);
        this.A = a10;
        this.B = new dd(o0);
        this.C = null;
        this.D = null;
    }

    @Override  // g
    public final v d() {
        h h0 = new h(5);
        h0.a(this.z);
        h0.a(this.A);
        h0.a(this.B);
        z z0 = this.C;
        if(z0 != null) {
            h0.a(new U5(2, 0x80, 0, z0, 1));
        }
        Vc vc0 = this.D;
        if(vc0 != null) {
            h0.a(new U5(2, 0x80, 1, vc0, 1));
        }
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static Nx i(Object object0) {
        if(object0 instanceof Nx) {
            return (Nx)object0;
        }
        if(object0 != null) {
            y y0 = y.u(object0);
            Nx nx0 = new Nx();  // initializer: Ljava/lang/Object;-><init>()V
            Enumeration enumeration0 = y0.w();
            m m0 = m.r(enumeration0.nextElement());
            nx0.z = m0;
            int v = m0.v();
            if(v < 0 || v > 1) {
                throw new IllegalArgumentException("invalid version for private key info");
            }
            nx0.A = A1.i(enumeration0.nextElement());
            nx0.B = s.r(enumeration0.nextElement());
            for(int v1 = -1; enumeration0.hasMoreElements(); v1 = v2) {
                C c0 = (C)enumeration0.nextElement();
                int v2 = c0.B;
                if(v2 <= v1) {
                    throw new IllegalArgumentException("invalid optional field in private key info");
                }
                switch(v2) {
                    case 0: {
                        nx0.C = (z)z.B.k(c0, false);
                        break;
                    }
                    case 1: {
                        if(v < 1) {
                            throw new IllegalArgumentException("\'publicKey\' requires version v2(1) or later");
                        }
                        nx0.D = Vc.u(c0);
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("unknown optional field in private key info");
                    }
                }
            }
            return nx0;
        }
        return null;
    }
}

