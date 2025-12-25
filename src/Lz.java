import java.util.Arrays;

public final class Lz extends S9 {
    public final lL d;
    public final float e;
    public final float f;
    public final RI g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final df k;
    public final Kz l;
    public final Hz m;
    public final df n;
    public final Kz o;
    public final Hz p;
    public final boolean q;
    public static final Y9 r;

    static {
        Lz.r = new Y9(2);
    }

    public Lz(String s, float[] arr_f, lL lL0, double f, float f1, float f2, int v) {
        int v1 = Double.compare(f, 1.0);
        Y9 y90 = Lz.r;
        Y9 y91 = v1 == 0 ? y90 : new Iz(f, 0);
        if(v1 != 0) {
            y90 = new Iz(f, 1);
        }
        this(s, arr_f, lL0, null, y91, y90, f1, f2, new RI(f, 1.0, 0.0, 0.0, 0.0), v);
    }

    public Lz(String s, float[] arr_f, lL lL0, RI rI0, int v) {
        int v1 = Double.compare(rI0.f, 0.0);
        this(s, arr_f, lL0, null, (v1 != 0 || rI0.g != 0.0 ? new Jz(rI0, 1) : new Jz(rI0, 0)), (v1 != 0 || rI0.g != 0.0 ? new Jz(rI0, 3) : new Jz(rI0, 2)), 0.0f, 1.0f, rI0, v);
    }

