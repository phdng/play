public final class R5 extends y {
    @Override  // y
    public final z A() {
        return new T5(false, this.z);  // initializer: Lz;-><init>(Z[Lg;)V
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        r10.E(z, 0x30, this.z);
    }

    @Override  // v
    public final int m(boolean z) {
        int v = z ? 4 : 3;
        for(int v1 = 0; v1 < this.z.length; ++v1) {
            v += this.z[v1].d().m(true);
        }
        return v;
    }

    @Override  // y
    public final c x() {
        return new M5(this.r());
    }

    @Override  // y
    public final Wc y() {
        return ((y)this.q()).y();
    }

    @Override  // y
    public final s z() {
        s[] arr_s = this.s();
        return new P5(P5.s(arr_s), arr_s);
    }
}

