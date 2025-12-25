public final class Pe implements dz {
    public Qe A;
    public final bj z;

    public Pe(bj bj0) {
        this.z = bj0;
    }

    @Override  // dz
    public final void a() {
        Qe qe0 = this.A;
        if(qe0 != null) {
            qe0.a();
        }
        this.A = null;
    }

    @Override  // dz
    public final void b() {
        this.A = (Qe)this.z.n(qJ.s);
    }

    @Override  // dz
    public final void c() {
    }
}

