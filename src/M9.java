public final class M9 {
    public final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final int i;

    static {
        M9.b = 0xFF00000000000000L;
        M9.c = 0xFFCCCCCC00000000L;
        M9.d = 0xFFFFFFFF00000000L;
        M9.e = 0xFFFF000000000000L;
        M9.f = 0xFF0000FF00000000L;
        M9.g = 0L;
        M9.h = Fd.a(0.0f, 0.0f, 0.0f, 0.0f, Z9.s);
    }

    public M9(long v) {
        this.a = v;
    }

    public static final M9 a(long v) {
        return new M9(v);
    }

    public static final long b(long v, S9 s90) {
        S9 s91 = M9.g(v);
        if(Jk.j(s90, s91)) {
            return v;
        }
        Lz lz0 = Z9.c;
        if(s91 == lz0) {
            if(s90 == lz0) {
                return vb.e.a(M9.i(v), M9.h(v), M9.f(v), M9.e(v));
            }
            if(s90 == Z9.t) {
                return vb.f.a(M9.i(v), M9.h(v), M9.f(v), M9.e(v));
            }
        }
        else if(s91 == Z9.t && s90 == lz0) {
            return vb.g.a(M9.i(v), M9.h(v), M9.f(v), M9.e(v));
        }
        if(s91 == s90) {
            return new tb(s91, s91, 1).a(M9.i(v), M9.h(v), M9.f(v), M9.e(v));  // initializer: Lvb;-><init>(LS9;LS9;I)V
        }
        return !P9.a(s91.b, 0x300000000L) || !P9.a(s90.b, 0x300000000L) ? new vb(s91, s90, 0).a(M9.i(v), M9.h(v), M9.f(v), M9.e(v)) : new ub(((Lz)s91), ((Lz)s90), 0).a(M9.i(v), M9.h(v), M9.f(v), M9.e(v));
    }

    public static long c(long v, float f) {
        return Fd.a(M9.i(v), M9.h(v), M9.f(v), f, M9.g(v));
    }

    public static final boolean d(long v, long v1) {
        return v == v1;
    }

    public static final float e(long v) {
        return (0x3FL & v) == 0L ? ((float)(((double)((v >>> 56 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 56 & 0xFFL)))) / 255.0f : ((float)(((double)((v >>> 6 & 0x3FFL) >>> 11)) * 2048.0 + ((double)(v >>> 6 & 0x3FFL)))) / 1023.0f;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof M9 && this.a == ((M9)object0).a;
    }

    public static final float f(long v) {
        return (0x3FL & v) == 0L ? ((float)(((double)((v >>> 0x20 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 0x20 & 0xFFL)))) / 255.0f : Nh.b(((short)(((int)(v >>> 16 & 0xFFFFL)))));
    }

    public static final S9 g(long v) {
        return Z9.u[((int)(v & 0x3FL))];
    }

    public static final float h(long v) {
        return (0x3FL & v) == 0L ? ((float)(((double)((v >>> 40 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 40 & 0xFFL)))) / 255.0f : Nh.b(((short)(((int)(v >>> 0x20 & 0xFFFFL)))));
    }

    @Override
    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public static final float i(long v) {
        return Long.compare(0x3FL & v, 0L) == 0 ? ((float)(((double)((v >>> 0x30 & 0xFFL) >>> 11)) * 2048.0 + ((double)(v >>> 0x30 & 0xFFL)))) / 255.0f : Nh.b(((short)(((int)(v >>> 0x30 & 0xFFFFL)))));
    }

    public static String j(long v) {
        return "Color(" + M9.i(v) + ", " + M9.h(v) + ", " + M9.f(v) + ", " + M9.e(v) + ", " + M9.g(v).a + ')';
    }

    @Override
    public final String toString() {
        return M9.j(this.a);
    }
}

