public final class Id implements fl {
    public final Ws A;
    public final Ws B;
    public final Ws z;

    public Id(Ws ws0, Ws ws1, Ws ws2) {
        this.z = ws0;
        this.A = ws1;
        this.B = ws2;
    }

    @Override  // fl
    public final void d(xn xn0) {
        xn0.b();
        boolean z = ((Boolean)this.z.getValue()).booleanValue();
        Y7 y70 = xn0.z;
        if(z) {
            Mf.S(xn0, M9.c(M9.b, 0.3f), 0L, y70.d(), 0x7A);
            return;
        }
        if(((Boolean)this.A.getValue()).booleanValue() || ((Boolean)this.B.getValue()).booleanValue()) {
            Mf.S(xn0, M9.c(M9.b, 0.1f), 0L, y70.d(), 0x7A);
        }
    }
}

