public final class Sk implements YE {
    public final boolean z;

    public Sk(boolean z) {
        this.z = z;
    }

    @Override  // YE
    public final Object getValue() {
        return Boolean.valueOf(this.z);
    }
}

