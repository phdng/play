public final class Qk {
    public final int a;

    public Qk(int v) {
        this.a = v;
    }

    public static final boolean a(int v, int v1) {
        return v == v1;
    }

    public static String b(int v) {
        if(Qk.a(v, 0)) {
            return "None";
        }
        if(Qk.a(v, 1)) {
            return "Default";
        }
        if(Qk.a(v, 2)) {
            return "Go";
        }
        if(Qk.a(v, 3)) {
            return "Search";
        }
        if(Qk.a(v, 4)) {
            return "Send";
        }
        if(Qk.a(v, 5)) {
            return "Previous";
        }
        if(Qk.a(v, 6)) {
            return "Next";
        }
        return Qk.a(v, 7) ? "Done" : "Invalid";
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Qk && this.a == ((Qk)object0).a;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override
    public final String toString() {
        return Qk.b(this.a);
    }
}

