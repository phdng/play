import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

public final class Ow extends k0 implements Collection {
    public Object[] A;
    public Object[] B;
    public int C;
    public Qm D;
    public Object[] E;
    public Object[] F;
    public int G;
    public m0 z;

    public Ow(m0 m00, Object[] arr_object, Object[] arr_object1, int v) {
        this.z = m00;
        this.A = arr_object;
        this.B = arr_object1;
        this.C = v;
        this.D = new Qm(6);
        this.E = arr_object;
        this.F = arr_object1;
        this.G = m00.a();
    }

    public final Object[] A(Object[] arr_object, int v, int v1, E5 e50) {
        int v2 = v1 >> v & 0x1F;
        int v3 = 0x1F;
        if(v == 0) {
            Object object0 = arr_object[v2];
            Object[] arr_object1 = this.m(arr_object);
            System.arraycopy(arr_object, v2 + 1, arr_object1, v2, 0x1F - v2);
            arr_object1[0x1F] = e50.a;
            e50.a = object0;
            return arr_object1;
        }
        if(arr_object[0x1F] == null) {
            v3 = Ik.E(this.C() - 1, v);
        }
        Object[] arr_object2 = this.m(arr_object);
        if(v2 + 1 <= v3) {
            while(true) {
                arr_object2[v3] = this.A(((Object[])arr_object2[v3]), v - 5, 0, e50);
                if(v3 == v2 + 1) {
                    break;
                }
                --v3;
            }
        }
        arr_object2[v2] = this.A(((Object[])arr_object2[v2]), v - 5, v1, e50);
        return arr_object2;
    }

    public final Object B(Object[] arr_object, int v, int v1, int v2) {
        int v3 = this.a() - v;
        if(v3 == 1) {
            Object object0 = this.F[0];
            this.s(arr_object, v, v1);
            return object0;
        }
        Object[] arr_object1 = this.F;
        Object object1 = arr_object1[v2];
        Object[] arr_object2 = this.m(arr_object1);
        System.arraycopy(arr_object1, v2 + 1, arr_object2, v2, v3 - (v2 + 1));
        arr_object2[v3 - 1] = null;
        this.E = arr_object;
        this.F = arr_object2;
        this.G = v + v3 - 1;
        this.C = v1;
        return object1;
    }

    public final int C() {
        return this.G > 0x20 ? this.G - 1 & 0xFFFFFFE0 : 0;
    }

    public final Object[] D(Object[] arr_object, int v, int v1, Object object0, E5 e50) {
        int v2 = v1 >> v & 0x1F;
        Object[] arr_object1 = this.m(arr_object);
        if(v == 0) {
            if(arr_object1 != arr_object) {
                ++this.modCount;
            }
            e50.a = arr_object1[v2];
            arr_object1[v2] = object0;
            return arr_object1;
        }
        arr_object1[v2] = this.D(((Object[])arr_object1[v2]), v - 5, v1, object0, e50);
        return arr_object1;
    }

    public final void E(Collection collection0, int v, Object[] arr_object, int v1, Object[][] arr2_object, int v2, Object[] arr_object1) {
        Object[] arr_object3;
        if(v2 < 1) {
            throw new IllegalArgumentException("requires at least one nullBuffer");
        }
        Object[] arr_object2 = this.m(arr_object);
        arr2_object[0] = arr_object2;
        int v4 = collection0.size() + v - 1 & 0x1F;
        int v5 = v1 - (v & 0x1F) + v4;
        if(v5 < 0x20) {
            p5.a0(arr_object2, arr_object1, v4 + 1, v & 0x1F, v1);
        }
        else {
            if(v2 == 1) {
                arr_object3 = arr_object2;
            }
            else {
                arr_object3 = this.o();
                --v2;
                arr2_object[v2] = arr_object3;
            }
            int v6 = v1 - (v5 - 0x1F);
            p5.a0(arr_object2, arr_object1, 0, v6, v1);
            p5.a0(arr_object2, arr_object3, v4 + 1, v & 0x1F, v6);
            arr_object1 = arr_object3;
        }
        Iterator iterator0 = collection0.iterator();
        Ow.f(arr_object2, v & 0x1F, iterator0);
        for(int v3 = 1; v3 < v2; ++v3) {
            Object[] arr_object4 = this.o();
            Ow.f(arr_object4, 0, iterator0);
            arr2_object[v3] = arr_object4;
        }
        Ow.f(arr_object1, 0, iterator0);
    }

