public abstract class Qi {
    public static volatile NE a;
    public static final Object[] b;
    public static final float c;

    static {
        Qi.a = new NE();
        Object[] arr_object = new Object[0];
        Qi.b = arr_object;
        Qi.c = 1.05f;
        synchronized(arr_object) {
            Qi.a.c(0x73, new Ri(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.799999f, 21.799999f, 25.200001f, 30.0f, 100.0f}));
            Qi.a.c(130, new Ri(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.799999f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            Qi.a.c(150, new Ri(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            Qi.a.c(180, new Ri(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.799999f, 32.799999f, 34.799999f, 100.0f}));
            Qi.a.c(200, new Ri(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        float f = ((float)Qi.a.z[0]) / 100.0f - 0.02f;
        Qi.c = f;
        if(f <= 1.0f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static Pi a(float f) {
        Pi pi3;
        if(f >= Qi.c) {
            Pi pi0 = (Pi)Qi.a.b(((int)(f * 100.0f)));
            if(pi0 != null) {
                return pi0;
            }
            int v1 = Lm.w(Qi.a.z, Qi.a.B, ((int)(f * 100.0f)));
            if(v1 >= 0) {
                return (Pi)Qi.a.A[v1];
            }
            int v2 = -(v1 + 1) - 1;
            if(v2 >= 0 && -(v1 + 1) < Qi.a.B) {
                float f1 = ((float)Qi.a.z[v2]) / 100.0f;
                float f2 = ((float)Qi.a.z[-(v1 + 1)]) / 100.0f;
                float f3 = Math.max(0.0f, Math.min(1.0f, (Float.compare(f1, f2) == 0 ? 0.0f : (f - f1) / (f2 - f1))));
                Pi pi1 = (Pi)Qi.a.A[v2];
                Pi pi2 = (Pi)Qi.a.A[-(v1 + 1)];
                float[] arr_f = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
                float[] arr_f1 = new float[9];
                for(int v = 0; v < 9; ++v) {
                    float f4 = arr_f[v];
                    float f5 = pi1.b(f4);
                    arr_f1[v] = (pi2.b(f4) - f5) * (f3 * 1.0f + 0.0f) + f5;
                }
                pi3 = new Ri(arr_f, arr_f1);
                Qi.b(f, ((Ri)pi3));
                return pi3;
            }
            pi3 = new Ri(new float[]{1.0f}, new float[]{f});
            Qi.b(f, ((Ri)pi3));
            return pi3;
        }
        return null;
    }

    public static void b(float f, Ri ri0) {
        synchronized(Qi.b) {
            NE nE0 = Qi.a.a();
            nE0.c(((int)(f * 100.0f)), ri0);
            Qi.a = nE0;
        }
    }
}

