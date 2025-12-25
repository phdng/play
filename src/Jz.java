public final class Jz implements df {
    public final int a;
    public final RI b;

    public Jz(RI rI0, int v) {
        this.a = v;
        this.b = rI0;
        super();
    }

    @Override  // df
    public final double a(double f) {
        switch(this.a) {
            case 0: {
                double f1 = this.b.d;
                return f >= this.b.e * f1 ? (Math.pow(f, 1.0 / this.b.a) - this.b.c) / this.b.b : f / f1;
            }
            case 1: {
                double f2 = this.b.d;
                return f >= this.b.e * f2 ? (Math.pow(f - this.b.f, 1.0 / this.b.a) - this.b.c) / this.b.b : (f - this.b.g) / f2;
            }
            case 2: {
                return f >= this.b.e ? Math.pow(this.b.b * f + this.b.c, this.b.a) : f * this.b.d;
            }
            default: {
                return f >= this.b.e ? Math.pow(this.b.b * f + this.b.c, this.b.a) + this.b.f : this.b.g + this.b.d * f;
            }
        }
    }
}

