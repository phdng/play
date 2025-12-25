public final class Ll extends Jl {
    public static final Ll C;

    static {
        Ll.C = new Ll(1, 0, 1);  // initializer: LJl;-><init>(III)V
    }

    // Deobfuscation rating: LOW(30)
    @Override  // Jl
    public final boolean equals(Object object0) {
        return object0 instanceof Ll && (this.isEmpty() && ((Ll)object0).isEmpty() || this.z == ((Ll)object0).z && this.A == ((Ll)object0).A);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Jl
    public final int hashCode() {
        return this.isEmpty() ? -1 : this.z * 0x1F + this.A;
    }

    @Override  // Jl
    public final boolean isEmpty() {
        return this.z > this.A;
    }

    @Override  // Jl
    public final String toString() {
        return this.z + ".." + this.A;
    }
}

