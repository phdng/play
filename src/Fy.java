public final class Fy extends ZD {
    public final bj e;
    public int f;

    public Fy(int v, eE eE0, bj bj0) {
        super(v, eE0);
        this.e = bj0;
        this.f = 1;
    }

    @Override  // ZD
    public final void c() {
        if(!this.c) {
            this.l();
            this.c = true;
            Object object0 = gE.b;
            synchronized(object0) {
                int v1 = this.d;
                if(v1 >= 0) {
                    gE.t(v1);
                    this.d = -1;
                }
            }
        }
    }

    @Override  // ZD
    public final bj f() {
        return this.e;
    }

    @Override  // ZD
    public final boolean g() {
        return true;
    }

    @Override  // ZD
    public final bj i() {
        return null;
    }

    @Override  // ZD
    public final void k() {
        ++this.f;
    }

    @Override  // ZD
    public final void l() {
        int v = this.f - 1;
        this.f = v;
        if(v == 0) {
            this.a();
        }
    }

    @Override  // ZD
    public final void m() {
    }

    @Override  // ZD
    public final void n(hF hF0) {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override  // ZD
    public final ZD t(bj bj0) {
        gE.d(this);
        return new tt(this.b, this.a, bj0, this);
    }
}

