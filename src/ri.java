import java.util.Arrays;

public final class Ri implements Pi {
    public final float[] a;
    public final float[] b;

    static {
    }

    public Ri(float[] arr_f, float[] arr_f1) {
        if(arr_f.length != arr_f1.length || arr_f.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.a = arr_f;
        this.b = arr_f1;
    }

    @Override  // Pi
    public final float a(float f) {
        return h1.e(f, this.b, this.a);
    }

    @Override  // Pi
    public final float b(float f) {
        return h1.e(f, this.a, this.b);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Ri ? Arrays.equals(this.a, ((Ri)object0).a) && Arrays.equals(this.b, ((Ri)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        int v = Arrays.hashCode(this.a);
        return Arrays.hashCode(this.b) + v * 0x1F;
    }

    @Override
    public final String toString() {
        return "FontScaleConverter{fromSpValues=" + Arrays.toString(this.a) + ", toDpValues=" + Arrays.toString(this.b) + '}';
    }
}

