public final class Kc extends Pr {
    public final m6 w;

    public Kc(m6 m60) {
        this.w = m60;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Kc ? Jk.j(this.w, ((Kc)object0).w) : false;
    }

    @Override  // Pr
    public final int h(int v, jn jn0) {
        return this.w.a(0, v, jn0);
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.w.a);
    }

    @Override
    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.w + ')';
    }
}

