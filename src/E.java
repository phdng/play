import java.util.LinkedHashMap;

public abstract class E implements fl {
    public final Object A;
    public final int z;

    public E() {
        this.z = 1;
        super();
        this.A = new LinkedHashMap();
    }

    public E(Ws ws0, boolean z) {
        this.z = 2;
        super();
        this.A = new Eo(ws0, z);
    }

    public E(Class class0) {
        this.z = 0;
        super();
        this.A = class0;
    }

    public abstract void e(Ix arg1, Ec arg2);

    @Override
    public boolean equals(Object object0) {
        return this.z == 0 ? this == object0 : super.equals(object0);
    }

    public void f(v v0) {
        if(!((Class)this.A).isInstance(v0)) {
            throw new IllegalStateException("unexpected object: " + v0.getClass().getName());
        }
    }

    public void g(xn xn0, float f, long v) {
        ((Eo)this.A).getClass();
        boolean z = ((Eo)this.A).a;
        float f1 = Float.isNaN(f) ? Wz.a(xn0, z, xn0.z.d()) : xn0.O(f);
        float f2 = ((Number)((p4)((Eo)this.A).c).d()).floatValue();
        if(f2 > 0.0f) {
            long v1 = M9.c(v, f2);
            if(z) {
                float f3 = xD.d(xn0.z.d());
                float f4 = xD.b(xn0.z.d());
                long v2 = xn0.z.A.q();
                xn0.z.A.o().f();
                ((G7)((r1)xn0.z.A.A).A).o().o(0.0f, 0.0f, f3, f4, 1);
                Mf.N(xn0, v1, f1, 0L, 0x7C);
                xn0.z.A.o().b();
                xn0.z.A.u(v2);
                return;
            }
            Mf.N(xn0, v1, f1, 0L, 0x7C);
        }
    }

    public v h(byte[] arr_b) {
        v v0 = v.o(arr_b);
        this.f(v0);
        return v0;
    }

    public v i(y y0) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public v j(dd dd0) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    public v k(C c0, boolean z) {
        if(0x80 != c0.A) {
            throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
        }
        v v0 = c0.s(z, this);
        this.f(v0);
        return v0;
    }

    public abstract void l(Ix arg1);
}

