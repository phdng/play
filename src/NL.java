public final class Nl {
    public int a;

    public Nl(int v) {
        this.a = v;
    }

    @Override
    public final String toString() {
        Lm.z(16);
        return "IntRef(element = " + this.a + ")@" + Integer.toString(this.hashCode(), 16);
    }
}

