public final class Sx implements Ec, Ws {
    public final Ws A;
    public final xc z;

    public Sx(Ws ws0, xc xc0) {
        this.z = xc0;
        this.A = ws0;
    }

    @Override  // YE
    public final Object getValue() {
        return this.A.getValue();
    }

    @Override  // Ec
    public final xc k() {
        return this.z;
    }

    @Override  // Ws
    public final void setValue(Object object0) {
        this.A.setValue(object0);
    }
}

