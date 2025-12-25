import androidx.compose.ui.node.a;
import java.util.Arrays;

public final class Tr {
    public final a a;
    public final G7 b;
    public boolean c;
    public final G7 d;
    public final bt e;
    public final bt f;
    public xb g;

    public Tr(a a0) {
        this.a = a0;
        this.b = new G7(5);
        this.d = new G7(18);
        this.e = new bt(new a[16]);
        this.f = new bt(new Sr[16]);
    }

    public final void a() {
        bt bt0 = this.e;
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                Ft ft0 = ((a)arr_object[v1]).V;
                is is0 = ((vl)ft0.c).f0;
                is is1 = ((vl)ft0.c).J0(true);
                while(is1 != null && (is1.C & 0x80) != 0) {
                    if((is1.B & 0x80) != 0) {
                        is is2 = is1;
                        bt bt1 = null;
                        while(is2 != null) {
                            if(is2 instanceof gn) {
                                ((gn)is2).u(((vl)ft0.c));
                            }
                            else if((is2.B & 0x80) != 0 && is2 instanceof ke) {
                                is is3 = ((ke)is2).N;
                                int v2 = 0;
                                while(is3 != null) {
                                    if((is3.B & 0x80) != 0) {
                                        ++v2;
                                        if(v2 == 1) {
                                            is2 = is3;
                                        }
                                        else {
                                            if(bt1 == null) {
                                                bt1 = new bt(new is[16]);
                                            }
                                            if(is2 != null) {
                                                bt1.b(is2);
                                                is2 = null;
                                            }
                                            bt1.b(is3);
                                        }
                                    }
                                    is3 = is3.E;
                                }
                                if(v2 != 1) {
                                    goto label_34;
                                }
                                continue;
                            }
                        label_34:
                            is2 = Lm.o(bt1);
                        }
                    }
                    if(is1 == is0) {
                        break;
                    }
                    is1 = is1.E;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        bt0.f();
    }

    public final void b(boolean z) {
        G7 g70 = this.d;
        if(z) {
            bt bt0 = (bt)g70.A;
            bt0.f();
            bt0.b(this.a);
            this.a.d0 = true;
        }
        bt bt1 = (bt)g70.A;
        Arrays.sort(bt1.z, 0, bt1.B, v2.f);
        int v1 = bt1.B;
        a[] arr_a = (a[])g70.B;
        if(arr_a == null || arr_a.length < v1) {
            arr_a = new a[Math.max(16, v1)];
        }
        g70.B = null;
        for(int v = 0; v < v1; ++v) {
            arr_a[v] = bt1.z[v];
        }
        bt1.f();
        for(int v2 = v1 - 1; -1 < v2; --v2) {
            a a0 = arr_a[v2];
            if(a0.d0) {
                G7.n(a0);
            }
        }
        g70.B = arr_a;
    }

    public final boolean c(a a0, xb xb0) {
        boolean z;
        a a1 = a0.B;
        if(a1 == null) {
            return false;
        }
        Bn bn0 = a0.W;
        if(xb0 == null) {
            xb xb1 = bn0.p == null ? null : bn0.p.L;
            z = xb1 == null || a1 == null ? false : bn0.p.t0(xb1.a);
        }
        else if(a1 != null) {
            z = bn0.p.t0(xb0.a);
        }
        else {
            z = false;
        }
        a a2 = a0.q();
        if(z && a2 != null) {
            if(a2.B == null) {
                this.r(a2, false);
                return z;
            }
            switch(a0.p()) {
                case 1: {
                    this.p(a2, false);
                    return z;
                }
                case 2: {
                    this.o(a2, false);
                    break;
                }
                default: {
                    return z;
                }
            }
        }
        return z;
    }

    public final boolean d(a a0, xb xb0) {
        boolean z;
        if(xb0 == null) {
            An an0 = a0.W.o;
            xb xb1 = an0.H ? new xb(an0.C) : null;
            if(xb1 == null) {
                a0.getClass();
                z = false;
            }
            else {
                if(a0.f0 == 3) {
                    a0.e();
                }
                z = a0.W.o.v0(xb1.a);
            }
        }
        else {
            if(a0.f0 == 3) {
                a0.e();
            }
            z = a0.W.o.v0(xb0.a);
        }
        a a1 = a0.q();
        if(z && a1 != null) {
            int v = a0.W.o.J;
            if(v == 1) {
                this.r(a1, false);
                return z;
            }
            if(v == 2) {
                this.q(a1, false);
            }
        }
        return z;
    }

    public final void e(a a0, boolean z) {
        if(((hJ)((G7)(z ? this.b.A : this.b.B)).B).isEmpty()) {
            return;
        }
        if(!this.c) {
            throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if((z ? a0.W.g : a0.W.d)) {
            throw new IllegalArgumentException("node not yet measured");
        }
        this.f(a0, z);
    }

    public final void f(a a0, boolean z) {
        bt bt0 = a0.t();
        int v = bt0.B;
        G7 g70 = this.b;
        boolean z1 = true;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                a a1 = (a)arr_object[v1];
                if(!z && Tr.h(a1)) {
                label_13:
                    Bn bn0 = a1.W;
                    if(cl.F(a1) && !z) {
                        if(!bn0.g || !((hJ)((G7)g70.A).B).contains(a1)) {
                            this.e(a1, true);
                        }
                        else {
                            this.l(a1, true, false);
                        }
                    }
                    if((z ? bn0.g : bn0.d)) {
                        boolean z2 = ((hJ)((G7)g70.A).B).contains(a1);
                        if(!z) {
                            z2 = z2 || ((hJ)((G7)g70.B).B).contains(a1);
                        }
                        if(z2) {
                            this.l(a1, z, false);
                        }
                    }
                    if(!(z ? bn0.g : bn0.d)) {
                        this.f(a1, z);
                    }
                }
                else if(z) {
                    if(a1.p() == 1) {
                        goto label_13;
                    }
                    else {
                        zn zn0 = a1.W.p;
                        if(zn0 != null && (zn0.O != null && zn0.O.e())) {
                            goto label_13;
                        }
                    }
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        if((z ? a0.W.g : a0.W.d)) {
            boolean z3 = ((hJ)((G7)g70.A).B).contains(a0);
            if(z) {
                z1 = z3;
            }
            else if(!z3 && !((hJ)((G7)g70.B).B).contains(a0)) {
                z1 = false;
            }
            if(z1) {
                this.l(a0, z, false);
            }
        }
    }

    // Deobfuscation rating: LOW(20)
    public static boolean g(a a0) {
        return a0.W.d && Tr.h(a0);
    }

    public static boolean h(a a0) {
        An an0 = a0.W.o;
        return an0.J == 1 || an0.S.e();
    }

    public final boolean i(k2 k20) {
        a a1;
        boolean z1;
        boolean z = false;
        G7 g70 = this.b;
        a a0 = this.a;
        if(!a0.B()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if(!a0.C()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if(this.c) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if(this.g != null) {
            try {
                this.c = true;
                if(g70.r()) {
                    z1 = false;
                    while(true) {
                    label_10:
                        boolean z2 = g70.r();
                        goto label_11;
                    }
                }
                else {
                    goto label_28;
                }
                goto label_29;
            }
            catch(Throwable throwable0) {
                this.c = false;
                throw throwable0;
            }
        label_11:
            G7 g71 = (G7)g70.A;
            try {
                if(z2) {
                    boolean z3 = ((hJ)g71.B).isEmpty();
                    if(z3) {
                        G7 g72 = (G7)g70.B;
                        a a2 = (a)((hJ)g72.B).first();
                        g72.t(a2);
                        a1 = a2;
                    }
                    else {
                        a1 = (a)((hJ)g71.B).first();
                        g71.t(a1);
                    }
                    if(a1 != a0 || !this.l(a1, !z3, true)) {
                        goto label_10;
                    }
                    z1 = true;
                    goto label_10;
                }
                if(k20 != null) {
                    k20.c();
                    goto label_29;
                label_28:
                    z1 = false;
                }
            label_29:
                this.c = false;
                z = z1;
            }
            catch(Throwable throwable0) {
                this.c = false;
                throw throwable0;
            }
        }
        this.a();
        return z;
    }

    public final void j(a a0, long v) {
        Bn bn0 = a0.W;
        if(a0.e0) {
            return;
        }
        a a1 = this.a;
        if(a0.equals(a1)) {
            throw new IllegalArgumentException("measureAndLayout called on root");
        }
        if(!a1.B()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if(!a1.C()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if(this.c) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if(this.g != null) {
            try {
                this.c = true;
                ((G7)this.b.A).t(a0);
                ((G7)this.b.B).t(a0);
                boolean z = this.c(a0, new xb(v));
                if(a0.f0 == 3) {
                    a0.e();
                }
                boolean z1 = bn0.o.v0(v);
                a a2 = a0.q();
                if(z1 && a2 != null) {
                    int v2 = bn0.o.J;
                    if(v2 == 1) {
                        this.r(a2, false);
                    }
                    else if(v2 == 2) {
                        this.q(a2, false);
                    }
                }
                if((z || bn0.h) && Jk.j(a0.D(), Boolean.TRUE)) {
                    a0.E();
                }
                if(bn0.e && a0.C()) {
                    a0.K();
                    ((bt)this.d.A).b(a0);
                    a0.d0 = true;
                }
            }
            finally {
                this.c = false;
            }
        }
        this.a();
    }

    public final void k() {
        G7 g70 = this.b;
        if(g70.r()) {
            a a0 = this.a;
            if(!a0.B()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if(!a0.C()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if(this.c) {
                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if(this.g != null) {
                try {
                    this.c = true;
                    if(!((hJ)((G7)g70.A).B).isEmpty()) {
                        if(a0.B == null) {
                            this.m(a0);
                        }
                        else {
                            this.n(a0, true);
                        }
                    }
                    this.n(a0, false);
                    this.c = false;
                    return;
                }
                catch(Throwable throwable0) {
                }
                this.c = false;
                throw throwable0;
            }
        }
    }

    public final boolean l(a a0, boolean z, boolean z1) {
        Zp zp0;
        boolean z4;
        boolean z3;
        int v = 0;
        if(a0.e0) {
            return false;
        }
        Bn bn0 = a0.W;
        if(a0.C() || bn0.o.R || Tr.g(a0) || Jk.j(a0.D(), Boolean.TRUE) || bn0.g && (a0.p() == 1 || bn0.p != null && (bn0.p.O != null && bn0.p.O.e())) || bn0.o.S.e() || bn0.p != null && (bn0.p.O != null && bn0.p.O.e())) {
            boolean z2 = bn0.g;
            a a1 = this.a;
            if(z2 || bn0.d) {
                xb xb0 = a0 == a1 ? this.g : null;
                z3 = !z2 || !z ? false : this.c(a0, xb0);
                z4 = this.d(a0, xb0);
            }
            else {
                z3 = false;
                z4 = false;
            }
            if(z1) {
                if((z3 || bn0.h) && Jk.j(a0.D(), Boolean.TRUE) && z) {
                    a0.E();
                }
                if(bn0.e) {
                    if(a0 == a1) {
                    label_21:
                        if(a0 == a1) {
                            if(a0.f0 == 3) {
                                a0.f();
                            }
                            a a3 = a0.q();
                            if(a3 == null) {
                                zp0 = new Zp(1, ((n2)Wl.P(a0)));
                            }
                            else {
                                vl vl0 = (vl)a3.V.c;
                                if(vl0 == null) {
                                    zp0 = new Zp(1, ((n2)Wl.P(a0)));
                                }
                                else {
                                    zp0 = vl0.G;
                                    if(zp0 == null) {
                                        zp0 = new Zp(1, ((n2)Wl.P(a0)));
                                    }
                                }
                            }
                            Zp.f(zp0, bn0.o, 0, 0);
                        }
                        else {
                            a0.K();
                        }
                        ((bt)this.d.A).b(a0);
                        a0.d0 = true;
                    }
                    else {
                        a a2 = a0.q();
                        if(a2 != null && a2.C() && bn0.o.R) {
                            goto label_21;
                        }
                    }
                }
            }
            bt bt0 = this.f;
            if(bt0.k()) {
                int v1 = bt0.B;
                if(v1 > 0) {
                    Object[] arr_object = bt0.z;
                    while(true) {
                        Sr sr0 = (Sr)arr_object[v];
                        if(sr0.a.B()) {
                            boolean z5 = sr0.c;
                            a a4 = sr0.a;
                            if(sr0.b) {
                                this.p(a4, z5);
                            }
                            else {
                                this.r(a4, z5);
                            }
                        }
                        ++v;
                        if(v >= v1) {
                            break;
                        }
                    }
                }
                bt0.f();
            }
            v = z4;
        }
        return v != 0;
    }

    public final void m(a a0) {
        bt bt0 = a0.t();
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            while(true) {
                a a1 = (a)arr_object[v1];
                if(Tr.h(a1)) {
                    if(cl.F(a1)) {
                        this.n(a1, true);
                    }
                    else {
                        this.m(a1);
                    }
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void n(a a0, boolean z) {
        xb xb0 = a0 == this.a ? this.g : null;
        if(z) {
            this.c(a0, xb0);
            return;
        }
        this.d(a0, xb0);
    }

    public final boolean o(a a0, boolean z) {
        switch(C4.v(a0.W.c)) {
            case 1: 
            case 3: {
                break;
            }
            case 0: 
            case 2: 
            case 4: {
                Bn bn0 = a0.W;
                if(!bn0.g && !bn0.h || z) {
                    bn0.h = true;
                    bn0.i = true;
                    bn0.e = true;
                    bn0.f = true;
                    if(!a0.e0) {
                        a a1 = a0.q();
                        boolean z1 = Jk.j(a0.D(), Boolean.TRUE);
                        G7 g70 = this.b;
                        if(z1 && (a1 == null || !a1.W.g) && (a1 == null || !a1.W.h)) {
                            g70.h(a0, true);
                            return !this.c;
                        }
                        if(a0.C() && (a1 == null || !a1.W.e) && (a1 == null || !a1.W.d)) {
                            g70.h(a0, false);
                        }
                        return !this.c;
                    }
                }
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        return false;
    }

    public final boolean p(a a0, boolean z) {
        if(a0.B == null) {
            throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        Bn bn0 = a0.W;
        switch(C4.v(bn0.c)) {
            case 1: {
                break;
            }
            case 0: 
            case 2: 
            case 3: {
                Sr sr0 = new Sr(a0, true, z);
                this.f.b(sr0);
                return false;
            }
            case 4: {
                if(!bn0.g || z) {
                    bn0.g = true;
                    bn0.d = true;
                    if(!a0.e0) {
                        boolean z1 = Jk.j(a0.D(), Boolean.TRUE);
                        G7 g70 = this.b;
                        if(z1 || bn0.g && (a0.p() == 1 || bn0.p != null && (bn0.p.O != null && bn0.p.O.e()))) {
                            a a1 = a0.q();
                            if(a1 == null || !a1.W.g) {
                                g70.h(a0, true);
                                return !this.c;
                            }
                        }
                        if(a0.C() || Tr.g(a0)) {
                            a a2 = a0.q();
                            if(a2 == null || !a2.W.d) {
                                g70.h(a0, false);
                                return !this.c;
                            }
                        }
                        return !this.c;
                    }
                }
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        return false;
    }

    public final boolean q(a a0, boolean z) {
        switch(C4.v(a0.W.c)) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                break;
            }
            case 4: {
                Bn bn0 = a0.W;
                if(z || a0.C() != bn0.o.R || !bn0.d && !bn0.e) {
                    bn0.e = true;
                    bn0.f = true;
                    if(!a0.e0) {
                        if(bn0.o.R) {
                            a a1 = a0.q();
                            if((a1 == null || !a1.W.e) && (a1 == null || !a1.W.d)) {
                                this.b.h(a0, false);
                            }
                        }
                        return !this.c;
                    }
                }
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        return false;
    }

    public final boolean r(a a0, boolean z) {
        switch(C4.v(a0.W.c)) {
            case 0: 
            case 1: {
                break;
            }
            case 2: 
            case 3: {
                Sr sr0 = new Sr(a0, false, z);
                this.f.b(sr0);
                break;
            }
            case 4: {
                Bn bn0 = a0.W;
                if(!bn0.d || z) {
                    bn0.d = true;
                    if(!a0.e0) {
                        if(a0.C() || Tr.g(a0)) {
                            a a1 = a0.q();
                            if(a1 == null || !a1.W.d) {
                                this.b.h(a0, false);
                            }
                        }
                        return !this.c;
                    }
                }
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        return false;
    }

    public final void s(long v) {
        boolean z = false;
        if(!(this.g == null ? false : xb.b(this.g.a, v))) {
            if(this.c) {
                throw new IllegalArgumentException("updateRootConstraints called while measuring");
            }
            this.g = new xb(v);
            a a0 = this.a;
            a a1 = a0.B;
            Bn bn0 = a0.W;
            if(a1 != null) {
                bn0.g = true;
            }
            bn0.d = true;
            if(a1 != null) {
                z = true;
            }
            this.b.h(a0, z);
        }
    }
}

