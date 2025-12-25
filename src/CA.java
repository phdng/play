import java.util.ArrayList;

public final class Ca implements dj, ej, fj, gj, hj {
    public final boolean A;
    public Object B;
    public Ky C;
    public ArrayList D;
    public final int z;

    public Ca(int v, boolean z, Object object0) {
        this.z = v;
        this.A = z;
        this.B = object0;
    }

    public final Object a(Float float0, M9 m90, M9 m91, Float float1, Float float2, cb cb0, int v) {
        cb0.W(this.z);
        this.f(cb0);
        int v1 = cb0.f(this) ? 0x20000 : 0x10000;
        Object object0 = this.B;
        qJ.o(7, object0);
        Object object1 = ((gj)object0).m(float0, m90, m91, float1, float2, cb0, ((int)(v | v1)));
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Ba(this, float0, m90, m91, float1, float2, v);
        }
        return object1;
    }

    public final Object b(Object object0, cb cb0, int v) {
        cb0.W(this.z);
        this.f(cb0);
        int v1 = cb0.f(this) ? 0x20 : 16;
        Object object1 = this.B;
        qJ.o(3, object1);
        Object object2 = ((ej)object1).j(object0, cb0, ((int)(v1 | v)));
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new L2(this, object0, v);
        }
        return object2;
    }

    public final Object e(Object object0, Comparable comparable0, cb cb0, int v) {
        cb0.W(this.z);
        this.f(cb0);
        int v1 = cb0.f(this) ? 0x100 : 0x80;
        Object object1 = this.B;
        qJ.o(4, object1);
        Object object2 = ((fj)object1).h(object0, comparable0, cb0, ((int)(v1 | v)));
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(this, object0, comparable0, v);
        }
        return object2;
    }

    public final void f(cb cb0) {
        if(this.A) {
            Ky ky0 = cb0.A();
            if(ky0 != null) {
                cb0.getClass();
                ky0.a |= 1;
                if(CM.B(this.C, ky0)) {
                    this.C = ky0;
                    return;
                }
                ArrayList arrayList0 = this.D;
                if(arrayList0 == null) {
                    ArrayList arrayList1 = new ArrayList();
                    this.D = arrayList1;
                    arrayList1.add(ky0);
                    return;
                }
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(CM.B(((Ky)arrayList0.get(v1)), ky0)) {
                        arrayList0.set(v1, ky0);
                        return;
                    }
                }
                arrayList0.add(ky0);
            }
        }
    }

    @Override  // fj
    public final Object h(Object object0, Comparable comparable0, Object object1, Object object2) {
        return this.e(object0, comparable0, ((cb)object1), ((Number)object2).intValue());
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        return this.b(object0, ((cb)object1), ((Number)object2).intValue());
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((cb)object0).W(this.z);
        this.f(((cb)object0));
        int v = ((cb)object0).f(this) ? 4 : 2;
        Object object2 = this.B;
        qJ.o(2, object2);
        Object object3 = ((dj)object2).k(((cb)object0), ((int)(((Number)object1).intValue() | v)));
        Ky ky0 = ((cb)object0).v();
        if(ky0 != null) {
            qJ.o(2, this);
            ky0.d = this;
        }
        return object3;
    }

    @Override  // gj
    public final Object m(Float float0, M9 m90, M9 m91, Float float1, Float float2, cb cb0, Integer integer0) {
        return this.a(float0, m90, m91, float1, float2, cb0, integer0.intValue());
    }
}

