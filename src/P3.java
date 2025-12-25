import androidx.compose.ui.draw.a;

public final class P3 extends bn implements ej {
    public final K A;
    public final boolean B;

    public P3(K k0, boolean z) {
        this.A = k0;
        this.B = z;
        super(3);
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        ((Number)object2).intValue();
        ((cb)object1).V(0xF44568FA);
        long v = ((tI)((cb)object1).k(uI.a)).a;
        ((cb)object1).V(0xE630AA59);
        boolean z = ((cb)object1).e(v);
        K k0 = this.A;
        boolean z1 = ((cb)object1).h(k0);
        boolean z2 = this.B;
        boolean z3 = ((cb)object1).g(z2);
        O3 o30 = ((cb)object1).L();
        if((z | z1 | z3) != 0 || o30 == Xa.a) {
            o30 = new O3(v, k0, z2);
            ((cb)object1).h0(o30);
        }
        ((cb)object1).r(false);
        js js0 = a.b(((js)object0), o30);
        ((cb)object1).r(false);
        return js0;
    }
}

