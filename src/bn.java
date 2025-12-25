import androidx.compose.ui.node.a;

public final class Bn {
    public final a a;
    public boolean b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public final An o;
    public zn p;
    public long q;
    public final K r;

    public Bn(a a0) {
        this.a = a0;
        this.c = 5;
        this.o = new An(this);
        this.q = Fd.e(0, 0, 15);
        this.r = new K(18, this);
    }

    public final Jt a() {
        return (Jt)this.a.V.d;
    }

    public final void b(int v) {
        int v1 = this.n;
        this.n = v;
        if((v1 == 0 ? 1 : 0) != (v == 0 ? 1 : 0)) {
            a a0 = this.a.q();
            Bn bn0 = a0 == null ? null : a0.W;
            if(bn0 != null) {
                if(v == 0) {
                    bn0.b(bn0.n - 1);
                    return;
                }
                bn0.b(bn0.n + 1);
            }
        }
    }

    public final void c(boolean z) {
        if(this.m != z) {
            this.m = z;
            if(z && !this.l) {
                this.b(this.n + 1);
                return;
            }
            if(!z && !this.l) {
                this.b(this.n - 1);
            }
        }
    }

    public final void d(boolean z) {
        if(this.l != z) {
            this.l = z;
            if(z && !this.m) {
                this.b(this.n + 1);
                return;
            }
            if(!z && !this.m) {
                this.b(this.n - 1);
            }
        }
    }

    public final void e() {
        An an0 = this.o;
        a a0 = this.a;
        Bn bn0 = an0.d0;
        if((an0.P != null || bn0.a().q() != null) && an0.O) {
            an0.O = false;
            an0.P = bn0.a().q();
            a a1 = a0.q();
            if(a1 != null) {
                a.O(a1, false, 3);
            }
        }
        zn zn0 = this.p;
        if(zn0 != null) {
            Bn bn1 = zn0.V;
            if((zn0.T != null || bn1.a().F0().H.q() != null) && zn0.S) {
                zn0.S = false;
                zn0.T = bn1.a().F0().H.q();
                if(cl.F(a0)) {
                    a a2 = a0.q();
                    if(a2 != null) {
                        a.O(a2, false, 3);
                    }
                }
                else {
                    a a3 = a0.q();
                    if(a3 != null) {
                        a.M(a3, false, 3);
                    }
                }
            }
        }
    }
}

