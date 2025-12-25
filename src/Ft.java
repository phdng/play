import androidx.compose.ui.node.a;
import androidx.compose.ui.node.b;
import java.util.HashSet;

public final class Ft {
    public final int a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public Ft(a a0) {
        this.a = 0;
        super();
        this.b = a0;
        vl vl0 = new vl(a0);
        this.c = vl0;
        this.d = vl0;
        this.e = vl0.f0;
        this.f = vl0.f0;
    }

    public Ft(h2 h20) {
        this.a = 1;
        super();
        this.b = new BE(h20);
        this.c = ni.T;
        this.d = ni.U;
        this.e = ni.V;
        this.f = ni.P;
        this.g = ni.Q;
        this.h = ni.R;
        this.i = ni.S;
    }

    public static final void a(Ft ft0, is is0, Jt jt0) {
        ft0.getClass();
        for(is is1 = is0.D; is1 != null; is1 = is1.D) {
            if(is1 == b.a) {
                a a0 = ((a)ft0.b).q();
                jt0.J = a0 == null ? null : ((vl)a0.V.c);
                ft0.d = jt0;
                return;
            }
            if((is1.B & 2) != 0) {
                break;
            }
            is1.C0(jt0);
        }
    }

    public static is b(hs hs0, is is0) {
        is is1;
        if(hs0 instanceof ns) {
            is1 = ((ns)hs0).f();
            is1.B = Lk.c0(is1);
        }
        else {
            b6 b60 = new b6();  // initializer: Lis;-><init>()V
            b60.B = Lk.a0(hs0);
            b60.M = hs0;
            b60.O = new HashSet();
            is1 = b60;
        }
        if(is1.L) {
            throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        is1.H = true;
        is is2 = is0.E;
        if(is2 != null) {
            is2.D = is1;
            is1.E = is2;
        }
        is0.E = is1;
        is1.D = is0;
        return is1;
    }

    public static is c(is is0) {
        if(is0.L) {
            Lk.V(is0, -1, 2);
            is0.B0();
            is0.v0();
        }
        is is1 = is0.E;
        is is2 = is0.D;
        if(is1 != null) {
            is1.D = is2;
            is0.E = null;
        }
        if(is2 != null) {
            is2.E = is1;
            is0.D = null;
        }
        return is2;
    }

    public boolean d(int v) {
        return (v & ((is)this.f).C) != 0;
    }

    public void e(sv sv0, bj bj0, Zi zi0) {
        ((BE)this.b).c(sv0, bj0, zi0);
    }

    public void f() {
        for(is is0 = (is)this.f; is0 != null; is0 = is0.E) {
            is0.A0();
            if(is0.H) {
                Lk.U(is0);
            }
            if(is0.I) {
                Lk.X(is0);
            }
            is0.H = false;
            is0.I = false;
        }
    }

    public void g(int v, bt bt0, bt bt1, is is0, boolean z) {
        Ft ft0;
        int v14;
        int v13;
        int v12;
        Ql ql4;
        int v31;
        int v30;
        int v28;
        int v27;
        Ql ql3;
        Ql ql2;
        int v22;
        int v21;
        Et et0 = (Et)this.i;
        if(et0 == null) {
            et0 = new Et(this, is0, v, bt0, bt1, z);
            this.i = et0;
        }
        else {
            et0.a = is0;
            et0.b = v;
            et0.c = bt0;
            et0.d = bt1;
            et0.e = z;
        }
        int v1 = bt0.B - v;
        int v2 = bt1.B - v;
        int v3 = (v1 + v2 + 1) / 2;
        Ql ql0 = new Ql(v3 * 3);
        Ql ql1 = new Ql(v3 * 4);
        ql1.d(0, v1, 0, v2);
        int v4 = v3 * 2 + 1;
        int[] arr_v = new int[v4];
        int[] arr_v1 = new int[v4];
        int[] arr_v2 = new int[5];
        int v5;
        while((v5 = ql1.b) != 0) {
            int[] arr_v3 = ql1.a;
            ql1.b = v5 - 1;
            int v6 = arr_v3[v5 - 1];
            ql1.b = v5 - 2;
            int v7 = arr_v3[v5 - 2];
            ql1.b = v5 - 3;
            int v8 = arr_v3[v5 - 3];
            ql1.b = v5 - 4;
            int v9 = arr_v3[v5 - 4];
            int v10 = v8 - v9;
            int v11 = v6 - v7;
            if(v10 >= 1 && v11 >= 1) {
                int v15 = (v10 + v11 + 1) / 2;
                int v16 = v4 / 2;
                arr_v[v16 + 1] = v9;
                arr_v1[v16 + 1] = v8;
                v14 = v4;
                int v17 = 0;
                while(v17 < v15) {
                    int v18 = v10 - v11;
                    boolean z1 = Math.abs(v18) % 2 == 1;
                    int v19 = -v17;
                    int v20 = v19;
                    while(v20 <= v17) {
                        if(v20 == v19) {
                            v12 = v1;
                            v13 = v2;
                        }
                        else {
                            if(v20 == v17) {
                                v12 = v1;
                                v13 = v2;
                            }
                            else {
                                v12 = v1;
                                v13 = v2;
                                if(arr_v[v20 + 1 + v16] > arr_v[v20 - 1 + v16]) {
                                    goto label_63;
                                }
                            }
                            v21 = arr_v[v20 - 1 + v16];
                            v22 = v21 + 1;
                            goto label_65;
                        }
                    label_63:
                        v21 = arr_v[v20 + 1 + v16];
                        v22 = v21;
                    label_65:
                        int v23 = v22 - v9 + v7 - v20;
                        int v24 = v17 == 0 || v22 != v21 ? v23 : v23 - 1;
                        ql2 = ql1;
                        int v25;
                        for(v25 = v23; v22 < v8 && v25 < v6 && et0.a(v22, v25); ++v25) {
                            ++v22;
                        }
                        arr_v[v16 + v20] = v22;
                        if(z1) {
                            int v26 = v18 - v20;
                            ql3 = ql0;
                            if(v26 >= v19 + 1 && v26 <= v17 - 1 && arr_v1[v16 + v26] <= v22) {
                                arr_v2[0] = v21;
                                arr_v2[1] = v24;
                                arr_v2[2] = v22;
                                arr_v2[3] = v25;
                                arr_v2[4] = 0;
                                v27 = v8;
                                v28 = v6;
                                goto label_129;
                            }
                        }
                        else {
                            ql3 = ql0;
                        }
                        v20 += 2;
                        ql1 = ql2;
                        v1 = v12;
                        v2 = v13;
                        ql0 = ql3;
                    }
                    v12 = v1;
                    v13 = v2;
                    ql3 = ql0;
                    ql2 = ql1;
                    boolean z2 = v18 % 2 == 0;
                    int v29 = v19;
                    while(v29 <= v17) {
                        if(v29 == v19 || v29 != v17 && arr_v1[v29 + 1 + v16] < arr_v1[v29 - 1 + v16]) {
                            v30 = arr_v1[v29 + 1 + v16];
                            v31 = v30;
                        }
                        else {
                            v30 = arr_v1[v29 - 1 + v16];
                            v31 = v30 - 1;
                        }
                        int v32 = v6 - (v8 - v31 - v29);
                        int v33 = v17 == 0 || v31 != v30 ? v32 : v32 + 1;
                        while(true) {
                            if(v31 > v9 && v32 > v7) {
                                v27 = v8;
                                v28 = v6;
                                if(et0.a(v31 - 1, v32 - 1)) {
                                    --v31;
                                    --v32;
                                    v8 = v27;
                                    v6 = v28;
                                    continue;
                                }
                                else {
                                    break;
                                }
                            }
                            v27 = v8;
                            v28 = v6;
                            break;
                        }
                        arr_v1[v16 + v29] = v31;
                        if(z2) {
                            int v34 = v18 - v29;
                            if(v34 >= v19 && v34 <= v17 && arr_v[v16 + v34] >= v31) {
                                arr_v2[0] = v31;
                                arr_v2[1] = v32;
                                arr_v2[2] = v30;
                                arr_v2[3] = v33;
                                arr_v2[4] = 1;
                            label_129:
                                if(pl.t(arr_v2) > 0) {
                                    int v35 = arr_v2[1];
                                    int v36 = arr_v2[3] - v35;
                                    int v37 = arr_v2[0];
                                    int v38 = arr_v2[2] - v37;
                                    if(v36 == v38) {
                                        ql0 = ql3;
                                        ql0.c(v37, v35, v38);
                                    }
                                    else if(arr_v2[4] == 0) {
                                        ql0 = ql3;
                                        if(v36 > v38) {
                                            ql0.c(v37, v35 + 1, pl.t(arr_v2));
                                        }
                                        else {
                                            ql0.c(v37 + 1, v35, pl.t(arr_v2));
                                        }
                                    }
                                    else {
                                        ql0 = ql3;
                                        ql0.c(v37, v35, pl.t(arr_v2));
                                    }
                                }
                                else {
                                    ql0 = ql3;
                                }
                                ql4 = ql2;
                                ql4.d(v9, arr_v2[0], v7, arr_v2[1]);
                                ql4.d(arr_v2[2], v27, arr_v2[3], v28);
                                goto label_166;
                            }
                        }
                        v29 += 2;
                        v6 = v28;
                        v8 = v27;
                    }
                    ql0 = ql3;
                    ++v17;
                    v1 = v12;
                    v2 = v13;
                    ql1 = ql2;
                }
                v12 = v1;
                v13 = v2;
            }
            else {
                v12 = v1;
                v13 = v2;
                v14 = v4;
            }
            ql4 = ql1;
        label_166:
            v4 = v14;
            ql1 = ql4;
            v1 = v12;
            v2 = v13;
        }
        int v39 = ql0.b;
        if(v39 % 3 != 0) {
            throw new IllegalStateException("Array size not a multiple of 3");
        }
        if(v39 > 3) {
            ql0.e(0, v39 - 3);
        }
        ql0.c(v1, v2, 0);
        int v40 = 0;
        int v41 = 0;
        int v42 = 0;
        while(v40 < ql0.b) {
            int[] arr_v4 = ql0.a;
            int v43 = arr_v4[v40];
            int v44 = arr_v4[v40 + 2];
            int v45 = v43 - v44;
            int v46 = arr_v4[v40 + 1] - v44;
            v40 += 3;
            while(true) {
                ft0 = et0.f;
                if(v41 >= v45) {
                    break;
                }
                is is1 = et0.a.E;
                ft0.getClass();
                if((is1.B & 2) != 0) {
                    Jt jt0 = is1.G.J;
                    Jt jt1 = is1.G.I;
                    if(jt0 != null) {
                        jt0.I = jt1;
                    }
                    jt1.J = jt0;
                    Ft.a(ft0, et0.a, jt1);
                }
                et0.a = Ft.c(is1);
                ++v41;
            }
            while(v42 < v46) {
                is is2 = et0.a;
                hs hs0 = (hs)et0.d.z[et0.b + v42];
                ft0.getClass();
                is is3 = Ft.b(hs0, is2);
                et0.a = is3;
                if(et0.e) {
                    Jt jt2 = is3.E.G;
                    qn qn0 = Lm.t(is3);
                    if(qn0 == null) {
                        et0.a.C0(jt2);
                    }
                    else {
                        sn sn0 = new sn(((a)ft0.b), qn0);
                        et0.a.C0(sn0);
                        Ft.a(ft0, et0.a, sn0);
                        sn0.J = jt2.J;
                        sn0.I = jt2;
                        jt2.J = sn0;
                    }
                    et0.a.u0();
                    et0.a.A0();
                    Lk.U(et0.a);
                }
                else {
                    is3.H = true;
                }
                ++v42;
            }
            while(v44 > 0) {
                et0.a = et0.a.E;
                int v47 = et0.b;
                hs hs1 = (hs)et0.c.z[v47 + v41];
                hs hs2 = (hs)et0.d.z[v47 + v42];
                if(Jk.j(hs1, hs2)) {
                    ft0.getClass();
                }
                else {
                    is is4 = et0.a;
                    ft0.getClass();
                    Ft.i(hs1, hs2, is4);
                }
                ++v41;
                ++v42;
                --v44;
            }
        }
        is is5 = ((uG)this.e).D;
        int v48 = 0;
        while(is5 != null && is5 != b.a) {
            v48 |= is5.B;
            is5.C = v48;
            is5 = is5.D;
        }
    }

    public void h() {
        sn sn0;
        a a0;
        is is0 = ((uG)this.e).D;
        vl vl0 = (vl)this.c;
        while(true) {
            a0 = (a)this.b;
            if(is0 == null) {
                break;
            }
            qn qn0 = Lm.t(is0);
            if(qn0 == null) {
                is0.C0(vl0);
            }
            else {
                Jt jt0 = is0.G;
                if(jt0 == null) {
                    sn0 = new sn(a0, qn0);
                    is0.C0(sn0);
                }
                else {
                    sn0 = (sn)jt0;
                    qn qn1 = sn0.f0;
                    sn0.f0 = qn0;
                    if(qn1 != is0) {
                        qv qv0 = sn0.Z;
                        if(qv0 != null) {
                            qv0.invalidate();
                        }
                    }
                }
                vl0.J = sn0;
                sn0.I = vl0;
                vl0 = sn0;
            }
            is0 = is0.D;
        }
        a a1 = a0.q();
        vl0.J = a1 == null ? null : ((vl)a1.V.c);
        this.d = vl0;
    }

    public static void i(hs hs0, hs hs1, is is0) {
        if(hs0 instanceof ns && hs1 instanceof ns) {
            ((ns)hs1).g(is0);
            if(is0.L) {
                Lk.X(is0);
                return;
            }
            is0.I = true;
            return;
        }
        if(!(is0 instanceof b6)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        if(((b6)is0).L) {
            ((b6)is0).E0();
        }
        ((b6)is0).M = hs1;
        ((b6)is0).B = Lk.a0(hs1);
        if(((b6)is0).L) {
            ((b6)is0).D0(false);
        }
        if(is0.L) {
            Lk.X(is0);
            return;
        }
        is0.I = true;
    }

    @Override
    public String toString() {
        if(this.a != 0) {
            return super.toString();
        }
        StringBuilder stringBuilder0 = new StringBuilder("[");
        is is0 = (is)this.f;
        uG uG0 = (uG)this.e;
        if(is0 == uG0) {
            stringBuilder0.append("]");
            return stringBuilder0.toString();
        }
        while(is0 != null && is0 != uG0) {
            stringBuilder0.append(String.valueOf(is0));
            if(is0.E == uG0) {
                stringBuilder0.append("]");
                return stringBuilder0.toString();
            }
            stringBuilder0.append(",");
            is0 = is0.E;
        }
        return stringBuilder0.toString();
    }
}

