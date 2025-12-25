public final class Gy implements Sh, ZE, kj {
    public final Xs z;

    public Gy(Xs xs0) {
        this.z = xs0;
    }

    @Override  // Sh
    public final Object b(Th th0, Pb pb0) {
        ((bF)this.z).b(th0, pb0);
        return Fc.z;
    }

    @Override  // kj
    public final Sh d(xc xc0, int v, int v1) {
        return ((v < 0 || v >= 2) && v != -2 || v1 != 2) && (v != -3 && v != 0 || v1 != 1) ? new D8(this, xc0, v, v1) : this;  // initializer: LC8;-><init>(LSh;Lxc;II)V
    }

    @Override  // ZE
    public final Object getValue() {
        return ((bF)this.z).getValue();
    }
}

