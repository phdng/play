import java.util.ArrayList;
import java.util.List;

public final class Dt extends U6 {
    public final is b;
    public final E4 c;
    public final Wp d;
    public Jt e;
    public mx f;
    public boolean g;
    public boolean h;
    public boolean i;

    public Dt(is is0) {
        super(2);
        this.b = is0;
        E4 e40 = new E4(3);
        e40.c = new long[2];
        this.c = e40;
        this.d = new Wp(2);
        this.h = true;
        this.i = true;
    }

    @Override  // U6
    public final boolean a(Wp wp0, in in0, vi vi0, boolean z) {
        boolean z3;
        Object object2;
        int v9;
        E4 e40;
        Wp wp1;
        boolean z1 = super.a(wp0, in0, vi0, z);
        is is0 = this.b;
        if(!is0.L) {
            return true;
        }
        bt bt0 = null;
        while(is0 != null) {
            if(is0 instanceof wx) {
                this.e = Lm.U(((wx)is0), 16);
            }
            else if((is0.B & 16) != 0 && is0 instanceof ke) {
                is is1 = ((ke)is0).N;
                int v = 0;
                while(is1 != null) {
                    if((is1.B & 16) != 0) {
                        ++v;
                        if(v == 1) {
                            is0 = is1;
                        }
                        else {
                            if(bt0 == null) {
                                bt0 = new bt(new is[16]);
                            }
                            if(is0 != null) {
                                bt0.b(is0);
                                is0 = null;
                            }
                            bt0.b(is1);
                        }
                    }
                    is1 = is1.E;
                }
                if(v != 1) {
                    goto label_27;
                }
                continue;
            }
        label_27:
            is0 = Lm.o(bt0);
        }
        int v1 = wp0.c();
        int v2 = 0;
        while(true) {
            wp1 = this.d;
            e40 = this.c;
            if(v2 >= v1) {
                break;
            }
            long v3 = wp0.a(v2);
            tx tx0 = (tx)wp0.d(v2);
            int v4 = e40.b;
            int v5 = 0;
            while(true) {
                if(v5 < v4) {
                    if(((long[])e40.c)[v5] == v3) {
                        List list0 = tx0.k;
                        List list1 = Jg.z;
                        if(list0 == null) {
                            list0 = list1;
                        }
                        ArrayList arrayList0 = new ArrayList(list0.size());
                        List list2 = tx0.k;
                        if(list2 != null) {
                            list1 = list2;
                        }
                        int v6 = list1.size();
                        for(int v7 = 0; v7 < v6; ++v7) {
                            Object object0 = list1.get(v7);
                            long v8 = this.e.m(in0, ((Yj)object0).b);
                            arrayList0.add(new Yj(((Yj)object0).a, v8, ((Yj)object0).c));
                        }
                        v9 = v1;
                        long v10 = this.e.m(in0, tx0.g);
                        long v11 = this.e.m(in0, tx0.c);
                        tx tx1 = new tx(tx0.a, tx0.b, v11, tx0.d, tx0.e, tx0.f, v10, tx0.h, tx0.i, arrayList0, tx0.j, tx0.l);
                        tx1.m = tx0.m;
                        wp1.b(v3, tx1);
                        break;
                    }
                    else {
                        ++v5;
                        continue;
                    }
                }
                v9 = v1;
                break;
            }
            ++v2;
            v1 = v9;
        }
        if(wp1.c() == 0) {
            e40.b = 0;
            this.a.f();
            return true;
        }
        for(int v12 = e40.b - 1; -1 < v12; --v12) {
            long v13 = ((long[])e40.c)[v12];
            if(wp0.z) {
                int v14 = wp0.C;
                long[] arr_v = wp0.A;
                Object[] arr_object = wp0.B;
                int v15 = 0;
                for(int v16 = 0; v16 < v14; ++v16) {
                    Object object1 = arr_object[v16];
                    if(object1 != Pr.n) {
                        if(v16 != v15) {
                            arr_v[v15] = arr_v[v16];
                            arr_object[v15] = object1;
                            arr_object[v16] = null;
                        }
                        ++v15;
                    }
                }
                wp0.z = false;
                wp0.C = v15;
            }
            if(Lm.x(wp0.A, wp0.C, v13) < 0) {
                e40.b(v12);
            }
        }
        ArrayList arrayList1 = new ArrayList(wp1.c());
        int v17 = wp1.c();
        for(int v18 = 0; v18 < v17; ++v18) {
            arrayList1.add(wp1.d(v18));
        }
        mx mx0 = new mx(arrayList1, vi0);
        int v19 = arrayList1.size();
        for(int v20 = 0; true; ++v20) {
            object2 = null;
            if(v20 >= v19) {
                break;
            }
            Object object3 = arrayList1.get(v20);
            if(vi0.c(((tx)object3).a)) {
                object2 = object3;
                break;
            }
        }
        if(((tx)object2) != null) {
            boolean z2 = ((tx)object2).d;
            if(!z) {
                this.h = false;
            }
            else if(!this.h && (z2 || ((tx)object2).h)) {
                this.h = !Ik.H(((tx)object2), this.e.B);
            }
            int v21 = 5;
            if(this.h != this.g && (Jk.t(mx0.d, 3) || Jk.t(mx0.d, 4) || Jk.t(mx0.d, 5))) {
                if(this.h) {
                    v21 = 4;
                }
                mx0.d = v21;
            }
            else if(Jk.t(mx0.d, 4) && this.g && !this.i) {
                mx0.d = 3;
            }
            else if(Jk.t(mx0.d, 5) && this.h && z2) {
                mx0.d = 3;
            }
        }
        if(!z1 && Jk.t(mx0.d, 3)) {
            mx mx1 = this.f;
            if(mx1 != null) {
                Object object4 = mx1.a;
                Object object5 = mx0.a;
                if(((List)object4).size() == ((List)object5).size()) {
                    z3 = false;
                    int v22 = ((List)object5).size();
                    for(int v23 = 0; true; ++v23) {
                        if(v23 >= v22) {
                            this.f = mx0;
                            return z3;
                        }
                        tx tx2 = (tx)((List)object4).get(v23);
                        tx tx3 = (tx)((List)object5).get(v23);
                        if(!Wt.b(tx2.c, tx3.c)) {
                            break;
                        }
                    }
                }
            }
        }
        this.f = mx0;
        return true;
    }

