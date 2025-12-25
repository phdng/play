public final class Lh {
    public final float a;
    public final float b;

    public Lh(float f, se se0) {
        this.a = f;
        this.b = se0.a() * 51890.199219f;
    }

    public final Kh a(float f) {
        double f1 = this.b(f);
        return new Kh(f, ((float)(Math.exp(((double)Mh.a) / (((double)Mh.a) - 1.0) * f1) * ((double)(this.a * this.b)))), ((long)(Math.exp(f1 / (((double)Mh.a) - 1.0)) * 1000.0)));
    }

    public final double b(float f) {
        return Math.log(((double)(Math.abs(f) * 0.35f)) / ((double)(this.a * this.b)));
    }
}