    public final int F() {
        return this.G <= 0x20 ? this.G : this.G - (this.G - 1 & 0xFFFFFFE0);
    }

    @Override  // k0
    public final int a() {
        return this.G;
    }

    @Override
    public final void add(int v, Object object0) {
        Lk.f0(v, this.a());
        if(v == this.a()) {
            this.add(object0);
            return;
        }
        ++this.modCount;
        int v1 = this.C();
        if(v >= v1) {
            this.j(this.E, v - v1, object0);
            return;
        }
        E5 e50 = new E5(null);
        this.j(this.i(this.E, this.C, v, object0, e50), 0, e50.a);
    }

    @Override
    public final boolean add(Object object0) {
        ++this.modCount;
        int v = this.F();
        if(v < 0x20) {
            Object[] arr_object = this.m(this.F);
            arr_object[v] = object0;
            this.F = arr_object;
            this.G = this.a() + 1;
            return true;
        }
        Object[] arr_object1 = this.p(object0);
        this.v(this.E, this.F, arr_object1);
        return true;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        Object[] arr_object2;
        Lk.f0(v, this.G);
        if(v == this.G) {
            return this.addAll(collection0);
        }
        if(collection0.isEmpty()) {
            return false;
        }
        ++this.modCount;
        int v1 = v >> 5 << 5;
        int v2 = (collection0.size() + (this.G - v1) - 1) / 0x20;
        if(v2 == 0) {
            Object[] arr_object = this.F;
            Object[] arr_object1 = this.m(arr_object);
            System.arraycopy(arr_object, v & 0x1F, arr_object1, (collection0.size() + v - 1 & 0x1F) + 1, this.F() - (v & 0x1F));
            Ow.f(arr_object1, v & 0x1F, collection0.iterator());
            this.F = arr_object1;
            this.G = collection0.size() + this.G;
            return true;
        }
        Object[][] arr2_object = new Object[v2][];
        int v3 = this.F();
        int v4 = collection0.size() + this.G;
        v4 = v4 <= 0x20 ? collection0.size() + this.G : v4 - (v4 - 1 & 0xFFFFFFE0);
        if(v >= this.C()) {
            arr_object2 = this.o();
            this.E(collection0, v, this.F, v3, arr2_object, v2, arr_object2);
        }
        else if(v4 > v3) {
            int v5 = v4 - v3;
            arr_object2 = this.n(this.F, v5);
            this.h(collection0, v, v5, arr2_object, v2, arr_object2);
        }
        else {
            Object[] arr_object3 = this.F;
            arr_object2 = this.o();
            int v6 = v3 - v4;
            System.arraycopy(arr_object3, v6, arr_object2, 0, v3 - v6);
            Object[] arr_object4 = this.n(this.F, 0x20 - v6);
            arr2_object[v2 - 1] = arr_object4;
            this.h(collection0, v, 0x20 - v6, arr2_object, v2 - 1, arr_object4);
        }
        this.E = this.u(this.E, v1, arr2_object);
        this.F = arr_object2;
        this.G = collection0.size() + this.G;
        return true;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        if(collection0.isEmpty()) {
            return false;
        }
        ++this.modCount;
        int v = this.F();
        Iterator iterator0 = collection0.iterator();
        if(0x20 - v >= collection0.size()) {
            Object[] arr_object = this.m(this.F);
            Ow.f(arr_object, v, iterator0);
            this.F = arr_object;
            this.G = collection0.size() + this.G;
            return true;
        }
        int v1 = (collection0.size() + v - 1) / 0x20;
        Object[][] arr2_object = new Object[v1][];
        Object[] arr_object1 = this.m(this.F);
        Ow.f(arr_object1, v, iterator0);
        arr2_object[0] = arr_object1;
        for(int v2 = 1; v2 < v1; ++v2) {
            Object[] arr_object2 = this.o();
            Ow.f(arr_object2, 0, iterator0);
            arr2_object[v2] = arr_object2;
        }
        this.E = this.u(this.E, this.C(), arr2_object);
        Object[] arr_object3 = this.o();
        Ow.f(arr_object3, 0, iterator0);
        this.F = arr_object3;
        this.G = collection0.size() + this.G;
        return true;
    }

