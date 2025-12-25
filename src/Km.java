import android.view.KeyEvent;

public final class Km {
    public final KeyEvent a;

    public Km(KeyEvent keyEvent0) {
        this.a = keyEvent0;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Km && Jk.j(this.a, ((Km)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ')';
    }
}

