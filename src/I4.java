public final class I4 extends M4 {
    public float a;

    public I4(float f) {
        this.a = f;
    }

    @Override  // M4
    public final float a(int v) {
        return v == 0 ? this.a : 0.0f;
    }

    @Override  // M4
    public final int b() {
        return 1;
    }

    @Override  // M4
    public final M4 c() {
        return new I4(0.0f);
    }

    @Override  // M4
    public final void d() {
        this.a = 0.0f;
    }

    @Override  // M4
    public final void e(float f, int v) {
        if(v == 0) {
            this.a = f;
        }
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof I4 && ((I4)object0).a == this.a;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override
    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}

