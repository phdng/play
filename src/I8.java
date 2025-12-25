public final class I8 extends C8 {
    public final XF D;

    public I8(ej ej0, Sh sh0, xc xc0, int v, int v1) {
        super(sh0, xc0, v, v1);
        this.D = (XF)ej0;
    }

    @Override  // C8
    public final C8 a(xc xc0, int v, int v1) {
        return new I8(((ej)this.D), this.C, xc0, v, v1);
    }

    @Override  // C8
    public final Object e(Th th0, Pb pb0) {
        Object object0 = Lm.B(new H8(this, th0, null), pb0);
        return object0 == Fc.z ? object0 : PJ.a;
    }
}

