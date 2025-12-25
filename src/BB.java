public final class Bb implements hs {
    public final bj a;
    public qL b;

    public Bb(bj bj0) {
        this.a = bj0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Bb ? Jk.j(((Bb)object0).a, this.a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

