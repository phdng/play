import java.util.Arrays;

public class jD extends w0 implements Sh, Th, kj {
    public final int D;
    public final int E;
    public final int F;
    public Object[] G;
    public long H;
    public long I;
    public int J;
    public int K;

    public jD(int v, int v1, int v2) {
        this.D = v;
        this.E = v1;
        this.F = v2;
    }

    @Override  // Th
    public final Object a(Object object0, Pb pb0) {
        hD hD0;
        Pb[] arr_pb1;
        if(this.q(object0)) {
            return PJ.a;
        }
        U7 u70 = new U7(1, Lk.E0(pb0));
        u70.r();
        Pb[] arr_pb = Fd.a;
        synchronized(this) {
            if(this.r(object0)) {
                u70.l(PJ.a);
                arr_pb1 = this.n(arr_pb);
                hD0 = null;
            }
            else {
                hD hD1 = new hD(this, ((long)(this.J + this.K)) + this.o(), object0, u70);
                this.m(hD1);
                ++this.K;
                if(this.E == 0) {
                    arr_pb = this.n(arr_pb);
                }
                arr_pb1 = arr_pb;
                hD0 = hD1;
            }
        }
        if(hD0 != null) {
            u70.x(new Ue(0, hD0));
        }
        for(int v1 = 0; v1 < arr_pb1.length; ++v1) {
            Pb pb1 = arr_pb1[v1];
            if(pb1 != null) {
                pb1.l(PJ.a);
            }
        }
        PJ pJ0 = u70.q();
        Fc fc0 = Fc.z;
        if(pJ0 != fc0) {
            pJ0 = PJ.a;
        }
        return pJ0 == fc0 ? pJ0 : PJ.a;
    }

    @Override  // Sh
    public final Object b(Th th0, Pb pb0) {
        jD.k(this, th0, pb0);
        return Fc.z;
    }

    @Override  // kj
    public final Sh d(xc xc0, int v, int v1) {
        return (v == -3 || v == 0) && v1 == 1 ? this : new D8(this, xc0, v, v1);  // initializer: LC8;-><init>(LSh;Lxc;II)V
    }

    @Override  // w0
    public final x0 e() {
        x0 x00 = new kD();  // initializer: Ljava/lang/Object;-><init>()V
        x00.a = -1L;
        return x00;
    }

    @Override  // w0
    public final x0[] f() {
        return new kD[2];
    }

    public final Object i(kD kD0, iD iD0) {
        U7 u70 = new U7(1, Lk.E0(iD0));
        u70.r();
        synchronized(this) {
            if(this.s(kD0) < 0L) {
                kD0.b = u70;
            }
            else {
                u70.l(PJ.a);
            }
        }
        Object object0 = u70.q();
        return object0 == Fc.z ? object0 : PJ.a;
    }

    public final void j() {
        if(this.E == 0 && this.K <= 1) {
            return;
        }
        Object[] arr_object = this.G;
        while(this.K > 0 && Lm.n(arr_object, this.o() + ((long)(this.J + this.K)) - 1L) == Lm.n) {
            --this.K;
            Lm.p(arr_object, this.o() + ((long)(this.J + this.K)), null);
        }
    }

