public abstract class Ey {
    public static final n0 A;
    public static final Dy z;

    static {
        Ey.z = new Dy();  // initializer: LEy;-><init>()V
        lx lx0 = im.a == null || ((int)im.a) >= 34 ? new lx() : new ph();  // initializer: LEy;-><init>()V
        Ey.A = lx0;
    }

    public abstract int a(int arg1);

    public abstract int b();

    public int c(int v, int v1) {
        int v5;
        int v3;
        if(v1 <= v) {
            throw new IllegalArgumentException(("Random range is empty: [" + v + ", " + v1 + ").").toString());
        }
        int v2 = v1 - v;
        if(v2 <= 0 && v2 != 0x80000000) {
            do {
                v3 = this.b();
            }
            while(v > v3 || v3 >= v1);
            return v3;
        }
        if((-v2 & v2) == v2) {
            return v + this.a(0x1F - Integer.numberOfLeadingZeros(v2));
        }
        do {
            int v4 = this.b();
            v5 = (v4 >>> 1) % v2;
        }
        while(v2 - 1 + ((v4 >>> 1) - v5) < 0);
        return v + v5;
    }
}

