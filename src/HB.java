public final class Hb {
    public final Y6 a;
    public final U7 b;

    public Hb(Y6 y60, U7 u70) {
        this.a = y60;
        this.b = u70;
    }

    @Override
    public final String toString() {
        U7 u70 = this.b;
        if(u70.D.c(Bc.A) != null) {
            throw new ClassCastException();
        }
        Lm.z(16);
        return "Request@" + Integer.toString(this.hashCode(), 16) + "(currentBounds()=" + this.a.c() + ", continuation=" + u70 + ')';
    }
}

