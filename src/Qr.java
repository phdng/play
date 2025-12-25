import java.util.Arrays;

public final class Qr {
    public final float[] a;

    public Qr(float[] arr_f) {
        this.a = arr_f;
    }

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(float[] arr_f, long v) {
        float f = Wt.d(v);
        float f1 = Wt.e(v);
        float f2 = 1.0f / (arr_f[7] * f1 + arr_f[3] * f + arr_f[15]);
        if(Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return pl.d((arr_f[4] * f1 + arr_f[0] * f + arr_f[12]) * f2, (arr_f[5] * f1 + arr_f[1] * f + arr_f[13]) * f2);
    }

    public static final void c(float[] arr_f, Ss ss0) {
        long v = Qr.b(arr_f, pl.d(ss0.a, ss0.b));
        long v1 = Qr.b(arr_f, pl.d(ss0.a, ss0.d));
        long v2 = Qr.b(arr_f, pl.d(ss0.c, ss0.b));
        long v3 = Qr.b(arr_f, pl.d(ss0.c, ss0.d));
        ss0.a = Math.min(Math.min(Wt.d(v), Wt.d(v1)), Math.min(Wt.d(v2), Wt.d(v3)));
        ss0.b = Math.min(Math.min(Wt.e(v), Wt.e(v1)), Math.min(Wt.e(v2), Wt.e(v3)));
        ss0.c = Math.max(Math.max(Wt.d(v), Wt.d(v1)), Math.max(Wt.d(v2), Wt.d(v3)));
        ss0.d = Math.max(Math.max(Wt.e(v), Wt.e(v1)), Math.max(Wt.e(v2), Wt.e(v3)));
    }

    public static final void d(float[] arr_f) {
        for(int v = 0; v < 4; ++v) {
            for(int v1 = 0; v1 < 4; ++v1) {
                arr_f[v1 * 4 + v] = v == v1 ? 1.0f : 0.0f;
            }
        }
    }

    public static final void e(float[] arr_f, float[] arr_f1) {
        float f = Lk.h(arr_f, 0, arr_f1, 0);
        float f1 = Lk.h(arr_f, 0, arr_f1, 1);
        float f2 = Lk.h(arr_f, 0, arr_f1, 2);
        float f3 = Lk.h(arr_f, 0, arr_f1, 3);
        float f4 = Lk.h(arr_f, 1, arr_f1, 0);
        float f5 = Lk.h(arr_f, 1, arr_f1, 1);
        float f6 = Lk.h(arr_f, 1, arr_f1, 2);
        float f7 = Lk.h(arr_f, 1, arr_f1, 3);
        float f8 = Lk.h(arr_f, 2, arr_f1, 0);
        float f9 = Lk.h(arr_f, 2, arr_f1, 1);
        float f10 = Lk.h(arr_f, 2, arr_f1, 2);
        float f11 = Lk.h(arr_f, 2, arr_f1, 3);
        float f12 = Lk.h(arr_f, 3, arr_f1, 0);
        float f13 = Lk.h(arr_f, 3, arr_f1, 1);
        float f14 = Lk.h(arr_f, 3, arr_f1, 2);
        float f15 = Lk.h(arr_f, 3, arr_f1, 3);
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        arr_f[3] = f3;
        arr_f[4] = f4;
        arr_f[5] = f5;
        arr_f[6] = f6;
        arr_f[7] = f7;
        arr_f[8] = f8;
        arr_f[9] = f9;
        arr_f[10] = f10;
        arr_f[11] = f11;
        arr_f[12] = f12;
        arr_f[13] = f13;
        arr_f[14] = f14;
        arr_f[15] = f15;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Qr && Jk.j(this.a, ((Qr)object0).a);
    }

    public static void f(float[] arr_f, float f, float f1) {
        float f2 = arr_f[8] * 0.0f + (arr_f[4] * f1 + arr_f[0] * f) + arr_f[12];
        float f3 = arr_f[9] * 0.0f + (arr_f[5] * f1 + arr_f[1] * f) + arr_f[13];
        float f4 = arr_f[10] * 0.0f + (arr_f[6] * f1 + arr_f[2] * f) + arr_f[14];
        float f5 = arr_f[11] * 0.0f + (arr_f[7] * f1 + arr_f[3] * f) + arr_f[15];
        arr_f[12] = f2;
        arr_f[13] = f3;
        arr_f[14] = f4;
        arr_f[15] = f5;
    }

    @Override
    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override
    public final String toString() {
        return vF.U(("\n            |" + this.a[0] + ' ' + this.a[1] + ' ' + this.a[2] + ' ' + this.a[3] + "|\n            |" + this.a[4] + ' ' + this.a[5] + ' ' + this.a[6] + ' ' + this.a[7] + "|\n            |" + this.a[8] + ' ' + this.a[9] + ' ' + this.a[10] + ' ' + this.a[11] + "|\n            |" + this.a[12] + ' ' + this.a[13] + ' ' + this.a[14] + ' ' + this.a[15] + "|\n        "));
    }
}

