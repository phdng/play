import java.util.Collections;
import java.util.List;

public final class Jy extends bn implements bj {
    public final int A;
    public final int B;
    public final Object C;
    public final Object D;

    public Jy(int v, int v1, Object object0, Object object1) {
        this.A = v1;
        this.C = object0;
        this.B = v;
        this.D = object1;
        super(1);
    }

    public Jy(int v, BH bH0, Wy wy0) {
        this.A = 3;
        this.B = v;
        this.C = bH0;
        this.D = wy0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        db db1;
        ZH zH0 = null;
        PJ pJ0 = PJ.a;
        int v = 0;
        Object object1 = this.D;
        Object object2 = this.C;
        int v1 = this.B;
        switch(this.A) {
            case 0: {
                db db0 = (db)object0;
                if(((Ky)object2).e == v1 && Jk.j(((Qs)object1), ((Ky)object2).f) && db0 instanceof hb) {
                    long[] arr_v = ((Qs)object1).a;
                    int v26 = arr_v.length - 2;
                    if(v26 >= 0) {
                        int v27 = 0;
                        while(true) {
                            long v28 = arr_v[v27];
                            if((~v28 << 7 & v28 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_359;
                            }
                            int v29 = 8 - (~(v27 - v26) >>> 0x1F);
                            while(v < v29) {
                                if((v28 & 0xFFL) < 0x80L) {
                                    int v30 = (v27 << 3) + v;
                                    Object object3 = ((Qs)object1).b[v30];
                                    boolean z = ((Qs)object1).c[v30] != v1;
                                    if(z) {
                                        db1 = db0;
                                        ((hb)db0).F.v(object3, ((Ky)object2));
                                        we we0 = object3 instanceof we ? ((we)object3) : null;
                                        if(we0 != null) {
                                            if(!((Ts)((hb)db0).F.A).b(we0)) {
                                                ((hb)db0).H.w(we0);
                                            }
                                            Ts ts0 = ((Ky)object2).g;
                                            if(ts0 != null) {
                                                ts0.g(we0);
                                                if(ts0.e == 0) {
                                                    ((Ky)object2).g = null;
                                                }
                                            }
                                        }
                                    }
                                    else {
                                        db1 = db0;
                                    }
                                    if(z) {
                                        ((Qs)object1).e(v30);
                                    }
                                }
                                else {
                                    db1 = db0;
                                }
                                v28 >>= 8;
                                ++v;
                                db0 = db1;
                            }
                            db db2 = db0;
                            if(v29 == 8) {
                                goto label_360;
                            label_359:
                                db2 = db0;
                            label_360:
                                if(v27 != v26) {
                                    ++v27;
                                    db0 = db2;
                                    v = 0;
                                    continue;
                                }
                            }
                            goto label_365;
                        }
                    }
                    else {
                    label_365:
                        if(((Qs)object1).e == 0) {
                            ((Ky)object2).f = null;
                        }
                    }
                }
                return pJ0;
            }
            case 1: {
                int v31 = Lk.m0(((MB)object2).M.a.g(), 0, v1);
                int v32 = ((MB)object2).N ? v31 - v1 : -v31;
                boolean z1 = ((MB)object2).O;
                if(z1) {
                    v = v32;
                }
                Zp.g(((Zp)object0), ((Sw)object1), (z1 ? 0 : v32), v);
                return pJ0;
            }
            case 2: {
                zt zt0 = ((SB)object2).f.l();
                long v33 = zt0 == null ? Wt.b : zt0.o(((Wt)object0).a, v1);
                long v34 = Wt.f(((Wt)object0).a, v33);
                Xu xu0 = Xu.A;
                long v35 = ((SB)object2).b == xu0 ? Wt.a(v34, 1) : Wt.a(v34, 2);
                if(((SB)object2).d) {
                    v35 = Wt.h(v35, -1.0f);
                }
                long v36 = ((SB)object2).d(((xB)object1).a((((SB)object2).b == xu0 ? Wt.d(v35) : Wt.e(v35))));
                if(((SB)object2).d) {
                    v36 = Wt.h(v36, -1.0f);
                }
                long v37 = Wt.f(v34, v36);
                zt zt1 = ((SB)object2).f.l();
                if(zt1 != null) {
                    long v38 = zt1.J(v36, v37, this.B);
                    return new Wt(Wt.g(Wt.g(v33, v36), v38));
                }
                return new Wt(Wt.g(Wt.g(v33, v36), Wt.b));
            }
            default: {
                EH eH0 = (EH)object0;
                int v2 = C4.v(v1);
                BH bH0 = (BH)object2;
                switch(v2) {
                    case 0: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(sI.b(eH0.f)) {
                                eH0.i();
                                return pJ0;
                            }
                            if(eH0.f()) {
                                int v12 = sI.e(eH0.f);
                                eH0.p(v12, v12);
                                return pJ0;
                            }
                            int v13 = sI.d(eH0.f);
                            eH0.p(v13, v13);
                            return pJ0;
                        }
                        break;
                    }
                    case 1: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(sI.b(eH0.f)) {
                                eH0.l();
                                return pJ0;
                            }
                            if(eH0.f()) {
                                int v14 = sI.d(eH0.f);
                                eH0.p(v14, v14);
                                return pJ0;
                            }
                            int v15 = sI.e(eH0.f);
                            eH0.p(v15, v15);
                            return pJ0;
                        }
                        break;
                    }
                    case 2: {
                        rI rI2 = eH0.e;
                        rI2.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                rI2.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer4 = eH0.d();
                                    if(integer4 != null) {
                                        int v16 = integer4.intValue();
                                        eH0.p(v16, v16);
                                        return pJ0;
                                    }
                                }
                            }
                            else {
                                rI2.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer5 = eH0.e();
                                    if(integer5 != null) {
                                        int v17 = integer5.intValue();
                                        eH0.p(v17, v17);
                                        return pJ0;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 3: {
                        rI rI3 = eH0.e;
                        rI3.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                rI3.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer6 = eH0.e();
                                    if(integer6 != null) {
                                        int v18 = integer6.intValue();
                                        eH0.p(v18, v18);
                                        return pJ0;
                                    }
                                }
                            }
                            else {
                                rI3.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer7 = eH0.d();
                                    if(integer7 != null) {
                                        int v19 = integer7.intValue();
                                        eH0.p(v19, v19);
                                        return pJ0;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 4: {
                        eH0.j();
                        return pJ0;
                    }
                    case 5: {
                        eH0.k();
                        return pJ0;
                    }
                    case 6: {
                        eH0.n();
                        return pJ0;
                    }
                    case 7: {
                        eH0.m();
                        return pJ0;
                    }
                    case 8: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                eH0.n();
                                return pJ0;
                            }
                            eH0.m();
                            return pJ0;
                        }
                        break;
                    }
                    case 9: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                eH0.m();
                                return pJ0;
                            }
                            eH0.n();
                            return pJ0;
                        }
                        break;
                    }
                    case 10: {
                        if(eH0.g.a.length() > 0) {
                            oI oI2 = eH0.c;
                            if(oI2 != null) {
                                int v20 = eH0.g(oI2, -1);
                                eH0.p(v20, v20);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    case 11: {
                        if(eH0.g.a.length() > 0) {
                            oI oI3 = eH0.c;
                            if(oI3 != null) {
                                int v21 = eH0.g(oI3, 1);
                                eH0.p(v21, v21);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    case 12: {
                        if(eH0.g.a.length() > 0) {
                            pI pI2 = eH0.i;
                            if(pI2 != null) {
                                int v22 = eH0.h(pI2, -1);
                                eH0.p(v22, v22);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    case 13: {
                        if(eH0.g.a.length() > 0) {
                            pI pI3 = eH0.i;
                            if(pI3 != null) {
                                int v23 = eH0.h(pI3, 1);
                                eH0.p(v23, v23);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    case 14: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            eH0.p(0, 0);
                            return pJ0;
                        }
                        break;
                    }
                    case 15: {
                        eH0.e.a = null;
                        R4 r41 = eH0.g;
                        if(r41.a.length() > 0) {
                            int v24 = r41.a.length();
                            eH0.p(v24, v24);
                            return pJ0;
                        }
                        break;
                    }
                    case 16: {
                        bH0.b.b(false);
                        return pJ0;
                    }
                    case 17: {
                        bH0.b.k();
                        return pJ0;
                    }
                    case 18: {
                        bH0.b.d();
                        return pJ0;
                    }
                    case 19: {
                        List list0 = eH0.a(mC.K);
                        if(list0 != null) {
                            bH0.a(list0);
                            return pJ0;
                        }
                        break;
                    }
                    case 20: {
                        List list1 = eH0.a(mC.L);
                        if(list1 != null) {
                            bH0.a(list1);
                            return pJ0;
                        }
                        break;
                    }
                    case 21: {
                        List list2 = eH0.a(mC.M);
                        if(list2 != null) {
                            bH0.a(list2);
                            return pJ0;
                        }
                        break;
                    }
                    case 22: {
                        List list3 = eH0.a(mC.N);
                        if(list3 != null) {
                            bH0.a(list3);
                            return pJ0;
                        }
                        break;
                    }
                    case 23: {
                        List list4 = eH0.a(mC.O);
                        if(list4 != null) {
                            bH0.a(list4);
                            return pJ0;
                        }
                        break;
                    }
                    case 24: {
                        List list5 = eH0.a(mC.P);
                        if(list5 != null) {
                            bH0.a(list5);
                            return pJ0;
                        }
                        break;
                    }
                    case 25: {
                        eH0.e.a = null;
                        R4 r42 = eH0.g;
                        if(r42.a.length() > 0) {
                            eH0.p(0, r42.a.length());
                            return pJ0;
                        }
                        break;
                    }
                    case 26: {
                        eH0.i();
                        eH0.o();
                        return pJ0;
                    }
                    case 27: {
                        eH0.l();
                        eH0.o();
                        return pJ0;
                    }
                    case 28: {
                        if(eH0.g.a.length() > 0) {
                            oI oI0 = eH0.c;
                            if(oI0 != null) {
                                int v3 = eH0.g(oI0, -1);
                                eH0.p(v3, v3);
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 29: {
                        if(eH0.g.a.length() > 0) {
                            oI oI1 = eH0.c;
                            if(oI1 != null) {
                                int v4 = eH0.g(oI1, 1);
                                eH0.p(v4, v4);
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 30: {
                        if(eH0.g.a.length() > 0) {
                            pI pI0 = eH0.i;
                            if(pI0 != null) {
                                int v5 = eH0.h(pI0, -1);
                                eH0.p(v5, v5);
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 0x1F: {
                        if(eH0.g.a.length() > 0) {
                            pI pI1 = eH0.i;
                            if(pI1 != null) {
                                int v6 = eH0.h(pI1, 1);
                                eH0.p(v6, v6);
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 0x20: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            eH0.p(0, 0);
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 33: {
                        eH0.e.a = null;
                        R4 r40 = eH0.g;
                        if(r40.a.length() > 0) {
                            int v7 = r40.a.length();
                            eH0.p(v7, v7);
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 34: {
                        rI rI0 = eH0.e;
                        rI0.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                rI0.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer0 = eH0.e();
                                    if(integer0 != null) {
                                        int v8 = integer0.intValue();
                                        eH0.p(v8, v8);
                                    }
                                }
                            }
                            else {
                                rI0.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer1 = eH0.d();
                                    if(integer1 != null) {
                                        int v9 = integer1.intValue();
                                        eH0.p(v9, v9);
                                    }
                                }
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 35: {
                        rI rI1 = eH0.e;
                        rI1.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                rI1.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer2 = eH0.d();
                                    if(integer2 != null) {
                                        int v10 = integer2.intValue();
                                        eH0.p(v10, v10);
                                    }
                                }
                            }
                            else {
                                rI1.a = null;
                                if(eH0.g.a.length() > 0) {
                                    Integer integer3 = eH0.e();
                                    if(integer3 != null) {
                                        int v11 = integer3.intValue();
                                        eH0.p(v11, v11);
                                    }
                                }
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 36: {
                        eH0.j();
                        eH0.o();
                        return pJ0;
                    }
                    case 37: {
                        eH0.k();
                        eH0.o();
                        return pJ0;
                    }
                    case 38: {
                        eH0.n();
                        eH0.o();
                        return pJ0;
                    }
                    case 39: {
                        eH0.m();
                        eH0.o();
                        return pJ0;
                    }
                    case 40: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                eH0.n();
                            }
                            else {
                                eH0.m();
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 41: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            if(eH0.f()) {
                                eH0.m();
                            }
                            else {
                                eH0.n();
                            }
                        }
                        eH0.o();
                        return pJ0;
                    }
                    case 42: {
                        eH0.e.a = null;
                        if(eH0.g.a.length() > 0) {
                            int v25 = (int)(eH0.f & 0xFFFFFFFFL);
                            eH0.p(v25, v25);
                            return pJ0;
                        }
                        break;
                    }
                    case 43: {
                        if(!bH0.e) {
                            bH0.a(Collections.singletonList(new ga("\n", 1)));
                            return pJ0;
                        }
                        Qk qk0 = new Qk(bH0.l);
                        bH0.a.u.n(qk0);
                        return pJ0;
                    }
                    case 44: {
                        if(!bH0.e) {
                            bH0.a(Collections.singletonList(new ga("\t", 1)));
                            return pJ0;
                        }
                        ((Wy)object1).z = false;
                        return pJ0;
                    }
                    case 45: {
                        NJ nJ0 = bH0.h;
                        if(nJ0 != null) {
                            nJ0.a(ZH.a(eH0.h, eH0.g, eH0.f, 4));
                        }
                        NJ nJ1 = bH0.h;
                        if(nJ1 != null) {
                            G7 g70 = nJ1.b;
                            if(g70 != null) {
                                G7 g71 = (G7)g70.A;
                                if(g71 != null) {
                                    nJ1.b = g71;
                                    nJ1.d -= ((ZH)g70.B).a.a.length();
                                    nJ1.c = new G7(nJ1.c, 24, ((ZH)g70.B));
                                    zH0 = (ZH)g71.B;
                                }
                            }
                            if(zH0 != null) {
                                bH0.k.n(zH0);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    case 46: {
                        NJ nJ2 = bH0.h;
                        if(nJ2 != null) {
                            G7 g72 = nJ2.c;
                            if(g72 != null) {
                                nJ2.c = (G7)g72.A;
                                ZH zH1 = (ZH)g72.B;
                                nJ2.b = new G7(nJ2.b, 24, zH1);
                                nJ2.d = zH1.a.a.length() + nJ2.d;
                                zH0 = (ZH)g72.B;
                            }
                            if(zH0 != null) {
                                bH0.k.n(zH0);
                                return pJ0;
                            }
                        }
                        break;
                    }
                    default: {
                        return pJ0;
                    }
                }
                return pJ0;
            }
        }
    }
}

