public final class Qc implements cg {
    public final float a;
    public final float b;

    public Qc(float f, float f1) {
        this.a = f;
        this.b = f1;
        if(Float.isNaN(f) || Float.isNaN(f1)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", 0.0, " + f1 + ", 1.0.").toString());
        }
    }

    @Override  // cg
    public final float a(float f) {
        float f3;
        if(f > 0.0f && f < 1.0f) {
            float f1 = 0.0f;
            float f2 = 1.0f;
            while(true) {
                f3 = (f1 + f2) / 2.0f;
                float f4 = Qc.b(this.a, this.b, f3);
                if(Math.abs(f - f4) < 0.001f) {
                    break;
                }
                if(f4 < f) {
                    f1 = f3;
                }
                else {
                    f2 = f3;
                }
            }
            return Qc.b(0.0f, 1.0f, f3);
        }
        return f;
    }

    public static float b(float f, float f1, float f2) {
        return f2 * f2 * f2 + (3.0f * f1 * (1.0f - f2) * f2 * f2 + f * 3.0f * (1.0f - f2) * (1.0f - f2) * f2);
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Qc && this.a == ((Qc)object0).a && this.b == ((Qc)object0).b;
    }

    @Override
    public final int hashCode() {
        return C4.a(this.b, C4.a(0.0f, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F) + 0x3F800000;
    }
}

