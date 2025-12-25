public final class Nq implements Zi {
    public final Hr A;
    public final int z;

    public Nq(Hr hr0, int v) {
        this.z = v;
        this.A = hr0;
        super();
    }

    @Override  // Zi
    public final Object c() {
        switch(this.z) {
            case 0: {
                Boolean boolean0 = Boolean.valueOf(!((Boolean)this.A.p.getValue()).booleanValue());
                this.A.p.i(null, boolean0);
                return PJ.a;
            }
            case 1: {
                this.A.r.getClass();
                this.A.r.i(null, Boolean.TRUE);
                return PJ.a;
            }
            case 2: {
                this.A.r.getClass();
                this.A.r.i(null, Boolean.FALSE);
                return PJ.a;
            }
            default: {
                this.A.b();
                return PJ.a;
            }
        }
    }
}

