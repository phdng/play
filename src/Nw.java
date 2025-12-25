import java.util.Arrays;
import java.util.ListIterator;

public final class Nw extends m0 {
    public final Object[] A;
    public final int B;
    public final int C;
    public final Object[] z;

    public Nw(Object[] arr_object, Object[] arr_object1, int v, int v1) {
        this.z = arr_object;
        this.A = arr_object1;
        this.B = v;
        this.C = v1;
        if(this.a() <= 0x20) {
            throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + this.a()).toString());
        }
    }

    @Override  // N
    public final int a() {
        return this.B;
    }

    @Override  // m0
    public final m0 c(int v, Object object0) {
        Lk.f0(v, this.B);
        if(v == this.B) {
            return this.e(object0);
        }
        int v1 = this.r();
        Object[] arr_object = this.z;
        if(v >= v1) {
            return this.l(arr_object, v - v1, object0);
        }
        E5 e50 = new E5(null);
        return this.l(Nw.k(arr_object, this.C, v, object0, e50), 0, e50.a);
    }

    @Override  // m0
    public final m0 e(Object object0) {
        int v = this.B;
        int v1 = v - this.r();
        Object[] arr_object = this.z;
        Object[] arr_object1 = this.A;
        if(v1 < 0x20) {
            Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
            arr_object2[v1] = object0;
            return new Nw(arr_object, arr_object2, v + 1, this.C);
        }
        Object[] arr_object3 = new Object[0x20];
        arr_object3[0] = object0;
        return this.n(arr_object, arr_object1, arr_object3);
    }

    @Override  // m0
    public final Ow g() {
        return new Ow(this, this.z, this.A, this.C);
    }

    @Override
    public final Object get(int v) {
        Lk.e0(v, this.a());
        if(this.r() <= v) {
            return this.A[v & 0x1F];
        }
        Object[] arr_object = this.z;
        for(int v1 = this.C; v1 > 0; v1 -= 5) {
            arr_object = (Object[])arr_object[v >> v1 & 0x1F];
        }
        return arr_object[v & 0x1F];
    }

    @Override  // m0
    public final m0 h(l0 l00) {
        Ow ow0 = new Ow(this, this.z, this.A, this.C);
        ow0.z(l00);
        return ow0.e();
    }

    @Override  // m0
    public final m0 i(int v) {
        Lk.e0(v, this.B);
        int v1 = this.r();
        return v < v1 ? this.q(this.p(this.z, this.C, v, new E5(this.A[0])), v1, this.C, 0) : this.q(this.z, v1, this.C, v - v1);
    }

    @Override  // m0
    public final m0 j(int v, Object object0) {
        int v1 = this.B;
        Lk.e0(v, v1);
        Object[] arr_object = this.z;
        Object[] arr_object1 = this.A;
        int v2 = this.C;
        if(this.r() <= v) {
            Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
            arr_object2[v & 0x1F] = object0;
            return new Nw(arr_object, arr_object2, v1, v2);
        }
        return new Nw(Nw.s(arr_object, v2, v, object0), arr_object1, v1, v2);
    }

    public static Object[] k(Object[] arr_object, int v, int v1, Object object0, E5 e50) {
        int v2 = v1 >> v & 0x1F;
        if(v == 0) {
            Object[] arr_object1 = v2 == 0 ? new Object[0x20] : Arrays.copyOf(arr_object, 0x20);
            p5.a0(arr_object, arr_object1, v2 + 1, v2, 0x1F);
            e50.a = arr_object[0x1F];
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        arr_object2[v2] = Nw.k(((Object[])arr_object[v2]), v - 5, v1, object0, e50);
        while(true) {
            ++v2;
            if(v2 >= 0x20 || arr_object2[v2] == null) {
                break;
            }
            arr_object2[v2] = Nw.k(((Object[])arr_object[v2]), v - 5, 0, e50.a, e50);
        }
        return arr_object2;
    }

    public final Nw l(Object[] arr_object, int v, Object object0) {
        int v1 = this.B;
        int v2 = v1 - this.r();
        Object[] arr_object1 = this.A;
        Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
        if(v2 < 0x20) {
            p5.a0(arr_object1, arr_object2, v + 1, v, v2);
            arr_object2[v] = object0;
            return new Nw(arr_object, arr_object2, v1 + 1, this.C);
        }
        Object object1 = arr_object1[0x1F];
        p5.a0(arr_object1, arr_object2, v + 1, v, v2 - 1);
        arr_object2[v] = object0;
        Object[] arr_object3 = new Object[0x20];
        arr_object3[0] = object1;
        return this.n(arr_object, arr_object2, arr_object3);
    }

    @Override  // h0
    public final ListIterator listIterator(int v) {
        Lk.f0(v, this.B);
        return new Pw(this.z, this.A, v, this.B, this.C / 5 + 1);
    }

    public static Object[] m(Object[] arr_object, int v, int v1, E5 e50) {
        Object[] arr_object1;
        int v2 = v1 >> v & 0x1F;
        if(v == 5) {
            e50.a = arr_object[v2];
            arr_object1 = null;
        }
        else {
            arr_object1 = Nw.m(((Object[])arr_object[v2]), v - 5, v1, e50);
        }
        if(arr_object1 == null && v2 == 0) {
            return null;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        arr_object2[v2] = arr_object1;
        return arr_object2;
    }

    public final Nw n(Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        int v = this.B;
        int v1 = this.C;
        if(v >> 5 > 1 << v1) {
            Object[] arr_object3 = new Object[0x20];
            arr_object3[0] = arr_object;
            return new Nw(this.o(v1 + 5, arr_object3, arr_object1), arr_object2, v + 1, v1 + 5);
        }
        return new Nw(this.o(v1, arr_object, arr_object1), arr_object2, v + 1, v1);
    }

    public final Object[] o(int v, Object[] arr_object, Object[] arr_object1) {
        int v1 = this.a() - 1 >> v & 0x1F;
        Object[] arr_object2 = arr_object == null ? new Object[0x20] : Arrays.copyOf(arr_object, 0x20);
        if(v == 5) {
            arr_object2[v1] = arr_object1;
            return arr_object2;
        }
        arr_object2[v1] = this.o(v - 5, ((Object[])arr_object2[v1]), arr_object1);
        return arr_object2;
    }

    public final Object[] p(Object[] arr_object, int v, int v1, E5 e50) {
        int v2 = v1 >> v & 0x1F;
        int v3 = 0x1F;
        if(v == 0) {
            Object[] arr_object1 = v2 == 0 ? new Object[0x20] : Arrays.copyOf(arr_object, 0x20);
            p5.a0(arr_object, arr_object1, v2, v2 + 1, 0x20);
            arr_object1[0x1F] = e50.a;
            e50.a = arr_object[v2];
            return arr_object1;
        }
        if(arr_object[0x1F] == null) {
            v3 = this.r() - 1 >> v & 0x1F;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        if(v2 + 1 <= v3) {
            while(true) {
                arr_object2[v3] = this.p(((Object[])arr_object2[v3]), v - 5, 0, e50);
                if(v3 == v2 + 1) {
                    break;
                }
                --v3;
            }
        }
        arr_object2[v2] = this.p(((Object[])arr_object2[v2]), v - 5, v1, e50);
        return arr_object2;
    }

    public final m0 q(Object[] arr_object, int v, int v1, int v2) {
        int v3 = this.B - v;
        if(v3 == 1) {
            if(v1 == 0) {
                if(arr_object.length == 33) {
                    arr_object = Arrays.copyOf(arr_object, 0x20);
                }
                return new FD(arr_object);
            }
            E5 e50 = new E5(null);
            Object[] arr_object1 = Nw.m(arr_object, v1, v - 1, e50);
            Object[] arr_object2 = (Object[])e50.a;
            return arr_object1[1] == null ? new Nw(((Object[])arr_object1[0]), arr_object2, v, v1 - 5) : new Nw(arr_object1, arr_object2, v, v1);
        }
        Object[] arr_object3 = this.A;
        Object[] arr_object4 = Arrays.copyOf(arr_object3, 0x20);
        if(v2 < v3 - 1) {
            p5.a0(arr_object3, arr_object4, v2, v2 + 1, v3);
        }
        arr_object4[v3 - 1] = null;
        return new Nw(arr_object, arr_object4, v + v3 - 1, v1);
    }

    public final int r() {
        return this.B - 1 & 0xFFFFFFE0;
    }

    public static Object[] s(Object[] arr_object, int v, int v1, Object object0) {
        int v2 = v1 >> v & 0x1F;
        Object[] arr_object1 = Arrays.copyOf(arr_object, 0x20);
        if(v == 0) {
            arr_object1[v2] = object0;
            return arr_object1;
        }
        arr_object1[v2] = Nw.s(((Object[])arr_object1[v2]), v - 5, v1, object0);
        return arr_object1;
    }
}

