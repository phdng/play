import java.util.ArrayList;

public final class Gu extends Su {
    public static final Gu c;

    static {
        Gu.c = new Gu(1, 0, 2);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        int v = oj0.c(0);
        if(eD0.m == 0) {
            if(v >= 0) {
                if(v != 0) {
                    int v1 = eD0.r;
                    int v2 = eD0.t;
                    int v3 = eD0.s;
                    int v4 = v1;
                    while(v > 0) {
                        v4 += eD0.b[eD0.o(v4) * 5 + 3];
                        if(v4 <= v3) {
                            --v;
                            continue;
                        }
                        qJ.x("Parameter offset is out of bounds");
                        throw null;
                    }
                    int v5 = eD0.b[eD0.o(v4) * 5 + 3];
                    int v6 = eD0.h;
                    int v7 = eD0.f(eD0.b, eD0.o(v4));
                    int v8 = v4 + v5;
                    int v9 = eD0.f(eD0.b, eD0.o(v8));
                    int v10 = v9 - v7;
                    eD0.r(v10, Math.max(eD0.r - 1, 0));
                    eD0.q(v5);
                    int[] arr_v = eD0.b;
                    int v11 = eD0.o(v8);
                    p5.Z(arr_v, arr_v, eD0.o(v1) * 5, v11 * 5, v5 * 5 + v11 * 5);
                    if(v10 > 0) {
                        p5.a0(eD0.c, eD0.c, v6, eD0.g(v7 + v10), eD0.g(v9 + v10));
                    }
                    int v12 = v7 + v10;
                    int v13 = eD0.j;
                    int v14 = eD0.k;
                    int v15 = eD0.l;
                    for(int v16 = v1; v16 < v1 + v5; ++v16) {
                        int v17 = eD0.o(v16);
                        arr_v[v17 * 5 + 4] = ED.h(ED.h(eD0.f(arr_v, v17) - (v12 - v6), (v15 >= v17 ? v13 : 0), v14, eD0.c.length), eD0.j, eD0.k, eD0.c.length);
                    }
                    int v18 = eD0.n();
                    int v19 = Lk.s(eD0.d, v8, v18);
                    ArrayList arrayList0 = new ArrayList();
                    if(v19 >= 0) {
                        while(v19 < eD0.d.size()) {
                            J1 j10 = (J1)eD0.d.get(v19);
                            int v20 = eD0.c(j10);
                            if(v20 < v8 || v20 >= v8 + v5) {
                                break;
                            }
                            arrayList0.add(j10);
                            eD0.d.remove(v19);
                        }
                    }
                    int v21 = arrayList0.size();
                    for(int v22 = 0; v22 < v21; ++v22) {
                        J1 j11 = (J1)arrayList0.get(v22);
                        int v23 = eD0.c(j11) + (v1 - v8);
                        j11.a = v23 >= eD0.f ? -(v18 - v23) : v23;
                        int v24 = Lk.s(eD0.d, v23, v18);
                        eD0.d.add(v24, j11);
                    }
                    if(eD0.z(v8, v5)) {
                        qJ.x("Unexpectedly removed anchors");
                        throw null;
                    }
                    eD0.l(v2, eD0.s, v1);
                    if(v10 > 0) {
                        eD0.A(v12, v10, v8 - 1);
                        return;
                    }
                }
                return;
            }
            qJ.x("Parameter offset is out of bounds");
            throw null;
        }
        qJ.x("Cannot move a group while inserting");
        throw null;
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Su
    public final String b(int v) {
        return Lk.u0(v, 0) ? "offset" : super.b(v);
    }
}

