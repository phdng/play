public abstract class R9 {
    public static final qF a;
    public static final qF b;

    static {
        R9.a = new qF(o1.R);  // initializer: Lvy;-><init>(LZi;)V
        R9.b = new qF(o1.S);  // initializer: Lvy;-><init>(LZi;)V
    }

    public static final long a(Q9 q90, long v) {
        if(M9.d(v, q90.a)) {
            return q90.b;
        }
        if(M9.d(v, q90.f)) {
            return q90.g;
        }
        if(M9.d(v, q90.j)) {
            return q90.k;
        }
        if(M9.d(v, q90.n)) {
            return q90.o;
        }
        if(M9.d(v, q90.w)) {
            return q90.x;
        }
        if(M9.d(v, q90.c)) {
            return q90.d;
        }
        if(M9.d(v, q90.h)) {
            return q90.i;
        }
        if(M9.d(v, q90.l)) {
            return q90.m;
        }
        if(M9.d(v, q90.y)) {
            return q90.z;
        }
        if(M9.d(v, q90.u)) {
            return q90.v;
        }
        long v1 = q90.q;
        if(M9.d(v, q90.p)) {
            return v1;
        }
        if(M9.d(v, q90.r)) {
            return q90.s;
        }
        return M9.d(v, q90.D) || M9.d(v, q90.F) || M9.d(v, q90.G) || M9.d(v, q90.H) || M9.d(v, q90.I) || M9.d(v, q90.J) ? v1 : M9.h;
    }

    public static final long b(long v, cb cb0) {
        long v1 = R9.a(((Q9)cb0.k(R9.a)), v);
        return v1 == M9.h ? ((M9)cb0.k(Gb.a)).a : v1;
    }

    public static final long c(Q9 q90, int v) {
        switch(C4.v(v)) {
            case 0: {
                return q90.n;
            }
            case 1: {
                return q90.w;
            }
            case 2: {
                return q90.y;
            }
            case 3: {
                return q90.v;
            }
            case 4: {
                return q90.e;
            }
            case 5: {
                return q90.u;
            }
            case 6: {
                return q90.o;
            }
            case 7: {
                return q90.x;
            }
            case 8: {
                return q90.z;
            }
            case 9: {
                return q90.b;
            }
            case 10: {
                return q90.d;
            }
            case 13: {
                return q90.g;
            }
            case 14: {
                return q90.i;
            }
            case 17: {
                return q90.q;
            }
            case 18: {
                return q90.s;
            }
            case 19: {
                return q90.k;
            }
            case 20: {
                return q90.m;
            }
            case 23: {
                return q90.A;
            }
            case 24: {
                return q90.B;
            }
            case 25: {
                return q90.a;
            }
            case 26: {
                return q90.c;
            }
            case 29: {
                return q90.C;
            }
            case 30: {
                return q90.f;
            }
            case 0x1F: {
                return q90.h;
            }
            case 34: {
                return q90.p;
            }
            case 35: {
                return q90.D;
            }
            case 36: {
                return q90.F;
            }
            case 37: {
                return q90.G;
            }
            case 38: {
                return q90.H;
            }
            case 39: {
                return q90.I;
            }
            case 40: {
                return q90.J;
            }
            case 41: {
                return q90.E;
            }
            case 42: {
                return q90.t;
            }
            case 43: {
                return q90.r;
            }
            case 44: {
                return q90.j;
            }
            case 45: {
                return q90.l;
            }
            default: {
                return M9.h;
            }
        }
    }

    public static final long d(int v, cb cb0) {
        return R9.c(((Q9)cb0.k(R9.a)), v);
    }

    public static Q9 e(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, int v28) {
        long v29 = (v28 & 1) == 0 ? v : O9.t;
        long v30 = (v28 & 2) == 0 ? v1 : O9.j;
        long v31 = (v28 & 4) == 0 ? v2 : O9.u;
        long v32 = (v28 & 8) == 0 ? v3 : O9.k;
        long v33 = (v28 & 16) == 0 ? v4 : O9.e;
        long v34 = (v28 & 0x20) == 0 ? v5 : O9.w;
        long v35 = (v28 & 0x40) == 0 ? v6 : O9.l;
        long v36 = (v28 & 0x80) == 0 ? v7 : O9.x;
        long v37 = (v28 & 0x100) == 0 ? v8 : O9.m;
        long v38 = (v28 & 0x200) == 0 ? v9 : O9.H;
        long v39 = (v28 & 0x400) == 0 ? v10 : O9.p;
        long v40 = (v28 & 0x800) == 0 ? v11 : O9.I;
        long v41 = (v28 & 0x1000) == 0 ? v12 : O9.q;
        long v42 = (v28 & 0x2000) == 0 ? v13 : O9.a;
        long v43 = (v28 & 0x4000) == 0 ? v14 : O9.g;
        long v44 = (0x8000 & v28) == 0 ? v15 : O9.y;
        long v45 = (0x10000 & v28) == 0 ? v16 : O9.n;
        long v46 = (0x20000 & v28) == 0 ? v17 : O9.G;
        long v47 = (0x40000 & v28) == 0 ? v18 : O9.o;
        long v48 = (0x100000 & v28) == 0 ? v19 : O9.f;
        long v49 = (0x200000 & v28) == 0 ? v20 : O9.d;
        long v50 = (0x400000 & v28) == 0 ? v21 : O9.b;
        long v51 = (0x800000 & v28) == 0 ? v22 : O9.h;
        long v52 = (0x1000000 & v28) == 0 ? v23 : O9.c;
        long v53 = (0x2000000 & v28) == 0 ? v24 : O9.i;
        long v54 = (0x4000000 & v28) == 0 ? v25 : O9.r;
        long v55 = (0x8000000 & v28) == 0 ? v26 : O9.s;
        return (v28 & 0x10000000) == 0 ? new Q9(v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v29, v48, v49, v50, v51, v52, v53, v54, v55, v27, O9.z, O9.F, O9.A, O9.B, O9.C, O9.D, O9.E) : new Q9(v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v29, v48, v49, v50, v51, v52, v53, v54, v55, O9.v, O9.z, O9.F, O9.A, O9.B, O9.C, O9.D, O9.E);
    }

    // Deobfuscation rating: LOW(20)
    public static final long f(Q9 q90, float f) {
        return ff.a(f, 0.0f) ? q90.p : Fd.l(M9.c(q90.t, (((float)Math.log(f + 1.0f)) * 4.5f + 2.0f) / 100.0f), q90.p);
    }
}

