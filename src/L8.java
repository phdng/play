import java.util.concurrent.atomic.AtomicReferenceArray;

public final class L8 extends TB {
    public final o7 D;
    public final AtomicReferenceArray E;

    public L8(long v, L8 l80, o7 o70, int v1) {
        super(v, l80, v1);
        this.D = o70;
        this.E = new AtomicReferenceArray(q7.b * 2);
    }

    @Override  // TB
    public final int f() {
        return q7.b;
    }

    @Override  // TB
    public final void g(int v, xc xc0) {
        o7 o70;
        Object object1;
        int v1 = q7.b;
        int v2 = v < v1 ? 0 : 1;
        if(v2 != 0) {
            v -= v1;
        }
        Object object0 = this.E.get(v * 2);
    alab1:
        do {
            do {
                object1 = this.k(v);
                o70 = this.D;
                if(object1 instanceof iL || object1 instanceof jL) {
                    continue alab1;
                }
                if(object1 == q7.j || object1 == q7.k) {
                    goto label_13;
                }
            }
            while(object1 == q7.g || object1 == q7.f);
            if(object1 != q7.i && object1 != q7.d && object1 != q7.l) {
                throw new IllegalStateException(("unexpected state: " + object1).toString());
            }
            return;
        label_13:
            this.m(v, null);
            if(v2 != 0) {
                bj bj0 = o70.A;
                if(bj0 != null) {
                    oa oa0 = Ik.g(bj0, object0, null);
                    if(oa0 != null) {
                        Wl.D(xc0, oa0);
                    }
                }
            }
            return;
        }
        while(!this.j(object1, v, (v2 == 0 ? q7.k : q7.j)));
        this.m(v, null);
        this.l(v, ((boolean)(v2 ^ 1)));
        if(v2 != 0) {
            bj bj1 = o70.A;
            if(bj1 != null) {
                oa oa1 = Ik.g(bj1, object0, null);
                if(oa1 != null) {
                    Wl.D(xc0, oa1);
                }
            }
        }
    }

    public final boolean j(Object object0, int v, Object object1) {
        AtomicReferenceArray atomicReferenceArray0 = this.E;
        int v1 = v * 2 + 1;
        while(!atomicReferenceArray0.compareAndSet(v1, object0, object1)) {
            if(atomicReferenceArray0.get(v1) != object0) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final Object k(int v) {
        return this.E.get(v * 2 + 1);
    }

    public final void l(int v, boolean z) {
        if(z) {
            this.D.E(this.B * ((long)q7.b) + ((long)v));
        }
        this.h();
    }

    public final void m(int v, Object object0) {
        this.E.lazySet(v * 2, object0);
    }

    public final void n(int v, yg yg0) {
        this.E.set(v * 2 + 1, yg0);
    }
}

