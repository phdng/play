import java.util.ArrayList;
import java.util.List;

public final class Fj extends cK {
    public float[] b;
    public final ArrayList c;
    public boolean d;
    public long e;
    public List f;
    public boolean g;
    public x3 h;
    public bn i;
    public final H1 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public Fj() {
        this.c = new ArrayList();
        this.d = true;
        this.e = M9.h;
        this.f = Jg.z;
        this.g = true;
        this.j = new H1(12, this);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override  // cK
    public final void a(Mf mf0) {
        if(this.s) {
            float[] arr_f = this.b;
            if(arr_f == null) {
                arr_f = Qr.a();
                this.b = arr_f;
            }
            else {
                Qr.d(arr_f);
            }
            Qr.f(arr_f, this.q + this.m, this.r + this.n);
            double f = ((double)this.l) * 3.141593 / 180.0;
            float f1 = (float)Math.cos(f);
            float f2 = (float)Math.sin(f);
            float f3 = arr_f[0];
            float f4 = f2 * arr_f[4] + f1 * f3;
            float f5 = arr_f[4] * f1 + f3 * -f2;
            float f6 = arr_f[1];
            float f7 = f2 * arr_f[5] + f1 * f6;
            float f8 = arr_f[5] * f1 + f6 * -f2;
            float f9 = arr_f[2];
            float f10 = f2 * arr_f[6] + f1 * f9;
            float f11 = arr_f[6] * f1 + f9 * -f2;
            float f12 = arr_f[3];
            float f13 = f2 * arr_f[7] + f1 * f12;
            float f14 = f1 * arr_f[7] + -f2 * f12;
            arr_f[0] = f4;
            arr_f[1] = f7;
            arr_f[2] = f10;
            arr_f[3] = f13;
            arr_f[4] = f5;
            arr_f[5] = f8;
            arr_f[6] = f11;
            arr_f[7] = f14;
            float f15 = this.o;
            float f16 = this.p;
            arr_f[0] = f4 * f15;
            arr_f[1] = f7 * f15;
            arr_f[2] = f10 * f15;
            arr_f[3] = f13 * f15;
            arr_f[4] = f5 * f16;
            arr_f[5] = f8 * f16;
            arr_f[6] = f11 * f16;
            arr_f[7] = f14 * f16;
            arr_f[8] *= 1.0f;
            arr_f[9] *= 1.0f;
            arr_f[10] *= 1.0f;
            arr_f[11] *= 1.0f;
            Qr.f(arr_f, -this.m, -this.n);
            this.s = false;
        }
        if(this.g) {
            if(!this.f.isEmpty()) {
                x3 x30 = this.h;
                if(x30 == null) {
                    x30 = Wl.e();
                    this.h = x30;
                }
                pl.R(this.f, x30);
            }
            this.g = false;
        }
        G7 g70 = mf0.c0();
        long v1 = g70.q();
        g70.o().f();
        float[] arr_f1 = this.b;
        G7 g71 = (G7)((r1)g70.A).A;
        if(arr_f1 != null) {
            g71.o().m(arr_f1);
        }
        x3 x31 = this.h;
        if(!this.f.isEmpty() && x31 != null) {
            g71.o().j(x31, 1);
        }
        ArrayList arrayList0 = this.c;
        int v2 = arrayList0.size();
        for(int v = 0; v < v2; ++v) {
            ((cK)arrayList0.get(v)).a(mf0);
        }
        g70.o().b();
        g70.u(v1);
    }

    @Override  // cK
    public final bj b() {
        return this.i;
    }

    @Override  // cK
    public final void d(H1 h10) {
        this.i = h10;
    }

    public final void e(int v, cK cK0) {
        ArrayList arrayList0 = this.c;
        if(v < arrayList0.size()) {
            arrayList0.set(v, cK0);
        }
        else {
            arrayList0.add(cK0);
        }
        this.g(cK0);
        cK0.d(this.j);
        this.c();
    }

    public final void f(long v) {
        if(!this.d) {
            return;
        }
        long v1 = M9.h;
        if(v != v1) {
            long v2 = this.e;
            if(v2 == v1) {
                this.e = v;
                return;
            }
            if(M9.i(v2) != M9.i(v) || M9.h(v2) != M9.h(v) || M9.f(v2) != M9.f(v)) {
                this.d = false;
                this.e = v1;
            }
        }
    }

    public final void g(cK cK0) {
        if(cK0 instanceof bw) {
            j7 j70 = ((bw)cK0).b;
            if(this.d && j70 != null) {
                if(j70 instanceof GE) {
                    this.f(((GE)j70).a);
                }
                else {
                    this.d = false;
                    this.e = M9.h;
                }
            }
            j7 j71 = ((bw)cK0).g;
            if(this.d && j71 != null) {
                if(j71 instanceof GE) {
                    this.f(((GE)j71).a);
                    return;
                }
                this.d = false;
                this.e = M9.h;
            }
        }
        else if(cK0 instanceof Fj) {
            if(((Fj)cK0).d && this.d) {
                this.f(((Fj)cK0).e);
                return;
            }
            this.d = false;
            this.e = M9.h;
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VGroup: ");
        stringBuilder0.append(this.k);
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            cK cK0 = (cK)arrayList0.get(v1);
            stringBuilder0.append("\t");
            stringBuilder0.append(cK0.toString());
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }
}

