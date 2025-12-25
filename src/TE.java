public final class Te implements HA {
    public final mc a;
    public final IA b;

    public Te(IA iA0, mc mc0) {
        this.a = mc0;
        this.b = iA0;
    }

    @Override  // HA
    public final X4 a(String s, Zi zi0) {
        return this.b.a(s, zi0);
    }

    @Override  // HA
    public final boolean d(Object object0) {
        return this.b.d(object0);
    }

    @Override  // HA
    public final Object e(String s) {
        return this.b.e(s);
    }
}