    public Lz(String s, float[] arr_f, lL lL0, float[] arr_f1, df df0, df df1, float f, float f1, RI rI0, int v) {
        super(s, 0x300000000L, v);
        boolean z;
        this.d = lL0;
        this.e = f;
        this.f = f1;
        this.g = rI0;
        this.k = df0;
        this.l = new Kz(this, 1);
        this.m = new Hz(this, 0);
        this.n = df1;
        this.o = new Kz(this, 0);
        this.p = new Hz(this, 1);
        if(arr_f.length != 6 && arr_f.length != 9) {
            throw new IllegalArgumentException("The color space\'s primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if(f >= f1) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f1 + "; min must be strictly < max");
        }
        float[] arr_f2 = new float[6];
        if(arr_f.length == 9) {
            float f2 = arr_f[0];
            float f3 = arr_f[1];
            float f4 = f2 + f3 + arr_f[2];
            arr_f2[0] = f2 / f4;
            arr_f2[1] = f3 / f4;
            float f5 = arr_f[3];
            float f6 = arr_f[4];
            float f7 = f5 + f6 + arr_f[5];
            arr_f2[2] = f5 / f7;
            arr_f2[3] = f6 / f7;
            float f8 = arr_f[6];
            float f9 = arr_f[7];
            float f10 = f8 + f9 + arr_f[8];
            arr_f2[4] = f8 / f10;
            arr_f2[5] = f9 / f10;
        }
        else {
            System.arraycopy(arr_f, 0, arr_f2, 0, 6);
        }
        this.h = arr_f2;
        if(arr_f1 == null) {
            float f11 = arr_f2[0];
            float f12 = arr_f2[1];
            float f13 = arr_f2[2];
            float f14 = arr_f2[3];
            float f15 = arr_f2[4];
            float f16 = arr_f2[5];
            float f17 = (1.0f - f11) / f12;
            float f18 = f11 / f12;
            float f19 = f13 / f14 - f18;
            float f20 = lL0.a / lL0.b - f18;
            float f21 = (1.0f - f13) / f14 - f17;
            float f22 = f15 / f16 - f18;
            float f23 = (((1.0f - lL0.a) / lL0.b - f17) * f19 - f20 * f21) / (((1.0f - f15) / f16 - f17) * f19 - f21 * f22);
            float f24 = (f20 - f22 * f23) / f19;
            float f25 = 1.0f - f24 - f23;
            this.i = new float[]{f25 / f12 * f11, f25, (1.0f - f11 - f12) * (f25 / f12), f24 / f14 * f13, f24, (1.0f - f13 - f14) * (f24 / f14), f23 / f16 * f15, f23, (1.0f - f15 - f16) * (f23 / f16)};
        }
        else if(arr_f1.length == 9) {
            this.i = arr_f1;
        }
        else {
            throw new IllegalArgumentException("Transform must have 9 entries! Has " + arr_f1.length);
        }
        this.j = Wl.F(this.i);
        if(v == 0) {
            z = true;
        }
        else {
            float[] arr_f3 = Z9.a;
            if(arr_f2 != arr_f3) {
                for(int v1 = 0; v1 < 6; ++v1) {
                    if(Float.compare(arr_f2[v1], arr_f3[v1]) != 0 && Math.abs(arr_f2[v1] - arr_f3[v1]) > 0.001f) {
                        z = false;
                        this.q = z;
                        return;
                    }
                }
            }
            if(Wl.u(lL0, Lm.j) && f == 0.0f && f1 == 1.0f) {
                z = true;
                Lz lz0 = Z9.c;
                for(double f26 = 0.0; true; f26 += 0.003922) {
                    if(f26 > 1.0) {
                        this.q = z;
                        return;
                    }
                    if(Math.abs(df0.a(f26) - lz0.k.a(f26)) > 0.001 || Math.abs(df1.a(f26) - lz0.n.a(f26)) > 0.001) {
                        break;
                    }
                }
            }
            z = false;
        }
        this.q = z;
    }

    @Override  // S9
    public final float a(int v) {
        return this.f;
    }

    @Override  // S9
    public final float b(int v) {
        return this.e;
    }

    @Override  // S9
    public final boolean c() {
        return this.q;
    }

    @Override  // S9
    public final long d(float f, float f1, float f2) {
        float f3 = (float)this.p.a(((double)f));
        float f4 = (float)this.p.a(((double)f1));
        float f5 = (float)this.p.a(((double)f2));
        return ((long)Float.floatToRawIntBits(Wl.K(this.i, f3, f4, f5))) << 0x20 | ((long)Float.floatToRawIntBits(Wl.L(this.i, f3, f4, f5))) & 0xFFFFFFFFL;
    }

    @Override  // S9
    public final float e(float f, float f1, float f2) {
        float f3 = (float)this.p.a(((double)f));
        float f4 = (float)this.p.a(((double)f1));
        float f5 = (float)this.p.a(((double)f2));
        return Wl.M(this.i, f3, f4, f5);
    }

    @Override  // S9
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(Lz.class != class0 || !super.equals(object0)) {
                return false;
            }
            if(Float.compare(((Lz)object0).e, this.e) != 0) {
                return false;
            }
            if(Float.compare(((Lz)object0).f, this.f) != 0) {
                return false;
            }
            if(!Jk.j(this.d, ((Lz)object0).d)) {
                return false;
            }
            if(!Arrays.equals(this.h, ((Lz)object0).h)) {
                return false;
            }
            RI rI0 = ((Lz)object0).g;
            RI rI1 = this.g;
            if(rI1 != null) {
                return Jk.j(rI1, rI0);
            }
            if(rI0 == null) {
                return true;
            }
            return Jk.j(this.k, ((Lz)object0).k) ? Jk.j(this.n, ((Lz)object0).n) : false;
        }
        return false;
    }

    @Override  // S9
    public final long f(float f, float f1, float f2, float f3, S9 s90) {
        float f4 = Wl.K(this.j, f, f1, f2);
        float f5 = Wl.L(this.j, f, f1, f2);
        float f6 = Wl.M(this.j, f, f1, f2);
        return Fd.a(((float)this.m.a(((double)f4))), ((float)this.m.a(((double)f5))), ((float)this.m.a(((double)f6))), f3, s90);
    }

    @Override  // S9
    public final int hashCode() {
        int v = super.hashCode();
        int v1 = this.d.hashCode();
        int v2 = Arrays.hashCode(this.h);
        int v3 = 0;
        int v4 = Float.compare(this.e, 0.0f) == 0 ? 0 : Float.floatToIntBits(this.e);
        int v5 = this.f == 0.0f ? 0 : Float.floatToIntBits(this.f);
        RI rI0 = this.g;
        if(rI0 != null) {
            v3 = rI0.hashCode();
        }
        int v6 = (((v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + v4) * 0x1F + v5) * 0x1F + v3;
        return rI0 == null ? this.n.hashCode() + (this.k.hashCode() + v6 * 0x1F) * 0x1F : v6;
    }
}

