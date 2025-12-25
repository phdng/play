import java.util.Arrays;

public final class Tu {
    public Su[] a;
    public int b;
    public int[] c;
    public int d;
    public Object[] e;
    public int f;
    public int g;
    public int h;

    public Tu() {
        this.a = new Su[16];
        this.c = new int[16];
        this.e = new Object[16];
    }

    public static final int a(Tu tu0, int v) {
        tu0.getClass();
        return v == 0 ? 0 : -1 >>> 0x20 - v;
    }

    public final void b() {
        this.b = 0;
        this.d = 0;
        Arrays.fill(this.e, 0, this.f, null);
        this.f = 0;
    }

    public final void c(X4 x40, ED eD0, gb gb0) {
        if(this.e()) {
            oj oj0 = new oj(this);
            while(true) {
                Tu tu0 = (Tu)oj0.e;
                tu0.a[oj0.b].a(oj0, x40, eD0, gb0);
                int v = oj0.b;
                int v1 = tu0.b;
                if(v >= v1) {
                    break;
                }
                Su su0 = tu0.a[v];
                oj0.c += su0.a;
                oj0.d += su0.b;
                oj0.b = v + 1;
                if(v + 1 >= v1) {
                    break;
                }
            }
        }
        this.b();
    }

    public final boolean d() {
        return this.b == 0;
    }

    public final boolean e() {
        return this.b != 0;
    }

    public final void f(Su su0) {
        int v = su0.a;
        int v1 = su0.b;
        if(v != 0 || v1 != 0) {
            throw new IllegalArgumentException(("Cannot push " + su0 + " without arguments because it expects " + v + " ints and " + v1 + " objects.").toString());
        }
        this.g(su0);
    }

    public final void g(Su su0) {
        this.g = 0;
        this.h = 0;
        int v = this.b;
        Su[] arr_su = this.a;
        int v1 = 0x400;
        if(v == arr_su.length) {
            this.a = (Su[])Arrays.copyOf(arr_su, v + (v <= 0x400 ? v : 0x400));
        }
        int v2 = this.d + su0.a;
        int[] arr_v = this.c;
        if(v2 > arr_v.length) {
            int v3 = arr_v.length + (arr_v.length <= 0x400 ? arr_v.length : 0x400);
            if(v3 >= v2) {
                v2 = v3;
            }
            this.c = Arrays.copyOf(arr_v, v2);
        }
        int v4 = su0.b;
        int v5 = this.f + v4;
        Object[] arr_object = this.e;
        if(v5 > arr_object.length) {
            if(arr_object.length <= 0x400) {
                v1 = arr_object.length;
            }
            int v6 = arr_object.length + v1;
            if(v6 >= v5) {
                v5 = v6;
            }
            this.e = Arrays.copyOf(arr_object, v5);
        }
        int v7 = this.b;
        this.b = v7 + 1;
        this.a[v7] = su0;
        this.d += su0.a;
        this.f += v4;
    }
}

