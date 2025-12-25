import java.util.ArrayList;
import java.util.List;

public interface Ur {
    Vr a(Wr arg1, List arg2, long arg3);

    default int b(Vl vl0, List list0, int v) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(new Td(((Rr)list0.get(v2)), 2, 2, 0));
        }
        long v3 = Fd.e(v, 0, 13);
        return this.a(new am(vl0, vl0.getLayoutDirection()), arrayList0, v3).b();
    }

    default int c(Vl vl0, List list0, int v) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(new Td(((Rr)list0.get(v2)), 1, 2, 0));
        }
        long v3 = Fd.e(v, 0, 13);
        return this.a(new am(vl0, vl0.getLayoutDirection()), arrayList0, v3).b();
    }

    default int d(Vl vl0, List list0, int v) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(new Td(((Rr)list0.get(v2)), 2, 1, 0));
        }
        long v3 = Fd.e(0, v, 7);
        return this.a(new am(vl0, vl0.getLayoutDirection()), arrayList0, v3).a();
    }

    default int e(Vl vl0, List list0, int v) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(new Td(((Rr)list0.get(v2)), 1, 1, 0));
        }
        long v3 = Fd.e(0, v, 7);
        return this.a(new am(vl0, vl0.getLayoutDirection()), arrayList0, v3).a();
    }
}

