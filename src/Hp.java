import java.util.Locale;

public final class Hp {
    public final r1 a;

    public Hp(r1 r10) {
        this.a = r10;
    }

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof Hp)) {
            return false;
        }
        return this == object0 ? true : Jk.j(((Locale)this.a.A).toLanguageTag(), ((Locale)((Hp)object0).a.A).toLanguageTag());
    }

    @Override
    public final int hashCode() {
        return ((Locale)this.a.A).toLanguageTag().hashCode();
    }

    @Override
    public final String toString() {
        return ((Locale)this.a.A).toLanguageTag();
    }
}

