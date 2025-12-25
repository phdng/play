public final class K4 extends M4 {
    public float a;
    public float b;
    public float c;

    public K4(float f, float f1, float f2) {
        this.a = f;
        this.b = f1;
        this.c = f2;
    }

    @Override  // M4
    public final float a(int v) {
        switch(v) {
            case 0: {
                return this.a;
            }
            case 1: {
                return this.b;
            }
            case 2: {
                return this.c;
            }
            default: {
                return 0.0f;
            }
        }
    }

    @Override  // M4
    public final int b() {
        return 3;
    }

    @Override  // M4
    public final M4 c() {
        return new K4(0.0f, 0.0f, 0.0f);
    }

    @Override  // M4
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override  // M4
    public final void e(float f, int v) {
        switch(v) {
            case 0: {
                this.a = f;
                return;
            }
            case 1: {
                this.b = f;
                return;
            }
            case 2: {
                this.c = f;
            }
        }
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof K4 && ((K4)object0).a == this.a && ((K4)object0).b == this.b && ((K4)object0).c == this.c;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.c) + C4.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F);
    }

    @Override
    public final String toString() {
        return "AnimationVector3D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c;
    }
}

