public final class Ss {
    public float a;
    public float b;
    public float c;
    public float d;

    public final void a(float f, float f1, float f2, float f3) {
        this.a = Math.max(f, this.a);
        this.b = Math.max(f1, this.b);
        this.c = Math.min(f2, this.c);
        this.d = Math.min(f3, this.d);
    }

    public final boolean b() {
        return this.a >= this.c || this.b >= this.d;
    }

    @Override
    public final String toString() {
        return "MutableRect(" + Pr.F(this.a) + ", " + Pr.F(this.b) + ", " + Pr.F(this.c) + ", " + Pr.F(this.d) + ')';
    }
}