    public static void k(jD jD0, Th th0, Pb pb0) {
        Th th3;
        om om0;
        jD jD2;
        Th th2;
        jD jD1;
        kD kD0;
        om om1;
        iD iD0;
        if(pb0 instanceof iD) {
            iD0 = (iD)pb0;
            int v = iD0.I;
            if((v & 0x80000000) == 0) {
                iD0 = new iD(jD0, pb0);
            }
            else {
                iD0.I = v ^ 0x80000000;
            }
        }
        else {
            iD0 = new iD(jD0, pb0);
        }
        Object object0 = iD0.G;
        Fc fc0 = Fc.z;
        int v1 = iD0.I;
        if(v1 == 0) {
            Lk.M0(object0);
            th2 = th0;
            kD0 = (kD)jD0.c();
            try {
                om1 = (om)iD0.A.c(B1.T);
                goto label_47;
            }
            catch(Throwable throwable1) {
                jD2 = jD0;
                throwable0 = throwable1;
            }
            jD2.g(kD0);
            throw throwable0;
        }
        else {
            switch(v1) {
                case 1: {
                    try {
                        kD0 = iD0.E;
                        Th th1 = iD0.D;
                        jD1 = iD0.C;
                        Lk.M0(object0);
                        th2 = th1;
                        jD0 = jD1;
                        om1 = (om)iD0.A.c(B1.T);
                        break;
                    }
                    catch(Throwable throwable0) {
                        jD2 = jD1;
                        jD2.g(kD0);
                        throw throwable0;
                    }
                }
                case 2: {
                    try {
                        om0 = iD0.F;
                        kD0 = iD0.E;
                        th3 = iD0.D;
                        jD2 = iD0.C;
                        Lk.M0(object0);
                        goto label_50;
                    label_31:
                        om0 = iD0.F;
                        kD0 = iD0.E;
                        th3 = iD0.D;
                        jD2 = iD0.C;
                        Lk.M0(object0);
                        goto label_73;
                    }
                    catch(Throwable throwable0) {
                        jD2.g(kD0);
                        throw throwable0;
                    }
                }
                case 3: {
                    goto label_31;
                }
                default: {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
            }
        }
        while(true) {
        label_47:
            jD2 = jD0;
            om0 = om1;
            th3 = th2;
            try {
                while(true) {
                label_50:
                    Object object1 = jD2.t(kD0);
                    if(object1 != Lm.n) {
                        break;
                    }
                    iD0.C = jD2;
                    iD0.D = th3;
                    iD0.E = kD0;
                    iD0.F = om0;
                    iD0.I = 2;
                    if(jD2.i(kD0, iD0) == fc0) {
                        return;
                    }
                }
                if(om0 != null && !om0.b()) {
                    throw ((xm)om0).G();
                }
                iD0.C = jD2;
                iD0.D = th3;
                iD0.E = kD0;
                iD0.F = om0;
                iD0.I = 3;
                if(th3.a(object1, iD0) == fc0) {
                    return;
                }
            }
            catch(Throwable throwable0) {
                jD2.g(kD0);
                throw throwable0;
            }
        label_73:
            th2 = th3;
            om1 = om0;
            jD0 = jD2;
        }
    }

    public final void l() {
        Lm.p(this.G, this.o(), null);
        --this.J;
        long v = this.o();
        if(this.H < v + 1L) {
            this.H = v + 1L;
        }
        if(this.I < v + 1L) {
            if(this.A != 0) {
                x0[] arr_x0 = this.z;
                if(arr_x0 != null) {
                    for(int v1 = 0; v1 < arr_x0.length; ++v1) {
                        x0 x00 = arr_x0[v1];
                        if(x00 != null) {
                            long v2 = ((kD)x00).a;
                            if(v2 >= 0L && v2 < v + 1L) {
                                ((kD)x00).a = v + 1L;
                            }
                        }
                    }
                }
            }
            this.I = v + 1L;
        }
    }

    public final void m(Object object0) {
        int v = this.J + this.K;
        Object[] arr_object = this.G;
        if(arr_object == null) {
            arr_object = this.p(null, 0, 2);
        }
        else if(v >= arr_object.length) {
            arr_object = this.p(arr_object, v, arr_object.length * 2);
        }
        Lm.p(arr_object, this.o() + ((long)v), object0);
    }

    public final Pb[] n(Pb[] arr_pb) {
        int v = arr_pb.length;
        if(this.A != 0) {
            x0[] arr_x0 = this.z;
            if(arr_x0 != null) {
                for(int v1 = 0; v1 < arr_x0.length; ++v1) {
                    x0 x00 = arr_x0[v1];
                    if(x00 != null) {
                        U7 u70 = ((kD)x00).b;
                        if(u70 != null && this.s(((kD)x00)) >= 0L) {
                            if(v >= arr_pb.length) {
                                arr_pb = Arrays.copyOf(arr_pb, Math.max(2, arr_pb.length * 2));
                            }
                            arr_pb[v] = u70;
                            ((kD)x00).b = null;
                            ++v;
                        }
                    }
                }
            }
        }
        return arr_pb;
    }

    public final long o() {
        return Math.min(this.I, this.H);
    }

    public final Object[] p(Object[] arr_object, int v, int v1) {
        if(v1 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] arr_object1 = new Object[v1];
        this.G = arr_object1;
        if(arr_object == null) {
            return arr_object1;
        }
        long v2 = this.o();
        for(int v3 = 0; v3 < v; ++v3) {
            long v4 = ((long)v3) + v2;
            Lm.p(arr_object1, v4, arr_object[((int)v4) & arr_object.length - 1]);
        }
        return arr_object1;
    }

    public final boolean q(Object object0) {
        boolean z;
        Pb[] arr_pb = Fd.a;
        synchronized(this) {
            if(this.r(object0)) {
                arr_pb = this.n(arr_pb);
                z = true;
            }
            else {
                z = false;
            }
        }
        for(int v = 0; v < arr_pb.length; ++v) {
            Pb pb0 = arr_pb[v];
            if(pb0 != null) {
                pb0.l(PJ.a);
            }
        }
        return z;
    }

    public final boolean r(Object object0) {
        int v = this.D;
        if(this.A == 0) {
            if(v != 0) {
                this.m(object0);
                int v1 = this.J + 1;
                this.J = v1;
                if(v1 > v) {
                    this.l();
                }
                this.I = this.o() + ((long)this.J);
            }
            return true;
        }
        int v2 = this.E;
        if(this.J >= v2 && this.I <= this.H) {
            switch(C4.v(this.F)) {
                case 0: {
                    return false;
                }
                case 2: {
                    return true;
                }
            }
        }
        this.m(object0);
        int v3 = this.J + 1;
        this.J = v3;
        if(v3 > v2) {
            this.l();
        }
        long v4 = this.H;
        if(((int)(this.o() + ((long)this.J) - v4)) > v) {
            this.u(v4 + 1L, this.I, this.o() + ((long)this.J), this.o() + ((long)this.J) + ((long)this.K));
        }
        return true;
    }

    public final long s(kD kD0) {
        long v = kD0.a;
        if(v < this.o() + ((long)this.J)) {
            return v;
        }
        if(this.E > 0) {
            return -1L;
        }
        if(v > this.o()) {
            return -1L;
        }
        return this.K == 0 ? -1L : v;
    }

    public final Object t(kD kD0) {
        yg yg0;
        Pb[] arr_pb = Fd.a;
        synchronized(this) {
            long v1 = this.s(kD0);
            if(v1 < 0L) {
                yg0 = Lm.n;
            }
            else {
                long v2 = kD0.a;
                Object object0 = Lm.n(this.G, v1);
                if(object0 instanceof hD) {
                    object0 = ((hD)object0).B;
                }
                kD0.a = v1 + 1L;
                arr_pb = this.v(v2);
                yg0 = object0;
            }
        }
        for(int v3 = 0; v3 < arr_pb.length; ++v3) {
            Pb pb0 = arr_pb[v3];
            if(pb0 != null) {
                pb0.l(PJ.a);
            }
        }
        return yg0;
    }

    public final void u(long v, long v1, long v2, long v3) {
        long v4 = Math.min(v1, v);
        for(long v5 = this.o(); v5 < v4; ++v5) {
            Lm.p(this.G, v5, null);
        }
        this.H = v;
        this.I = v1;
        this.J = (int)(v2 - v4);
        this.K = (int)(v3 - v2);
    }

    public final Pb[] v(long v) {
        Pb[] arr_pb1;
        long v13;
        long v9;
        Pb[] arr_pb = Fd.a;
        if(Long.compare(v, this.I) > 0) {
            return arr_pb;
        }
        long v1 = this.o();
        long v2 = ((long)this.J) + v1;
        int v3 = this.E;
        if(v3 == 0 && this.K > 0) {
            ++v2;
        }
        if(this.A != 0) {
            x0[] arr_x0 = this.z;
            if(arr_x0 != null) {
                for(int v4 = 0; v4 < arr_x0.length; ++v4) {
                    x0 x00 = arr_x0[v4];
                    if(x00 != null) {
                        long v5 = ((kD)x00).a;
                        if(v5 >= 0L && v5 < v2) {
                            v2 = v5;
                        }
                    }
                }
            }
        }
        if(v2 <= this.I) {
            return arr_pb;
        }
        long v6 = this.o() + ((long)this.J);
        int v7 = this.A <= 0 ? this.K : Math.min(this.K, v3 - ((int)(v6 - v2)));
        long v8 = ((long)this.K) + v6;
        yg yg0 = Lm.n;
        if(v7 > 0) {
            arr_pb = new Pb[v7];
            Object[] arr_object = this.G;
            v9 = v2;
            long v10 = v6;
            long v11 = v10;
            int v12 = 0;
            while(v11 < v8) {
                Object object0 = Lm.n(arr_object, v11);
                if(object0 == yg0) {
                    v13 = v8;
                }
                else {
                    v13 = v8;
                    arr_pb[v12] = ((hD)object0).C;
                    Lm.p(arr_object, v11, yg0);
                    Lm.p(arr_object, v10, ((hD)object0).B);
                    v6 = v10 + 1L;
                    if(v12 + 1 >= v7) {
                        goto label_55;
                    }
                    v10 = v6;
                    ++v12;
                }
                ++v11;
                v8 = v13;
            }
            v13 = v8;
            arr_pb1 = arr_pb;
            v6 = v10;
            goto label_56;
        }
        else {
            v9 = v2;
            v13 = v8;
        }
    label_55:
        arr_pb1 = arr_pb;
    label_56:
        long v14 = this.A == 0 ? v6 : v9;
        long v15 = Math.max(this.H, v6 - ((long)Math.min(this.D, ((int)(v6 - v1)))));
        if(v3 == 0 && v15 < v13 && Jk.j(Lm.n(this.G, v15), yg0)) {
            ++v6;
            ++v15;
        }
        this.u(v15, v14, v6, v13);
        this.j();
        return arr_pb1.length == 0 ? arr_pb1 : this.n(arr_pb1);
    }
}

