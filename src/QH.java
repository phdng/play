public final class Qh implements Oh {
    public final int a;
    public final int b;
    public final cg c;

    public Qh(int v, int v1, cg cg0) {
        this.a = v;
        this.b = v1;
        this.c = cg0;
    }

    @Override  // Oh
    public final float b(long v, float f, float f1, float f2) {
        long v1 = Lk.n0(v / 1000000L - ((long)this.b), 0L, this.a);
        float f3 = Lk.l0((this.a == 0 ? 1.0f : ((float)v1) / ((float)this.a)), 0.0f, 1.0f);
        float f4 = this.c.a(f3);
        return f1 * f4 + (1.0f - f4) * f;
    }

    @Override  // Oh
    public final float c(long v, float f, float f1, float f2) {
        long v1 = Lk.n0(v / 1000000L - ((long)this.b), 0L, this.a);
        int v2 = Long.compare(v1, 0L);
        if(v2 < 0) {
            return 0.0f;
        }
        if(v2 == 0) {
            return f2;
        }
        float f3 = this.b((v1 - 1L) * 1000000L, f, f1, f2);
        return (this.b(v1 * 1000000L, f, f1, f2) - f3) * 1000.0f;
    }

    @Override  // Oh
    public final long d(float f, float f1, float f2) {
        return ((long)(this.b + this.a)) * 1000000L;
    }
}

