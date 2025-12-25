public final class Ph implements Oh {
    public final float a;
    public final PE b;

    public Ph(float f, float f1, float f2) {
        this.a = f2;
        PE pE0 = new PE();  // initializer: Ljava/lang/Object;-><init>()V
        pE0.a = 1.0f;
        pE0.b = 7.071068;
        pE0.g = 1.0f;
        if(f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        pE0.g = f;
        pE0.b = Math.sqrt(f1);
        pE0.c = false;
        this.b = pE0;
    }

    @Override  // Oh
    public final float b(long v, float f, float f1, float f2) {
        this.b.a = f1;
        return Float.intBitsToFloat(((int)(this.b.a(f, f2, v / 1000000L) >> 0x20)));
    }

    @Override  // Oh
    public final float c(long v, float f, float f1, float f2) {
        this.b.a = f1;
        return Float.intBitsToFloat(((int)(this.b.a(f, f2, v / 1000000L) & 0xFFFFFFFFL)));
    }

    @Override  // Oh
    public final long d(float f, float f1, float f2) {
        double f40;
        double f23;
        double f22;
        double f21;
        double f3 = this.b.b;
        float f4 = this.b.g;
        double f5 = (double)(((float)(f3 * f3)));
        double f6 = (double)(f2 / this.a);
        double f7 = (double)((f - f1) / this.a);
        double f8 = ((double)f4) * 2.0 * Math.sqrt(f5);
        double f9 = f8 * f8 - f5 * 4.0;
        int v = Double.compare(f9, 0.0);
        pa pa0 = v >= 0 ? new pa(Math.sqrt(f9), 0.0) : new pa(0.0, Math.sqrt(Math.abs(f9)));
        pa0.a = (pa0.a + -f8) * 0.5;
        pa0.b *= 0.5;
        pa pa1 = v >= 0 ? new pa(Math.sqrt(f9), 0.0) : new pa(0.0, Math.sqrt(Math.abs(f9)));
        pa1.a = (pa1.a * -1.0 + -f8) * 0.5;
        pa1.b *= -0.5;
        int v1 = Double.compare(f7, 0.0);
        if(v1 == 0 && f6 == 0.0) {
            return 0L;
        }
        if(v1 < 0) {
            f6 = -f6;
        }
        double f10 = 1.0;
        double f11 = Math.abs(f7);
        if(((double)f4) > 1.0) {
            double f12 = pa0.a;
            double f13 = pa1.a;
            double f14 = f12 - f13;
            double f15 = (f12 * f11 - f6) / f14;
            double f16 = f11 - f15;
            double f17 = Math.log(Math.abs(1.0 / f16)) / f12;
            double f18 = Math.log(Math.abs(1.0 / f15)) / f13;
            if(Double.isInfinite(f17) || Double.isNaN(f17)) {
                f17 = f18;
            }
            else if(!Double.isInfinite(f18) && !Double.isNaN(f18)) {
                f17 = Math.max(f17, f18);
            }
            double f19 = f16 * f12;
            double f20 = Math.log(f19 / (-f15 * f13)) / (f13 - f12);
            if(Double.isNaN(f20) || f20 <= 0.0) {
                f21 = f16;
                f22 = -1.0;
                f23 = f17;
            }
            else if(f20 <= 0.0 || -(Math.exp(f20 * f13) * f15 + Math.exp(f12 * f20) * f16) >= 1.0) {
                f22 = 1.0;
                f21 = f16;
                f23 = Math.log(-(f15 * f13 * f13) / (f19 * f12)) / f14;
            }
            else {
                f23 = f15 <= 0.0 || f16 >= 0.0 ? f17 : 0.0;
                f22 = -1.0;
                f21 = f16;
            }
            double f24 = f15 * f13;
            if(Math.abs(Math.exp(f13 * f23) * f24 + Math.exp(f12 * f23) * f19) >= 0.0001) {
                int v2 = 0;
                double f25 = 1.797693E+308;
                while(f25 > 0.001 && v2 < 100) {
                    ++v2;
                    double f26 = f23 - (Math.exp(f13 * f23) * f15 + Math.exp(f12 * f23) * f21 + f22) / (Math.exp(f13 * f23) * f24 + Math.exp(f12 * f23) * f19);
                    f25 = Math.abs(f23 - f26);
                    f23 = f26;
                }
                return ((long)(1000.0 * f23)) * 1000000L;
            }
        }
        else {
            if(((double)f4) < 1.0) {
                double f27 = pa0.a;
                double f28 = (f6 - f27 * f11) / pa0.b;
                return ((long)(1000.0 * (Math.log(1.0 / Math.sqrt(f28 * f28 + f11 * f11)) / f27))) * 1000000L;
            }
            double f29 = pa0.a;
            double f30 = f29 * f11;
            double f31 = f6 - f30;
            double f32 = Math.log(Math.abs(1.0 / f11)) / f29;
            double f33 = Math.log(Math.abs(1.0 / f31));
            double f34 = f33;
            for(int v3 = 0; v3 < 6; ++v3) {
                f34 = f33 - Math.log(Math.abs(f34 / f29));
            }
            double f35 = f34 / f29;
            if(Double.isInfinite(f32) || Double.isNaN(f32)) {
                f32 = f35;
            }
            else if(!Double.isInfinite(f35) && !Double.isNaN(f35)) {
                f32 = Math.max(f32, f35);
            }
            double f36 = -(f30 + f31) / (f29 * f31);
            double f37 = f29 * f36;
            double f38 = Math.exp(f37);
            double f39 = Math.exp(f37);
            if(Double.isNaN(f36) || f36 <= 0.0) {
                f10 = -1.0;
                f40 = f32;
            }
            else if(f36 > 0.0 && -(f39 * (f31 * f36) + f38 * f11) < 1.0) {
                f10 = -1.0;
                f40 = f31 >= 0.0 || f11 <= 0.0 ? f32 : 0.0;
            }
            else {
                f40 = -(2.0 / f29) - f11 / f31;
            }
            f23 = f40;
            int v4 = 0;
            double f41 = 1.797693E+308;
            while(f41 > 0.001 && v4 < 100) {
                ++v4;
                double f42 = f29 * f23;
                double f43 = f23 - (Math.exp(f42) * (f31 * f23 + f11) + f10) / (Math.exp(f42) * ((f42 + 1.0) * f31 + f30));
                f41 = Math.abs(f23 - f43);
                f23 = f43;
            }
        }
        return ((long)(1000.0 * f23)) * 1000000L;
    }

    @Override  // Oh
    public final float e(float f, float f1, float f2) {
        return 0.0f;
    }
}

