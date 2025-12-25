public final class T5 extends z {
    @Override  // v
    public final void j(r1 r10, boolean z) {
        r10.E(z, 49, this.z);
    }

    @Override  // v
    public final int m(boolean z) {
        int v = z ? 4 : 3;
        g[] arr_g = this.z;
        for(int v1 = 0; v1 < arr_g.length; ++v1) {
            v += arr_g[v1].d().m(true);
        }
        return v;
    }
}

