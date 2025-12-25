public final class Lc extends Pr {
    public final n6 w;

    public Lc(n6 n60) {
        this.w = n60;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Lc ? this.w.equals(((Lc)object0).w) : false;
    }

    @Override  // Pr
    public final int h(int v, jn jn0) {
        return this.w.a(0, v);
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.w.a);
    }

    @Override
    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.w + ')';
    }
}

