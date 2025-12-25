import android.view.DisplayCutout;

public final class Oe {
    public final DisplayCutout a;

    public Oe(DisplayCutout displayCutout0) {
        this.a = displayCutout0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return Oe.class == class0 ? St.a(this.a, ((Oe)object0).a) : false;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}

