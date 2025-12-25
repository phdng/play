import java.util.ArrayList;

public final class Is extends bn implements Zi {
    public final int A;
    public final gb B;

    public Is(gb gb0, int v) {
        this.A = v;
        this.B = gb0;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        if(this.A != 0) {
            ArrayList arrayList0 = (ArrayList)this.B.b;
            if(arrayList0.isEmpty()) {
                return 0.0f;
            }
            Object object0 = arrayList0.get(0);
            float f = ((Nv)object0).a.a();
            int v = G9.F(arrayList0);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = arrayList0.get(v1);
                    float f1 = ((Nv)object1).a.a();
                    if(Float.compare(f, f1) < 0) {
                        object0 = object1;
                        f = f1;
                    }
                    if(v1 == v) {
                        break;
                    }
                }
            }
            return ((Nv)object0) == null ? 0.0f : ((Nv)object0).a.a();
        }
        ArrayList arrayList1 = (ArrayList)this.B.b;
        if(arrayList1.isEmpty()) {
            return 0.0f;
        }
        Object object2 = arrayList1.get(0);
        float f2 = ((Nv)object2).a.i.b();
        int v2 = G9.F(arrayList1);
        if(1 <= v2) {
            for(int v3 = 1; true; ++v3) {
                Object object3 = arrayList1.get(v3);
                float f3 = ((Nv)object3).a.i.b();
                if(Float.compare(f2, f3) < 0) {
                    object2 = object3;
                    f2 = f3;
                }
                if(v3 == v2) {
                    break;
                }
            }
        }
        return ((Nv)object2) == null ? 0.0f : ((Nv)object2).a.i.b();
    }
}

