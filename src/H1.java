import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.util.Arrays;
import java.util.List;

public class h1 implements cD, d5, wc {
    public final int z;

    public h1() {
        this.z = 7;
        super();
        new zg();
        sD sD0 = new sD();  // initializer: Ljava/lang/Object;-><init>()V
        sD0.a = Wl.b;
        sD0.b = Wl.c;
        sD0.c = 0;
    }

    public h1(int v) {
        this.z = v;
        super();
    }

    @Override  // cD
    public Jk b(long v, jn jn0, se se0) {
        if(this.z != 11) {
            float f = (float)se0.g(x9.a);
            return new Yu(new Vy(-f, 0.0f, xD.d(v) + f, xD.b(v)));
        }
        float f1 = (float)se0.g(x9.a);
        return new Yu(new Vy(0.0f, -f1, xD.d(v), xD.b(v) + f1));
    }

    @Override  // d5
    public void c(Wr wr0, int v, int[] arr_v, int[] arr_v1) {
        if(this.z != 4) {
            e5.b(arr_v, arr_v1, false);
            return;
        }
        e5.c(v, arr_v, arr_v1, false);
    }

    public static final boolean d() {
        try {
            if(n2.T0 == null) {
                Class class0 = Class.forName("android.os.SystemProperties");
                n2.T0 = class0;
                n2.U0 = class0.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Boolean boolean0 = null;
            Object object0 = n2.U0 == null ? null : n2.U0.invoke(null, "debug.layout", Boolean.FALSE);
            if(object0 instanceof Boolean) {
                boolean0 = (Boolean)object0;
            }
            return boolean0 == null ? false : boolean0.booleanValue();
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    public static final float e(float f, float[] arr_f, float[] arr_f1) {
        float f5;
        float f1 = Math.abs(f);
        float f2 = Math.signum(f);
        int v = Arrays.binarySearch(arr_f, f1);
        if(v >= 0) {
            return f2 * arr_f1[v];
        }
        int v1 = -(v + 1) - 1;
        if(v1 >= arr_f.length - 1) {
            float f3 = arr_f[arr_f.length - 1];
            return f3 == 0.0f ? 0.0f : arr_f1[arr_f.length - 1] / f3 * f;
        }
        if(v1 == -1) {
            float f4 = arr_f[0];
            f5 = arr_f1[0];
            return 0.0f == f4 ? f2 * ((f5 - 0.0f) * 0.0f + 0.0f) : f2 * ((f5 - 0.0f) * Math.max(0.0f, Math.min(1.0f, (f1 - 0.0f) / (f4 - 0.0f))) + 0.0f);
        }
        float f6 = arr_f[v1];
        float f7 = arr_f[-(v + 1)];
        float f8 = arr_f1[v1];
        f5 = arr_f1[-(v + 1)];
        return f6 == f7 ? f2 * ((f5 - f8) * 0.0f + f8) : f2 * ((f5 - f8) * Math.max(0.0f, Math.min(1.0f, (f1 - f6) / (f7 - f6))) + f8);
    }

    public static int f(int v) {
        if(v < 0x1FFF) {
            return 13;
        }
        if(v < 0x7FFF) {
            return 15;
        }
        if(v < 0xFFFF) {
            return 16;
        }
        if(v >= 0x3FFFF) {
            throw new IllegalArgumentException("Can\'t represent a size of " + v + " in Constraints");
        }
        return 18;
    }

    public long g(long v, long v1) {
        if(this.z != 16) {
            if(xD.d(v) <= xD.d(v1) && xD.b(v) <= xD.b(v1)) {
                return 0x3F8000003F800000L;
            }
            float f = Math.min(xD.d(v1) / xD.d(v), xD.b(v1) / xD.b(v));
            return Jk.c(f, f);
        }
        float f1 = Math.min(xD.d(v1) / xD.d(v), xD.b(v1) / xD.b(v));
        return Jk.c(f1, f1);
    }

    public static long h(int v, int v1, int v2, int v3) {
        int v4 = v3 == 0x7FFFFFFF ? v2 : v3;
        int v5 = h1.f(v4);
        int v6 = v1 == 0x7FFFFFFF ? v : v1;
        int v7 = h1.f(v6);
        if(v5 + v7 <= 0x1F) {
            switch(v7) {
                case 13: {
                    return ((long)(v1 == 0x7FFFFFFF ? 0 : v1 + 1)) << 33 | (3L | ((long)v) << 2) | ((long)v2) << xb.b[3] | ((long)(v3 == 0x7FFFFFFF ? 0 : v3 + 1)) << xb.b[3] + 0x1F;
                }
                case 15: {
                    return ((long)(v1 == 0x7FFFFFFF ? 0 : v1 + 1)) << 33 | (2L | ((long)v) << 2) | ((long)v2) << xb.b[2] | ((long)(v3 == 0x7FFFFFFF ? 0 : v3 + 1)) << xb.b[2] + 0x1F;
                }
                case 16: {
                    return ((long)(v1 == 0x7FFFFFFF ? 0 : v1 + 1)) << 33 | ((long)v) << 2 | ((long)v2) << xb.b[0] | ((long)(v3 == 0x7FFFFFFF ? 0 : v3 + 1)) << xb.b[0] + 0x1F;
                }
                case 18: {
                    return ((long)(v1 == 0x7FFFFFFF ? 0 : v1 + 1)) << 33 | (1L | ((long)v) << 2) | ((long)v2) << xb.b[1] | ((long)(v3 == 0x7FFFFFFF ? 0 : v3 + 1)) << xb.b[1] + 0x1F;
                }
                default: {
                    throw new IllegalStateException("Should only have the provided constants.");
                }
            }
        }
        throw new IllegalArgumentException("Can\'t represent a width of " + v6 + " and height of " + v4 + " in Constraints");
    }

    public static long i(int v, int v1) {
        if(v < 0 || v1 < 0) {
            throw new IllegalArgumentException(("width(" + v + ") and height(" + v1 + ") must be >= 0").toString());
        }
        return h1.h(v, v, v1, v1);
    }

    public Signature[] j(PackageManager packageManager0, String s) {
        return packageManager0.getPackageInfo(s, 0x40).signatures;
    }

    public static pp k(List list0) {
        return new pp(list0, Wt.b, Wt.c, 0);
    }

    @Override
    public String toString() {
        switch(this.z) {
            case 4: {
                return "Arrangement#Bottom";
            }
            case 5: {
                return "Arrangement#Top";
            }
            case 13: {
                return "Empty";
            }
            default: {
                return super.toString();
            }
        }
    }
}

