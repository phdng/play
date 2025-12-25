public final class Ed implements aA {
    public final int a;
    public static final Ed b;
    public static final Ed c;

    static {
        Ed.b = new Ed(0);
        Ed.c = new Ed(1);
    }

    public Ed(int v) {
        this.a = v;
        super();
    }

    @Override  // aA
    public final long a(cb cb0) {
        if(this.a != 0) {
            cb0.V(0x853EFFD2);
            long v = ((M9)cb0.k(Gb.a)).a;
            cb0.r(false);
            return v;
        }
        cb0.V(2042140174);
        Fd.E(M9.b);
        cb0.r(false);
        return M9.b;
    }

    @Override  // aA
    public final Nz b(cb cb0) {
        if(this.a != 0) {
            cb0.V(0x4CA33497);
            cb0.r(false);
            return qJ.A;
        }
        cb0.V(0x9EDAF9E9);
        Nz nz0 = ((double)Fd.E(M9.b)) > 0.5 ? bA.b : bA.c;
        cb0.r(false);
        return nz0;
    }
}

