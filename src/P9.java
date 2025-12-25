public abstract class P9 {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final int e;

    static {
        P9.a = 0x300000000L;
        P9.b = 0x300000001L;
        P9.c = 0x300000002L;
        P9.d = 0x400000003L;
    }

    public static final boolean a(long v, long v1) {
        return v == v1;
    }

    public static String b(long v) {
        if(P9.a(v, 0x300000000L)) {
            return "Rgb";
        }
        if(P9.a(v, 0x300000001L)) {
            return "Xyz";
        }
        if(P9.a(v, 0x300000002L)) {
            return "Lab";
        }
        return P9.a(v, P9.d) ? "Cmyk" : "Unknown";
    }
}

