public final class Pl {
    public final long a;

    public Pl(long v) {
        this.a = v;
    }

    public static final boolean a(long v, long v1) {
        return v == v1;
    }

    public static String b(long v) {
        return ((int)(v >> 0x20)) + " x " + ((int)(v & 0xFFFFFFFFL));
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Pl && this.a == ((Pl)object0).a;
    }

    @Override
    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    @Override
    public final String toString() {
        return Pl.b(this.a);
    }
}

