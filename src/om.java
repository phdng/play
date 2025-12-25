import android.view.KeyEvent;

public final class Om extends is implements Nm {
    public Object M;
    public bn N;

    @Override  // Nm
    public final boolean l(KeyEvent keyEvent0) {
        return this.N == null ? false : ((Boolean)((bj)this.N).n(new Km(keyEvent0))).booleanValue();
    }

    @Override  // Nm
    public final boolean q(KeyEvent keyEvent0) {
        return this.M == null ? false : ((Boolean)((bj)this.M).n(new Km(keyEvent0))).booleanValue();
    }
}

