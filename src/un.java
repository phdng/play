public final class Un implements k6 {
    public final Vn a;
    public final az b;
    public final int c;

    public Un(Vn vn0, az az0, int v) {
        this.a = vn0;
        this.b = az0;
        this.c = v;
    }

    @Override  // k6
    public final boolean a() {
        return this.a.f(((Sn)this.b.z), this.c);
    }
}

