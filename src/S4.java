import java.util.ArrayList;
import java.util.List;

public abstract class S4 {
    public static final R4 a;

    static {
        S4.a = new R4("", null, 6);
    }

    public static final ArrayList a(List list0, int v, int v1) {
        if(v > v1) {
            throw new IllegalArgumentException(("start (" + v + ") should be less than or equal to end (" + v1 + ')').toString());
        }
        if(list0 != null) {
            ArrayList arrayList0 = new ArrayList(list0.size());
            int v2 = list0.size();
            for(int v4 = 0; v4 < v2; ++v4) {
                Object object0 = list0.get(v4);
                if(S4.c(v, v1, ((Q4)object0).b, ((Q4)object0).c)) {
                    arrayList0.add(object0);
                }
            }
            ArrayList arrayList1 = new ArrayList(arrayList0.size());
            int v5 = arrayList0.size();
            for(int v3 = 0; v3 < v5; ++v3) {
                Q4 q40 = (Q4)arrayList0.get(v3);
                arrayList1.add(new Q4(q40.a, Math.max(v, q40.b) - v, Math.min(v1, q40.c) - v, q40.d));
            }
            return arrayList1.isEmpty() ? null : arrayList1;
        }
        return null;
    }

    public static final List b(R4 r40, int v, int v1) {
        if(v == v1) {
            return null;
        }
        List list0 = r40.b;
        if(list0 == null) {
            return null;
        }
        if(v == 0 && v1 >= r40.a.length()) {
            return list0;
        }
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v2 = list0.size();
        for(int v4 = 0; v4 < v2; ++v4) {
            Object object0 = list0.get(v4);
            if(S4.c(v, v1, ((Q4)object0).b, ((Q4)object0).c)) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList(arrayList0.size());
        int v5 = arrayList0.size();
        for(int v3 = 0; v3 < v5; ++v3) {
            Q4 q40 = (Q4)arrayList0.get(v3);
            list1.add(new Q4(Lk.m0(q40.b, v, v1) - v, Lk.m0(q40.c, v, v1) - v, q40.a));
        }
        return list1;
    }

    public static final boolean c(int v, int v1, int v2, int v3) {
        if(Math.max(v, v2) >= Math.min(v1, v3) && (v > v2 || v3 > v1 || v1 == v3 && (v2 == v3 ? 1 : 0) != (v == v1 ? 1 : 0))) {
            if(v2 <= v && v1 <= v3) {
                return v3 == v1 ? (v == v1 ? 1 : 0) == (v2 == v3 ? 1 : 0) : true;
            }
            return false;
        }
        return true;
    }
}

