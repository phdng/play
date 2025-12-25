import java.util.List;

public final class P6 implements Ur {
    public final o6 a;
    public final boolean b;

    public P6(o6 o60, boolean z) {
        this.a = o60;
        this.b = z;
    }

    @Override  // Ur
    public final Vr a(Wr wr0, List list0, long v) {
        Kg kg0 = Kg.z;
        if(list0.isEmpty()) {
            return wr0.T(xb.j(v), xb.i(v), kg0, g2.R);
        }
        long v1 = this.b ? v : xb.a(v, 0, 0, 0, 0, 10);
        if(list0.size() == 1) {
            Rr rr0 = (Rr)list0.get(0);
            rr0.q();
            Sw sw0 = rr0.b(v1);
            int v3 = Math.max(xb.j(v), sw0.z);
            int v4 = Math.max(xb.i(v), sw0.A);
            return wr0.T(v3, v4, kg0, new N6(sw0, rr0, wr0, v3, v4, this));
        }
        Sw[] arr_sw = new Sw[list0.size()];
        Yy yy0 = new Yy();  // initializer: Ljava/lang/Object;-><init>()V
        yy0.z = xb.j(v);
        Yy yy1 = new Yy();  // initializer: Ljava/lang/Object;-><init>()V
        yy1.z = xb.i(v);
        int v5 = list0.size();
        for(int v2 = 0; v2 < v5; ++v2) {
            Rr rr1 = (Rr)list0.get(v2);
            rr1.q();
            Sw sw1 = rr1.b(v1);
            arr_sw[v2] = sw1;
            yy0.z = Math.max(yy0.z, sw1.z);
            yy1.z = Math.max(yy1.z, sw1.A);
        }
        return wr0.T(yy0.z, yy1.z, kg0, new O6(arr_sw, list0, wr0, yy0, yy1, this, 0));
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof P6)) {
            return false;
        }
        return this.a.equals(((P6)object0).a) ? this.b == ((P6)object0).b : false;
    }

    @Override
    public final int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}

