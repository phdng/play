public final class Jm {
    public final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final int n;

    static {
        Jm.b = 0x400000000L;
        Jm.c = 0x1300000000L;
        Jm.d = 0x1400000000L;
        Jm.e = 0x1500000000L;
        Jm.f = 0x1600000000L;
        Jm.g = 0x1700000000L;
        Jm.h = 0x3D00000000L;
        Jm.i = 0x4200000000L;
        Jm.j = 0x6F00000000L;
        Jm.k = 0x5C00000000L;
        Jm.l = 0x5D00000000L;
        Jm.m = 0xA000000000L;
    }

    public Jm(long v) {
        this.a = v;
    }

    public static final boolean a(long v, long v1) {
        return v == v1;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Jm && this.a == ((Jm)object0).a;
    }

    @Override
    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    @Override
    public final String toString() {
        return "Key code: " + this.a;
    }
}