    @Override  // k0
    public final Object c(int v) {
        Lk.e0(v, this.a());
        ++this.modCount;
        int v1 = this.C();
        if(v >= v1) {
            return this.B(this.E, v1, this.C, v - v1);
        }
        E5 e50 = new E5(this.F[0]);
        this.B(this.A(this.E, this.C, v, e50), v1, this.C, 0);
        return e50.a;
    }

    public final m0 e() {
        m0 m00;
        Object[] arr_object = this.E;
        if(arr_object != this.A || this.F != this.B) {
            this.D = new Qm(6);
            this.A = arr_object;
            Object[] arr_object1 = this.F;
            this.B = arr_object1;
            if(arr_object != null) {
                m00 = new Nw(arr_object, arr_object1, this.a(), this.C);
            }
            else if(arr_object1.length == 0) {
                m00 = FD.A;
            }
            else {
                m00 = new FD(Arrays.copyOf(this.F, this.a()));
            }
        }
        else {
            m00 = this.z;
        }
        this.z = m00;
        return m00;
    }

    public static void f(Object[] arr_object, int v, Iterator iterator0) {
        while(v < 0x20 && iterator0.hasNext()) {
            Object object0 = iterator0.next();
            arr_object[v] = object0;
            ++v;
        }
    }

    public final int g() {
        return this.modCount;
    }

    @Override
    public final Object get(int v) {
        Lk.e0(v, this.a());
        if(this.C() <= v) {
            return this.F[v & 0x1F];
        }
        Object[] arr_object = this.E;
        for(int v1 = this.C; v1 > 0; v1 -= 5) {
            arr_object = (Object[])arr_object[v >> v1 & 0x1F];
        }
        return arr_object[v & 0x1F];
    }

    public final void h(Collection collection0, int v, int v1, Object[][] arr2_object, int v2, Object[] arr_object) {
        if(this.E == null) {
            throw new IllegalStateException("root is null");
        }
        i0 i00 = this.l(this.C() >> 5);
        int v3 = v2;
        Object[] arr_object1 = arr_object;
        while(i00.z - 1 != v >> 5) {
            Object[] arr_object2 = (Object[])i00.previous();
            p5.a0(arr_object2, arr_object1, 0, 0x20 - v1, 0x20);
            arr_object1 = this.n(arr_object2, v1);
            --v3;
            arr2_object[v3] = arr_object1;
        }
        Object object0 = i00.previous();
        int v4 = v2 - ((this.C() >> 5) - 1 - (v >> 5));
        if(v4 < v2) {
            arr_object = arr2_object[v4];
        }
        this.E(collection0, v, ((Object[])object0), 0x20, arr2_object, v4, arr_object);
    }

