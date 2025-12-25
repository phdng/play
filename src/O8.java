public final class O8 extends M8 {
    static {
        new O8('\u0001', '\u0000');  // initializer: LM8;-><init>(CC)V
    }

    // Deobfuscation rating: LOW(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof O8 && (Jk.n(this.z, this.A) > 0 && Jk.n(((O8)object0).z, ((O8)object0).A) > 0 || this.z == ((O8)object0).z && this.A == ((O8)object0).A);
    }

    @Override
    public final int hashCode() {
        return Jk.n(this.z, this.A) <= 0 ? this.z * 0x1F + this.A : -1;
    }

    @Override
    public final String toString() {
        return this.z + ".." + this.A;
    }
}

