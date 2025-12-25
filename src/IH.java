public final class Ih extends Sw {
    public final int E;

    public Ih(int v, int v1, int v2) {
        this.E = v2;
        switch(v2) {
            case 1: {
                super();
                this.f0(((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20);
                return;
            }
            case 2: {
                super();
                this.f0(((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20);
                return;
            }
            default: {
                super();
                this.f0(((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20);
            }
        }
    }

    @Override  // Sw
    public final int V(ek ek0) {
        switch(this.E) {
            case 0: {
                return 0x80000000;
            }
            case 1: {
                return 0x80000000;
            }
            default: {
                return 0x80000000;
            }
        }
    }

    @Override  // Sw
    public final void b0(long v, float f, bj bj0) {
    }

    private final void h0(long v, float f, bj bj0) {
    }

    private final void i0(long v, float f, bj bj0) {
    }

    private final void o0(long v, float f, bj bj0) {
    }
}

