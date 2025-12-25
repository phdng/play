import java.util.concurrent.CancellationException;

public class U6 {
    public final bt a;

    public U6(int v) {
        switch(v) {
            case 1: {
                super();
                this.a = new bt(new Sn[16]);
                return;
            }
            case 2: {
                super();
                this.a = new bt(new Dt[16]);
                return;
            }
            default: {
                super();
                this.a = new bt(new Hb[16]);
            }
        }
    }

    public boolean a(Wp wp0, in in0, vi vi0, boolean z) {
        bt bt0 = this.a;
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            boolean z1 = false;
            do {
                z1 = ((Dt)arr_object[v1]).a(wp0, in0, vi0, z) || z1;
                ++v1;
            }
            while(v1 < v);
            return z1;
        }
        return false;
    }

    public void b(CancellationException cancellationException0) {
        bt bt0 = this.a;
        int v = bt0.B;
        T7[] arr_t7 = new T7[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_t7[v2] = ((Hb)bt0.z[v2]).b;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_t7[v1].u(cancellationException0);
        }
        if(!bt0.j()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public void c(vi vi0) {
        bt bt0 = this.a;
        for(int v = bt0.B - 1; -1 < v; --v) {
            if(((Dt)bt0.z[v]).c.b == 0) {
                bt0.m(v);
            }
        }
    }

    public void d() {
        int v = 0;
        while(true) {
            bt bt0 = this.a;
            if(v >= bt0.B) {
                break;
            }
            Dt dt0 = (Dt)bt0.z[v];
            if(dt0.b.L) {
                ++v;
                dt0.d();
            }
            else {
                bt0.m(v);
                dt0.f();
            }
        }
    }

    public void e() {
        bt bt0 = this.a;
        int v1 = new Ll(0, bt0.B - 1, 1).A;  // initializer: LJl;-><init>(III)V
        if(v1 >= 0) {
            for(int v = 0; true; ++v) {
                ((Hb)bt0.z[v]).b.l(PJ.a);
                if(v == v1) {
                    break;
                }
            }
        }
        bt0.f();
    }
}

