public final class Iz implements df {
    public final int a;
    public final double b;

    public Iz(double f, int v) {
        this.a = v;
        this.b = f;
        super();
    }

    @Override  // df
    public final double a(double f) {
        if(this.a != 0) {
            if(f < 0.0) {
                f = 0.0;
            }
            return Math.pow(f, this.b);
        }
        if(f < 0.0) {
            f = 0.0;
        }
        return Math.pow(f, 1.0 / this.b);
    }
}

