import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

public final class Bo extends bn implements dj {
    public final Ko A;
    public final Bv B;
    public final boolean C;
    public final yo D;
    public final d5 E;
    public final int F;
    public final m6 G;
    public final n6 H;

    public Bo(Ko ko0, Bv bv0, boolean z, yo yo0, d5 d50, b5 b50, int v, m6 m60, n6 n60) {
        this.A = ko0;
        this.B = bv0;
        this.C = z;
        this.D = yo0;
        this.E = d50;
        this.F = v;
        this.G = m60;
        this.H = n60;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        int v19;
        int v17;
        ArrayList arrayList6;
        int[] arr_v2;
        boolean z8;
        int v110;
        int v109;
        Jl jl0;
        Do do9;
        boolean z6;
        long v99;
        int v92;
        Object object7;
        Do do8;
        float f8;
        Object object6;
        Do do7;
        Object object4;
        int v84;
        boolean z5;
        ArrayList arrayList4;
        Do do5;
        int v78;
        ArrayList arrayList3;
        int v77;
        vo vo1;
        ArrayList arrayList1;
        int v61;
        Do do4;
        int v59;
        int v58;
        int v57;
        int v56;
        int v55;
        int v53;
        Co co2;
        ArrayList arrayList0;
        Ll ll1;
        long v = ((xb)object1).a;
        Ko ko0 = this.A;
        Eo eo0 = ko0.c;
        boolean z = ko0.a || ((bo)object0).A.B();
        qJ.u(v, Xu.z);
        jn jn0 = ((bo)object0).A.getLayoutDirection();
        float f = this.B.a(jn0);
        int v1 = ((bo)object0).A.g(f);
        jn jn1 = ((bo)object0).A.getLayoutDirection();
        float f1 = this.B.b(jn1);
        int v2 = ((bo)object0).A.g(f1);
        float f2 = this.B.d();
        int v3 = ((bo)object0).A.g(f2);
        float f3 = this.B.c();
        JF jF0 = ((bo)object0).A;
        int v4 = jF0.g(f3);
        int v5 = v3 + v4;
        int v6 = v1 + v2;
        boolean z1 = this.C;
        if(!z1) {
            v4 = v3;
        }
        int v7 = v5 - v4;
        long v8 = Fd.G(v, -v6, -v5);
        ko0.g = (bo)object0;
        Object object2 = this.D.f();
        int v9 = xb.h(v8);
        int v10 = xb.g(v8);
        ((xo)object2).c.a.h(v9);
        ((xo)object2).c.b.h(v10);
        d5 d50 = this.E;
        if(d50 == null) {
            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
        }
        int v11 = jF0.g(d50.a());
        int v12 = ((xo)object2).c();
        int v13 = xb.g(v) - v5;
        Ao ao0 = new Ao(v8, ((xo)object2), ((bo)object0), v12, v11, this.G, this.H, this.C, v4, v7, (!z1 || v13 > 0 ? ((long)v3) & 0xFFFFFFFFL | ((long)v1) << 0x20 : ((long)(v3 + v13)) & 0xFFFFFFFFL | ((long)v1) << 0x20), this.A);
        ko0.r = ao0.c;
        ZD zD0 = gE.h(((ZD)gE.a.g()), null, false);
        try {
            ZD zD1 = zD0.j();
            try {
                int v16 = ((Uv)eo0.b).g();
                v17 = Lk.y0(v16, ((xo)object2), eo0.d);
                if(v16 != v17) {
                    ((Uv)eo0.b).h(v17);
                    co co0 = (co)eo0.e;
                    if(v16 != co0.A) {
                        co0.A = v16;
                        int v18 = v16 / 30 * 30;
                        Ll ll0 = Lk.O0(Math.max(v18 - 100, 0), v18 + 130);
                        co0.z.setValue(ll0);
                    }
                }
                v19 = ((Uv)eo0.c).g();
            }
            finally {
                ZD.p(zD1);
            }
        }
        finally {
            zD0.c();
        }
        U6 u60 = ko0.q;
        Jg jg0 = Jg.z;
        fo fo0 = ko0.s;
        if(u60.a.k() || !fo0.z.isEmpty()) {
            arrayList0 = new ArrayList();
            bt bt0 = u60.a;
            if(bt0.k()) {
                if(bt0.j()) {
                    throw new NoSuchElementException("MutableVector is empty.");
                }
                Object[] arr_object = bt0.z;
                int v20 = ((Sn)arr_object[0]).a;
                int v21 = bt0.B;
                if(v21 > 0) {
                    int v22 = v20;
                    int v23 = 0;
                    do {
                        int v24 = ((Sn)arr_object[v23]).a;
                        if(v24 < v22) {
                            v22 = v24;
                        }
                        ++v23;
                    }
                    while(v23 < v21);
                    v20 = v22;
                }
                if(v20 < 0) {
                    throw new IllegalArgumentException("negative minIndex");
                }
                if(bt0.j()) {
                    throw new NoSuchElementException("MutableVector is empty.");
                }
                Object[] arr_object1 = bt0.z;
                int v25 = ((Sn)arr_object1[0]).b;
                int v26 = bt0.B;
                if(v26 > 0) {
                    int v27 = 0;
                    while(true) {
                        int v28 = ((Sn)arr_object1[v27]).b;
                        if(v28 > v25) {
                            v25 = v28;
                        }
                        ++v27;
                        if(v27 >= v26) {
                            break;
                        }
                    }
                }
                ll1 = new Ll(v20, Math.min(v25, ((xo)object2).c() - 1), 1);  // initializer: LJl;-><init>(III)V
            }
            else {
                ll1 = Ll.C;
            }
            int v29 = fo0.z.size();
            for(int v30 = 0; v30 < v29; ++v30) {
                eo eo1 = (eo)fo0.get(v30);
                int v31 = Lk.y0(eo1.c.g(), ((xo)object2), eo1.a);
                if((v31 > ll1.A || ll1.z > v31) && v31 >= 0 && v31 < ((xo)object2).c()) {
                    arrayList0.add(v31);
                }
            }
            int v32 = ll1.z;
            int v33 = ll1.A;
            if(v32 <= v33) {
                while(true) {
                    arrayList0.add(v32);
                    if(v32 == v33) {
                        break;
                    }
                    ++v32;
                }
            }
        }
        else {
            arrayList0 = jg0;
        }
        float f4 = jF0.B() || !z ? ko0.f : ((Number)ko0.y.A.getValue()).floatValue();
        ((xo)object2).b.getClass();
        boolean z2 = jF0.B();
        Co co1 = ko0.b;
        if(ko0.x == null) {
            throw new IllegalArgumentException("coroutineScope should be not null");
        }
        if(v4 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if(v7 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        Kg kg0 = Kg.z;
        vo vo0 = ko0.p;
        if(v12 <= 0) {
            int v34 = xb.j(v8);
            int v35 = xb.i(v8);
            vo0.a(0, v34, v35, new ArrayList(), ao0, z2, z);
            co2 = new Co(null, 0, false, 0.0f, jF0.T(Fd.o(v, v34 + v6), Fd.n(v, v35 + v5), kg0, ni.H), 0.0f, false, jg0, -v4, v13 + v7, 0);
        }
        else {
            if(v17 >= v12) {
                v17 = v12 - 1;
                v19 = 0;
            }
            int v36 = Pr.z(f4);
            int v37 = v19 - v36;
            if(v17 == 0 && v37 < 0) {
                v36 += v37;
                v37 = 0;
            }
            g5 g50 = new g5();
            int v38 = v17;
            int v39 = (v11 >= 0 ? 0 : v11) - v4;
            int v40 = v37 + v39;
            int v41 = 0;
            while(v40 < 0 && v38 > 0) {
                Do do0 = ao0.a(v38 - 1);
                g50.add(0, do0);
                v41 = Math.max(v41, do0.n);
                v40 += do0.m;
                --v38;
            }
            if(v40 < v39) {
                v36 += v40;
                v40 = v39;
            }
            int v42 = v40 - v39;
            int v43 = v13 + v7;
            int v44 = v43 >= 0 ? v43 : 0;
            int v45 = -v42;
            int v46 = v42;
            int v47 = v38;
            int v48 = 0;
            boolean z3 = false;
            while(v48 < g50.B) {
                if(v45 >= v44) {
                    g50.c(v48);
                    z3 = true;
                }
                else {
                    ++v47;
                    v45 += ((Do)g50.get(v48)).m;
                    ++v48;
                }
            }
            int v49 = v41;
            int v50 = v47;
            boolean z4 = z3;
            while(v50 < v12 && (v45 < v44 || v45 <= 0 || g50.isEmpty())) {
                Do do1 = ao0.a(v50);
                int v51 = do1.m;
                int v52 = v45 + v51;
                if(v52 <= v39) {
                    v53 = v52;
                    if(v50 != v12 - 1) {
                        v46 -= v51;
                        v38 = v50 + 1;
                        z4 = true;
                        goto label_185;
                    }
                }
                else {
                    v53 = v52;
                }
                g50.e(do1);
                v49 = Math.max(v49, do1.n);
            label_185:
                ++v50;
                v45 = v53;
            }
            if(v45 < v13) {
                int v54 = v13 - v45;
                v45 += v54;
                v55 = v49;
                v56 = v46 - v54;
                while(v56 < v4 && v38 > 0) {
                    Do do2 = ao0.a(v38 - 1);
                    g50.add(0, do2);
                    v55 = Math.max(v55, do2.n);
                    v56 += do2.m;
                    --v38;
                }
                v57 = v13;
                v58 = v50;
                v59 = v54 + v36;
                if(v56 < 0) {
                    v59 += v56;
                    v45 += v56;
                    v56 = 0;
                }
            }
            else {
                v57 = v13;
                v58 = v50;
                v59 = v36;
                v55 = v49;
                v56 = v46;
            }
            float f5 = Integer.signum(Pr.z(f4)) != Integer.signum(v59) || Math.abs(Pr.z(f4)) < Math.abs(v59) ? f4 : ((float)v59);
            float f6 = f4 - f5;
            if(v56 < 0) {
                throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
            }
            int v60 = -v56;
            Do do3 = (Do)g50.first();
            if(v4 > 0 || v11 < 0) {
                int v62 = g50.B;
                int v63 = v56;
                int v64 = 0;
                while(true) {
                    if(v64 < v62) {
                        int v65 = ((Do)g50.get(v64)).m;
                        if(v63 != 0 && v65 <= v63) {
                            if(v64 == G9.F(g50)) {
                                do4 = do3;
                                break;
                            }
                            v63 -= v65;
                            ++v64;
                            do3 = (Do)g50.get(v64);
                            continue;
                        }
                    }
                    do4 = do3;
                    break;
                }
                v61 = v63;
                do3 = do4;
            }
            else {
                v61 = v56;
            }
            int v66 = v57;
            int v67 = this.F;
            int v68 = Math.max(0, v38 - v67);
            int v69 = v38 - 1;
            if(v68 <= v69) {
                arrayList1 = null;
                while(true) {
                    if(arrayList1 == null) {
                        arrayList1 = new ArrayList();
                    }
                    vo1 = vo0;
                    arrayList1.add(ao0.a(v69));
                    if(v69 == v68) {
                        break;
                    }
                    --v69;
                    vo0 = vo1;
                }
            }
            else {
                vo1 = vo0;
                arrayList1 = null;
            }
            int v70 = arrayList0.size() - 1;
            if(v70 >= 0) {
                while(true) {
                    int v71 = ((Number)arrayList0.get(v70)).intValue();
                    if(v71 < v68) {
                        if(arrayList1 == null) {
                            arrayList1 = new ArrayList();
                        }
                        arrayList1.add(ao0.a(v71));
                    }
                    if(v70 - 1 < 0) {
                        break;
                    }
                    --v70;
                }
            }
            if(arrayList1 == null) {
                arrayList1 = jg0;
            }
            int v72 = arrayList1.size();
            int v73 = v55;
            for(int v74 = 0; v74 < v72; ++v74) {
                v73 = Math.max(v73, ((Do)arrayList1.get(v74)).n);
            }
            int v75 = Math.min(((Do)F9.U(g50)).a + v67, v12 - 1);
            int v76 = ((Do)F9.U(g50)).a + 1;
            if(v76 <= v75) {
                ArrayList arrayList2 = null;
                while(true) {
                    if(arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    v77 = v73;
                    arrayList3 = arrayList2;
                    v78 = v60;
                    arrayList3.add(ao0.a(v76));
                    if(v76 == v75) {
                        break;
                    }
                    ++v76;
                    v60 = v78;
                    arrayList2 = arrayList3;
                    v73 = v77;
                }
            }
            else {
                v78 = v60;
                v77 = v73;
                arrayList3 = null;
            }
            if(!z2 || co1 == null) {
                z5 = z2;
                v84 = v66;
                arrayList4 = arrayList3;
            }
            else {
                Object object3 = co1.g;
                if(((Collection)object3).isEmpty()) {
                    z5 = z2;
                    v84 = v66;
                    arrayList4 = arrayList3;
                }
                else {
                    for(int v79 = ((List)object3).size() - 1; true; --v79) {
                        do5 = null;
                        if(-1 >= v79) {
                            break;
                        }
                        if(((Do)((List)object3).get(v79)).a > v75 && (v79 == 0 || ((Do)((List)object3).get(v79 - 1)).a <= v75)) {
                            do5 = (Do)((List)object3).get(v79);
                            break;
                        }
                    }
                    Do do6 = (Do)F9.U(((List)object3));
                    if(do5 == null) {
                        z5 = true;
                        v84 = v66;
                        arrayList4 = arrayList3;
                    }
                    else {
                        int v80 = Math.min(do6.a, v12 - 1);
                        int v81 = do5.a;
                        if(v81 <= v80) {
                            int v82 = v81;
                            arrayList4 = arrayList3;
                            while(true) {
                                z5 = true;
                                if(arrayList4 == null) {
                                    v84 = v66;
                                    do7 = null;
                                }
                                else {
                                    int v83 = arrayList4.size();
                                    v84 = v66;
                                    int v85 = 0;
                                    while(true) {
                                        object4 = null;
                                        if(v85 < v83) {
                                            Object object5 = arrayList4.get(v85);
                                            if(((Do)object5).a == v82) {
                                                object4 = object5;
                                            }
                                            else {
                                                ++v85;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    do7 = (Do)object4;
                                }
                                if(do7 == null) {
                                    if(arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(ao0.a(v82));
                                }
                                if(v82 == v80) {
                                    break;
                                }
                                ++v82;
                                v66 = v84;
                            }
                        }
                        else {
                            z5 = true;
                            v84 = v66;
                            arrayList4 = arrayList3;
                        }
                    }
                    float f7 = ((float)(co1.i - do6.k - do6.l)) - f5;
                    if(f7 > 0.0f) {
                        int v86 = do6.a + 1;
                        int v87 = 0;
                        while(v86 < v12 && ((float)v87) < f7) {
                            if(v86 <= v75) {
                                int v88 = g50.a();
                                int v89 = 0;
                                while(true) {
                                    if(v89 < v88) {
                                        object6 = g50.get(v89);
                                        f8 = f7;
                                        if(((Do)object6).a == v86) {
                                            break;
                                        }
                                        else {
                                            ++v89;
                                            f7 = f8;
                                            continue;
                                        }
                                    }
                                    f8 = f7;
                                    object6 = null;
                                    break;
                                }
                                do8 = (Do)object6;
                            }
                            else {
                                f8 = f7;
                                if(arrayList4 == null) {
                                    do8 = null;
                                }
                                else {
                                    int v90 = arrayList4.size();
                                    int v91 = 0;
                                    while(true) {
                                        object7 = null;
                                        if(v91 < v90) {
                                            Object object8 = arrayList4.get(v91);
                                            if(((Do)object8).a == v86) {
                                                object7 = object8;
                                            }
                                            else {
                                                ++v91;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    do8 = (Do)object7;
                                }
                            }
                            if(do8 == null) {
                                if(arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(ao0.a(v86));
                                ++v86;
                                v92 = ((Do)F9.U(arrayList4)).m;
                            }
                            else {
                                ++v86;
                                v92 = do8.m;
                            }
                            v87 += v92;
                            f7 = f8;
                        }
                    }
                }
            }
            if(arrayList4 != null && ((Do)F9.U(arrayList4)).a > v75) {
                v75 = ((Do)F9.U(arrayList4)).a;
            }
            int v93 = arrayList0.size();
            for(int v94 = 0; v94 < v93; ++v94) {
                int v95 = ((Number)arrayList0.get(v94)).intValue();
                if(v95 > v75) {
                    if(arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(ao0.a(v95));
                }
            }
            if(arrayList4 == null) {
                arrayList4 = jg0;
            }
            int v96 = arrayList4.size();
            int v97 = v77;
            for(int v98 = 0; v98 < v96; ++v98) {
                v97 = Math.max(v97, ((Do)arrayList4.get(v98)).n);
            }
            if(!Jk.j(do3, g50.first()) || !arrayList1.isEmpty() || !arrayList4.isEmpty()) {
                v99 = v8;
                z6 = false;
            }
            else {
                v99 = v8;
                z6 = true;
            }
            int v100 = Fd.o(v99, v97);
            int v101 = Fd.n(v99, v45);
            boolean z7 = v45 < Math.min(v101, v84);
            if(z7 && v78 != 0) {
                throw new IllegalStateException("non-zero itemsScrollOffset");
            }
            ArrayList arrayList5 = new ArrayList(arrayList4.size() + (arrayList1.size() + g50.a()));
            if(z7) {
                if(!arrayList1.isEmpty() || !arrayList4.isEmpty()) {
                    throw new IllegalArgumentException("no extra items");
                }
                int v102 = g50.a();
                int[] arr_v = new int[v102];
                for(int v103 = 0; v103 < v102; ++v103) {
                    arr_v[v103] = ((Do)g50.get((z1 ? v102 - v103 - 1 : v103))).l;
                }
                int[] arr_v1 = new int[v102];
                for(int v104 = 0; v104 < v102; ++v104) {
                    arr_v1[v104] = 0;
                }
                d50.c(((bo)object0), v101, arr_v, arr_v1);
                if(z1) {
                    do9 = do3;
                    Ll ll2 = new Ll(0, v102 - 1, 1);  // initializer: LJl;-><init>(III)V
                    jl0 = new Jl(ll2.A, 0, -ll2.B);
                }
                else {
                    do9 = do3;
                    jl0 = new Ll(0, v102 - 1, 1);  // initializer: LJl;-><init>(III)V
                }
                int v105 = jl0.z;
                int v106 = jl0.A;
                int v107 = jl0.B;
                if((v107 <= 0 || v105 > v106) && (v107 >= 0 || v106 > v105)) {
                    z8 = true;
                }
                else {
                    while(true) {
                        int v108 = arr_v1[v105];
                        if(z1) {
                            v109 = v102;
                            v110 = v102 - v105 - 1;
                        }
                        else {
                            v109 = v102;
                            v110 = v105;
                            z8 = true;
                        }
                        Do do10 = (Do)g50.get(v110);
                        if(z1) {
                            arr_v2 = arr_v1;
                            v108 = v101 - v108 - do10.l;
                        }
                        else {
                            arr_v2 = arr_v1;
                        }
                        do10.c(v108, v100, v101);
                        arrayList5.add(do10);
                        if(v105 == v106) {
                            break;
                        }
                        v105 += v107;
                        v102 = v109;
                        arr_v1 = arr_v2;
                    }
                }
            }
            else {
                do9 = do3;
                z8 = true;
                int v111 = arrayList1.size();
                int v112 = v78;
                for(int v113 = 0; v113 < v111; ++v113) {
                    Do do11 = (Do)arrayList1.get(v113);
                    v112 -= do11.m;
                    do11.c(v112, v100, v101);
                    arrayList5.add(do11);
                }
                int v114 = g50.a();
                int v115 = v78;
                for(int v116 = 0; v116 < v114; ++v116) {
                    Do do12 = (Do)g50.get(v116);
                    do12.c(v115, v100, v101);
                    arrayList5.add(do12);
                    v115 += do12.m;
                }
                int v117 = arrayList4.size();
                for(int v118 = 0; v118 < v117; ++v118) {
                    Do do13 = (Do)arrayList4.get(v118);
                    do13.c(v115, v100, v101);
                    arrayList5.add(do13);
                    v115 += do13.m;
                }
            }
            vo1.a(((int)f5), v100, v101, arrayList5, ao0, z5, z);
            if(v58 >= v12 && v45 <= v84) {
                z8 = false;
            }
            d4 d40 = new d4(arrayList5, null, z5, ko0.v);
            Vr vr0 = jF0.T(Fd.o(v, v100 + v6), Fd.n(v, v101 + v5), kg0, d40);
            if(z6) {
                arrayList6 = arrayList5;
            }
            else {
                ArrayList arrayList7 = new ArrayList(arrayList5.size());
                int v119 = arrayList5.size();
                for(int v120 = 0; v120 < v119; ++v120) {
                    Object object9 = arrayList5.get(v120);
                    Do do14 = (Do)object9;
                    int v121 = ((Do)g50.first()).a;
                    if(do14.a >= v121) {
                        if(g50.isEmpty()) {
                            throw new NoSuchElementException("ArrayDeque is empty.");
                        }
                        Object[] arr_object2 = g50.A;
                        int v122 = g50.k(G9.F(g50) + g50.z);
                        if(do14.a <= ((Do)arr_object2[v122]).a) {
                            arrayList7.add(object9);
                        }
                    }
                }
                arrayList6 = arrayList7;
            }
            co2 = new Co(do9, v61, z8, f5, vr0, (!z2 || v59 <= v36 || f6 > 0.0f ? 0.0f : ((float)(v59 - v36)) + f6), z4, arrayList6, -v4, v43, v12);
        }
        ko0.f(co2, jF0.B(), false);
        return co2;
    }
}