    public final Object[] i(Object[] arr_object, int v, int v1, Object object0, E5 e50) {
        int v2 = v1 >> v & 0x1F;
        if(v == 0) {
            e50.a = arr_object[0x1F];
            Object[] arr_object1 = this.m(arr_object);
            System.arraycopy(arr_object, v2, arr_object1, v2 + 1, 0x1F - v2);
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object[] arr_object2 = this.m(arr_object);
        arr_object2[v2] = this.i(((Object[])arr_object2[v2]), v - 5, v1, object0, e50);
        while(true) {
            ++v2;
            if(v2 >= 0x20) {
                break;
            }
            Object object1 = arr_object2[v2];
            if(object1 == null) {
                break;
            }
            arr_object2[v2] = this.i(((Object[])object1), v - 5, 0, e50.a, e50);
        }
        return arr_object2;
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator(0);
    }

    public final void j(Object[] arr_object, int v, Object object0) {
        int v1 = this.F();
        Object[] arr_object1 = this.m(this.F);
        if(v1 < 0x20) {
            p5.a0(this.F, arr_object1, v + 1, v, v1);
            arr_object1[v] = object0;
            this.E = arr_object;
            this.F = arr_object1;
            ++this.G;
            return;
        }
        Object[] arr_object2 = this.F;
        Object object1 = arr_object2[0x1F];
        p5.a0(arr_object2, arr_object1, v + 1, v, 0x1F);
        arr_object1[v] = object0;
        this.v(arr_object, arr_object1, this.p(object1));
    }

    public final boolean k(Object[] arr_object) {
        return arr_object.length == 33 && arr_object[0x20] == this.D;
    }

    public final i0 l(int v) {
        Object[] arr_object = this.E;
        if(arr_object == null) {
            throw new IllegalStateException("Invalid root");
        }
        int v1 = this.C();
        Lk.f0(v, v1 >> 5);
        int v2 = this.C;
        return v2 == 0 ? new m7(v, arr_object) : new iJ(arr_object, v, v1 >> 5, v2 / 5);
    }

    @Override
    public final ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override
    public final ListIterator listIterator(int v) {
        Lk.f0(v, this.G);
        return new Qw(this, v);
    }

    public final Object[] m(Object[] arr_object) {
        if(arr_object == null) {
            return this.o();
        }
        if(this.k(arr_object)) {
            return arr_object;
        }
        Object[] arr_object1 = this.o();
        p5.c0(arr_object, arr_object1, 0, (arr_object.length <= 0x20 ? arr_object.length : 0x20), 6);
        return arr_object1;
    }

    public final Object[] n(Object[] arr_object, int v) {
        if(this.k(arr_object)) {
            System.arraycopy(arr_object, 0, arr_object, v, 0x20 - v);
            return arr_object;
        }
        Object[] arr_object1 = this.o();
        System.arraycopy(arr_object, 0, arr_object1, v, 0x20 - v);
        return arr_object1;
    }

    public final Object[] o() {
        Object[] arr_object = new Object[33];
        arr_object[0x20] = this.D;
        return arr_object;
    }

    public final Object[] p(Object object0) {
        Object[] arr_object = new Object[33];
        arr_object[0] = object0;
        arr_object[0x20] = this.D;
        return arr_object;
    }

    public final Object[] q(Object[] arr_object, int v, int v1) {
        if(v1 < 0) {
            throw new IllegalArgumentException("shift should be positive");
        }
        if(v1 == 0) {
            return arr_object;
        }
        int v2 = v >> v1 & 0x1F;
        Object[] arr_object1 = this.q(((Object[])arr_object[v2]), v, v1 - 5);
        if(v2 < 0x1F && arr_object[v2 + 1] != null) {
            if(this.k(arr_object)) {
                Arrays.fill(arr_object, v2 + 1, 0x20, null);
            }
            Object[] arr_object2 = this.o();
            System.arraycopy(arr_object, 0, arr_object2, 0, v2 + 1);
            arr_object = arr_object2;
        }
        if(arr_object1 != arr_object[v2]) {
            arr_object = this.m(arr_object);
            arr_object[v2] = arr_object1;
        }
        return arr_object;
    }

    public final Object[] r(Object[] arr_object, int v, int v1, E5 e50) {
        Object[] arr_object1;
        int v2 = v1 - 1 >> v & 0x1F;
        if(v == 5) {
            e50.a = arr_object[v2];
            arr_object1 = null;
        }
        else {
            arr_object1 = this.r(((Object[])arr_object[v2]), v - 5, v1, e50);
        }
        if(arr_object1 == null && v2 == 0) {
            return null;
        }
        Object[] arr_object2 = this.m(arr_object);
        arr_object2[v2] = arr_object1;
        return arr_object2;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        return this.z(new l0(1, collection0));
    }

    public final void s(Object[] arr_object, int v, int v1) {
        if(v1 == 0) {
            this.E = null;
            if(arr_object == null) {
                arr_object = new Object[0];
            }
            this.F = arr_object;
            this.G = v;
            this.C = 0;
            return;
        }
        E5 e50 = new E5(null);
        Object[] arr_object1 = this.r(arr_object, v1, v, e50);
        this.F = (Object[])e50.a;
        this.G = v;
        if(arr_object1[1] == null) {
            this.E = (Object[])arr_object1[0];
            this.C = v1 - 5;
            return;
        }
        this.E = arr_object1;
        this.C = v1;
    }

    @Override
    public final Object set(int v, Object object0) {
        Lk.e0(v, this.a());
        if(this.C() <= v) {
            Object[] arr_object = this.m(this.F);
            if(arr_object != this.F) {
                ++this.modCount;
            }
            Object object1 = arr_object[v & 0x1F];
            arr_object[v & 0x1F] = object0;
            this.F = arr_object;
            return object1;
        }
        E5 e50 = new E5(null);
        this.E = this.D(this.E, this.C, v, object0, e50);
        return e50.a;
    }

    public final Object[] t(Object[] arr_object, int v, int v1, Iterator iterator0) {
        if(!iterator0.hasNext()) {
            throw new IllegalArgumentException("invalid buffersIterator");
        }
        if(v1 < 0) {
            throw new IllegalArgumentException("negative shift");
        }
        if(v1 == 0) {
            return iterator0.next();
        }
        Object[] arr_object1 = this.m(arr_object);
        int v2 = v >> v1 & 0x1F;
        arr_object1[v2] = this.t(((Object[])arr_object1[v2]), v, v1 - 5, iterator0);
        while(true) {
            ++v2;
            if(v2 >= 0x20 || !iterator0.hasNext()) {
                break;
            }
            arr_object1[v2] = this.t(((Object[])arr_object1[v2]), 0, v1 - 5, iterator0);
        }
        return arr_object1;
    }

    public final Object[] u(Object[] arr_object, int v, Object[][] arr2_object) {
        e0 e00 = new e0(1, arr2_object);
        int v1 = this.C;
        Object[] arr_object1 = v >> 5 >= 1 << v1 ? this.m(arr_object) : this.t(arr_object, v, v1, e00);
        while(e00.hasNext()) {
            this.C += 5;
            arr_object1 = this.p(arr_object1);
            this.t(arr_object1, 1 << this.C, this.C, e00);
        }
        return arr_object1;
    }

    public final void v(Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        int v = this.G;
        int v1 = this.C;
        if(v >> 5 > 1 << v1) {
            Object[] arr_object3 = this.p(arr_object);
            this.E = this.w(this.C + 5, arr_object3, arr_object1);
            this.F = arr_object2;
            this.C += 5;
            ++this.G;
            return;
        }
        if(arr_object == null) {
            this.E = arr_object1;
            this.F = arr_object2;
            this.G = v + 1;
            return;
        }
        this.E = this.w(v1, arr_object, arr_object1);
        this.F = arr_object2;
        ++this.G;
    }

    public final Object[] w(int v, Object[] arr_object, Object[] arr_object1) {
        int v1 = this.a() - 1 >> v & 0x1F;
        Object[] arr_object2 = this.m(arr_object);
        if(v == 5) {
            arr_object2[v1] = arr_object1;
            return arr_object2;
        }
        arr_object2[v1] = this.w(v - 5, ((Object[])arr_object2[v1]), arr_object1);
        return arr_object2;
    }

    public final int x(bj bj0, Object[] arr_object, int v, int v1, E5 e50, ArrayList arrayList0, ArrayList arrayList1) {
        if(this.k(arr_object)) {
            arrayList0.add(arr_object);
        }
        Object[] arr_object1 = (Object[])e50.a;
        Object[] arr_object2 = arr_object1;
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = arr_object[v2];
            if(!((Boolean)bj0.n(object0)).booleanValue()) {
                if(v1 == 0x20) {
                    arr_object2 = arrayList0.isEmpty() ? this.o() : ((Object[])arrayList0.remove(arrayList0.size() - 1));
                    v1 = 0;
                }
                arr_object2[v1] = object0;
                ++v1;
            }
        }
        e50.a = arr_object2;
        if(arr_object1 != arr_object2) {
            arrayList1.add(arr_object1);
        }
        return v1;
    }

