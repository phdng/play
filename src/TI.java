public final class Ti {
    public final int a;

    public Ti(int v) {
        this.a = v;
    }

    public static final boolean a(int v, int v1) {
        return v == v1;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Ti && this.a == ((Ti)object0).a;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override
    public final String toString() {
        int v = this.a;
        if(Ti.a(v, 0)) {
            return "Normal";
        }
        return Ti.a(v, 1) ? "Italic" : "Invalid";
    }
}