    @Override  // U6
    public final void c(vi vi0) {
        super.c(vi0);
        mx mx0 = this.f;
        if(mx0 == null) {
            return;
        }
        this.g = this.h;
        Object object0 = mx0.a;
        int v = ((List)object0).size();
        for(int v1 = 0; v1 < v; ++v1) {
            tx tx0 = (tx)((List)object0).get(v1);
            if(!tx0.d) {
                long v2 = tx0.a;
                if(!vi0.c(v2) || !this.h) {
                    E4 e40 = this.c;
                    int v3 = e40.b;
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if(v2 == ((long[])e40.c)[v4]) {
                            e40.b(v4);
                            break;
                        }
                    }
                }
            }
        }
        this.h = false;
        this.i = Jk.t(mx0.d, 5);
    }

    public final void f() {
        bt bt0 = this.a;
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                ((Dt)arr_object[v1]).f();
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        is is0 = this.b;
        bt bt1 = null;
        while(is0 != null) {
            if(is0 instanceof wx) {
                ((wx)is0).W();
            }
            else if((is0.B & 16) != 0 && is0 instanceof ke) {
                is is1 = ((ke)is0).N;
                int v2 = 0;
                while(is1 != null) {
                    if((is1.B & 16) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            is0 = is1;
                        }
                        else {
                            if(bt1 == null) {
                                bt1 = new bt(new is[16]);
                            }
                            if(is0 != null) {
                                bt1.b(is0);
                                is0 = null;
                            }
                            bt1.b(is1);
                        }
                    }
                    is1 = is1.E;
                }
                if(v2 != 1) {
                    goto label_32;
                }
                continue;
            }
        label_32:
            is0 = Lm.o(bt1);
        }
    }

    public final boolean g(vi vi0) {
        Wp wp0 = this.d;
        boolean z = true;
        if(wp0.c() == 0) {
            z = false;
        }
        else {
            is is0 = this.b;
            if(is0.L) {
                mx mx0 = this.f;
                long v = this.e.B;
                is is1 = is0;
                bt bt0 = null;
                while(is1 != null) {
                    if(is1 instanceof wx) {
                        ((wx)is1).i0(mx0, nx.B, v);
                    }
                    else if((is1.B & 16) != 0 && is1 instanceof ke) {
                        is is2 = ((ke)is1).N;
                        int v1 = 0;
                        while(is2 != null) {
                            if((is2.B & 16) != 0) {
                                ++v1;
                                if(v1 == 1) {
                                    is1 = is2;
                                }
                                else {
                                    if(bt0 == null) {
                                        bt0 = new bt(new is[16]);
                                    }
                                    if(is1 != null) {
                                        bt0.b(is1);
                                        is1 = null;
                                    }
                                    bt0.b(is2);
                                }
                            }
                            is2 = is2.E;
                        }
                        if(v1 != 1) {
                            goto label_31;
                        }
                        continue;
                    }
                label_31:
                    is1 = Lm.o(bt0);
                }
                if(is0.L) {
                    bt bt1 = this.a;
                    int v2 = bt1.B;
                    if(v2 > 0) {
                        Object[] arr_object = bt1.z;
                        int v3 = 0;
                        do {
                            ((Dt)arr_object[v3]).g(vi0);
                            ++v3;
                        }
                        while(v3 < v2);
                    }
                }
            }
            else {
                z = false;
            }
        }
        this.c(vi0);
        int v4 = wp0.C;
        Object[] arr_object1 = wp0.B;
        for(int v5 = 0; v5 < v4; ++v5) {
            arr_object1[v5] = null;
        }
        wp0.C = 0;
        wp0.z = false;
        this.e = null;
        return z;
    }

    public final boolean h(vi vi0, boolean z) {
        if(this.d.c() != 0) {
            is is0 = this.b;
            if(is0.L) {
                mx mx0 = this.f;
                long v = this.e.B;
                is is1 = is0;
                bt bt0 = null;
                while(is1 != null) {
                    if(is1 instanceof wx) {
                        ((wx)is1).i0(mx0, nx.z, v);
                    }
                    else if((is1.B & 16) != 0 && is1 instanceof ke) {
                        is is2 = ((ke)is1).N;
                        int v1 = 0;
                        while(is2 != null) {
                            if((is2.B & 16) != 0) {
                                ++v1;
                                if(v1 == 1) {
                                    is1 = is2;
                                }
                                else {
                                    if(bt0 == null) {
                                        bt0 = new bt(new is[16]);
                                    }
                                    if(is1 != null) {
                                        bt0.b(is1);
                                        is1 = null;
                                    }
                                    bt0.b(is2);
                                }
                            }
                            is2 = is2.E;
                        }
                        if(v1 != 1) {
                            goto label_29;
                        }
                        continue;
                    }
                label_29:
                    is1 = Lm.o(bt0);
                }
                if(is0.L) {
                    bt bt1 = this.a;
                    int v2 = bt1.B;
                    if(v2 > 0) {
                        Object[] arr_object = bt1.z;
                        int v3 = 0;
                        while(true) {
                            ((Dt)arr_object[v3]).h(vi0, z);
                            ++v3;
                            if(v3 >= v2) {
                                break;
                            }
                        }
                    }
                }
                if(is0.L) {
                    bt bt2 = null;
                    while(is0 != null) {
                        if(is0 instanceof wx) {
                            ((wx)is0).i0(mx0, nx.A, v);
                        }
                        else if((is0.B & 16) != 0 && is0 instanceof ke) {
                            is is3 = ((ke)is0).N;
                            int v4 = 0;
                            while(is3 != null) {
                                if((is3.B & 16) != 0) {
                                    ++v4;
                                    if(v4 == 1) {
                                        is0 = is3;
                                    }
                                    else {
                                        if(bt2 == null) {
                                            bt2 = new bt(new is[16]);
                                        }
                                        if(is0 != null) {
                                            bt2.b(is0);
                                            is0 = null;
                                        }
                                        bt2.b(is3);
                                    }
                                }
                                is3 = is3.E;
                            }
                            if(v4 != 1) {
                                goto label_64;
                            }
                            continue;
                        }
                    label_64:
                        is0 = Lm.o(bt2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.a + ", pointerIds=" + this.c + ')';
    }
}

