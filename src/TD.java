public final class Td implements Rr {
    public final Rr A;
    public final int B;
    public final int C;
    public final int z;

    public Td(Rr rr0, int v, int v1, int v2) {
        this.z = v2;
        this.A = rr0;
        this.B = v;
        this.C = v1;
        super();
    }

    @Override  // Rr
    public final int A(int v) {
        switch(this.z) {
            case 0: {
                return this.A.A(v);
            }
            case 1: {
                return this.A.A(v);
            }
            default: {
                return this.A.A(v);
            }
        }
    }

    @Override  // Rr
    public final int M(int v) {
        switch(this.z) {
            case 0: {
                return this.A.M(v);
            }
            case 1: {
                return this.A.M(v);
            }
            default: {
                return this.A.M(v);
            }
        }
    }

    @Override  // Rr
    public final int P(int v) {
        switch(this.z) {
            case 0: {
                return this.A.P(v);
            }
            case 1: {
                return this.A.P(v);
            }
            default: {
                return this.A.P(v);
            }
        }
    }

    @Override  // Rr
    public final Sw b(long v) {
        switch(this.z) {
            case 0: {
                int v5 = 0x7FFF;
                int v6 = this.B;
                Rr rr1 = this.A;
                if(this.C == 1) {
                    int v7 = v6 == 2 ? rr1.M(xb.g(v)) : rr1.A(xb.g(v));
                    if(xb.c(v)) {
                        v5 = xb.g(v);
                    }
                    return new Ih(v7, v5, 0);
                }
                int v8 = v6 == 2 ? rr1.e(xb.h(v)) : rr1.P(xb.h(v));
                if(xb.d(v)) {
                    v5 = xb.h(v);
                }
                return new Ih(v5, v8, 0);
            }
            case 1: {
                int v9 = 0x7FFF;
                int v10 = this.B;
                Rr rr2 = this.A;
                if(this.C == 1) {
                    int v11 = v10 == 2 ? rr2.M(xb.g(v)) : rr2.A(xb.g(v));
                    if(xb.c(v)) {
                        v9 = xb.g(v);
                    }
                    return new Ih(v11, v9, 1);
                }
                int v12 = v10 == 2 ? rr2.e(xb.h(v)) : rr2.P(xb.h(v));
                if(xb.d(v)) {
                    v9 = xb.h(v);
                }
                return new Ih(v9, v12, 1);
            }
            default: {
                int v1 = 0x7FFF;
                int v2 = this.B;
                Rr rr0 = this.A;
                if(this.C == 1) {
                    int v3 = v2 == 2 ? rr0.M(xb.g(v)) : rr0.A(xb.g(v));
                    if(xb.c(v)) {
                        v1 = xb.g(v);
                    }
                    return new Ih(v3, v1, 2);
                }
                int v4 = v2 == 2 ? rr0.e(xb.h(v)) : rr0.P(xb.h(v));
                if(xb.d(v)) {
                    v1 = xb.h(v);
                }
                return new Ih(v1, v4, 2);
            }
        }
    }

    @Override  // Rr
    public final int e(int v) {
        switch(this.z) {
            case 0: {
                return this.A.e(v);
            }
            case 1: {
                return this.A.e(v);
            }
            default: {
                return this.A.e(v);
            }
        }
    }

    @Override  // Rr
    public final Object q() {
        switch(this.z) {
            case 0: {
                return this.A.q();
            }
            case 1: {
                return this.A.q();
            }
            default: {
                return this.A.q();
            }
        }
    }
}

