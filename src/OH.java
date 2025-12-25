public interface Oh extends G4 {
    @Override  // G4
    default oK a(pJ pJ0) {
        return new Li(this);
    }

    float b(long arg1, float arg2, float arg3, float arg4);

    float c(long arg1, float arg2, float arg3, float arg4);

    long d(float arg1, float arg2, float arg3);

    default float e(float f, float f1, float f2) {
        return this.c(this.d(f, f1, f2), f, f1, f2);
    }
}

