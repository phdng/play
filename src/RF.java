public final class Rf extends vy {
    public final nE b;

    public Rf(nE nE0, Zi zi0) {
        super(zi0);
        this.b = nE0;
    }

    @Override  // vy
    public final YE b(Object object0, YE yE0) {
        if(yE0 != null && yE0 instanceof Ws) {
            ((Ws)yE0).setValue(object0);
            return yE0;
        }
        return ol.G(object0, this.b);
    }
}

