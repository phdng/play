public final class Dg implements Xk {
    public final boolean z;

    public Dg(boolean z) {
        this.z = z;
    }

    @Override  // Xk
    public final boolean b() {
        return this.z;
    }

    @Override  // Xk
    public final Kt f() {
        return null;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final String toString() {
        return "Empty{" + (this.z ? "Active" : "New") + '}';
    }
}

