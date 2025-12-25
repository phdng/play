public final class Ui {
    public final int a;

    public Ui(int v) {
        this.a = v;
    }

    public static final boolean a(int v, int v1) {
        return v == v1;
    }

    public static String b(int v) {
        if(Ui.a(v, 0)) {
            return "None";
        }
        if(Ui.a(v, 1)) {
            return "All";
        }
        if(Ui.a(v, 2)) {
            return "Weight";
        }
        return Ui.a(v, 3) ? "Style" : "Invalid";
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Ui && this.a == ((Ui)object0).a;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override
    public final String toString() {
        return Ui.b(this.a);
    }
}

