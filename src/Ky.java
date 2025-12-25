public final class Ky {
    public int a;
    public hb b;
    public J1 c;
    public dj d;
    public int e;
    public Qs f;
    public Ts g;

    public Ky(hb hb0) {
        this.b = hb0;
    }

    public final boolean a() {
        if(this.b != null) {
            return this.c == null ? false : this.c.a();
        }
        return false;
    }

    public final int b(Object object0) {
        hb hb0 = this.b;
        if(hb0 != null) {
            int v = hb0.p(this, object0);
            return v == 0 ? 1 : v;
        }
        return 1;
    }

    public final void c(boolean z) {
        if(z) {
            this.a |= 0x20;
            return;
        }
        this.a &= -33;
    }
}

