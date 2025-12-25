public final class Mo extends bn implements Zi {
    public final int A;
    public final int B;

    public Mo(int v, int v1) {
        this.A = v;
        this.B = v1;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        return new Ko(this.A, this.B);
    }
}