    public final int y(bj bj0, Object[] arr_object, int v, E5 e50) {
        Object[] arr_object1 = arr_object;
        int v2 = v;
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(!((Boolean)bj0.n(object0)).booleanValue()) {
                if(z) {
                    arr_object1[v2] = object0;
                    ++v2;
                }
            }
            else if(!z) {
                arr_object1 = this.m(arr_object);
                z = true;
                v2 = v1;
            }
        }
        e50.a = arr_object1;
        return v2;
    }

    public final boolean z(bj bj0) {
        int v8;
        int v = this.F();
        Object[] arr_object = null;
        E5 e50 = new E5(null);
        boolean z = false;
        if(this.E == null) {
            int v1 = this.y(bj0, this.F, v, e50);
            if(v1 == v) {
                v1 = v;
            }
            else {
                Object[] arr_object1 = (Object[])e50.a;
                Arrays.fill(arr_object1, v1, v, null);
                this.F = arr_object1;
                this.G -= v - v1;
            }
            if(v1 == v) {
                goto label_60;
            }
        }
        else {
            i0 i00 = this.l(0);
            int v2;
            for(v2 = 0x20; v2 == 0x20 && i00.hasNext(); v2 = this.y(bj0, ((Object[])i00.next()), 0x20, e50)) {
            }
            if(v2 == 0x20) {
                int v3 = this.y(bj0, this.F, v, e50);
                if(v3 == v) {
                    v3 = v;
                }
                else {
                    Object[] arr_object2 = (Object[])e50.a;
                    Arrays.fill(arr_object2, v3, v, null);
                    this.F = arr_object2;
                    this.G -= v - v3;
                }
                if(v3 == 0) {
                    this.s(this.E, this.G, this.C);
                }
                if(v3 == v) {
                    goto label_60;
                }
            }
            else {
                int v4 = i00.z - 1 << 5;
                ArrayList arrayList0 = new ArrayList();
                ArrayList arrayList1 = new ArrayList();
                int v5;
                for(v5 = v2; i00.hasNext(); v5 = this.x(bj0, ((Object[])i00.next()), 0x20, v5, e50, arrayList1, arrayList0)) {
                }
                int v6 = this.x(bj0, this.F, v, v5, e50, arrayList1, arrayList0);
                Object[] arr_object3 = (Object[])e50.a;
                Arrays.fill(arr_object3, v6, 0x20, null);
                Object[] arr_object4 = arrayList0.isEmpty() ? this.E : this.t(this.E, v4, this.C, arrayList0.iterator());
                int v7 = v4 + (arrayList0.size() << 5);
                if((v7 & 0x1F) != 0) {
                    throw new IllegalArgumentException("invalid size");
                }
                if(v7 == 0) {
                    this.C = 0;
                }
                else {
                    while(true) {
                        v8 = this.C;
                        if(v7 - 1 >> v8 != 0) {
                            break;
                        }
                        this.C = v8 - 5;
                        arr_object4 = (Object[])arr_object4[0];
                    }
                    arr_object = this.q(arr_object4, v7 - 1, v8);
                }
                this.E = arr_object;
                this.F = arr_object3;
                this.G = v7 + v6;
            }
        }
        z = true;
    label_60:
        if(z) {
            ++this.modCount;
        }
        return z;
    }
}

