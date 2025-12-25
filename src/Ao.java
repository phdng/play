import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class Ao {
    public final xo a;
    public final bo b;
    public final long c;
    public final bo d;
    public final int e;
    public final int f;
    public final m6 g;
    public final n6 h;
    public final boolean i;
    public final int j;
    public final int k;
    public final long l;
    public final Ko m;

    public Ao(long v, xo xo0, bo bo0, int v1, int v2, m6 m60, n6 n60, boolean z, int v3, int v4, long v5, Ko ko0) {
        this.d = bo0;
        this.e = v1;
        this.f = v2;
        this.g = m60;
        this.h = n60;
        this.i = z;
        this.j = v3;
        this.k = v4;
        this.l = v5;
        this.m = ko0;
        this.a = xo0;
        this.b = bo0;
        this.c = Fd.e(xb.h(v), 0x7FFFFFFF, 5);
    }

    public final Do a(int v) {
        List list1;
        Object object0 = this.a.d(v);
        Object object1 = this.a.b(v);
        bo bo0 = this.b;
        HashMap hashMap0 = bo0.C;
        List list0 = (List)hashMap0.get(v);
        if(list0 == null) {
            Object object2 = bo0.B.d(v);
            Object object3 = bo0.B.b(v);
            dj dj0 = bo0.z.a(object2, v, object3);
            List list2 = bo0.A.C(object2, dj0);
            int v1 = list2.size();
            ArrayList arrayList0 = new ArrayList(v1);
            for(int v2 = 0; v2 < v1; ++v2) {
                arrayList0.add(((Rr)list2.get(v2)).b(this.c));
            }
            hashMap0.put(v, arrayList0);
            list1 = arrayList0;
        }
        else {
            list1 = list0;
        }
        jn jn0 = this.d.A.getLayoutDirection();
        return new Do(v, list1, this.g, this.h, jn0, this.i, this.j, this.k, (v == this.e - 1 ? 0 : this.f), this.l, object0, object1, this.m.p);
    }
}

