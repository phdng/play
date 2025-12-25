public final class J8 extends K8 {
    public final Throwable a;

    public J8(Throwable throwable0) {
        this.a = throwable0;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof J8 && Jk.j(this.a, ((J8)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override  // K8
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}

