import android.os.Handler;

public final class Rx implements dp {
    public int A;
    public boolean B;
    public boolean C;
    public Handler D;
    public final fp E;
    public final c2 F;
    public final r1 G;
    public static final Rx H;
    public int z;

    static {
        Rx.H = new Rx();
    }

    public Rx() {
        this.B = true;
        this.C = true;
        this.E = new fp(this);
        this.F = new c2(7, this);
        this.G = new r1(23, this);
    }

    // Detected as a lambda implementation
    @Override  // dp
    public final fp b() [...]

    public final void c() {
        int v = this.A + 1;
        this.A = v;
        if(v == 1) {
            if(this.B) {
                this.E.d(Xo.ON_RESUME);
                this.B = false;
                return;
            }
            this.D.removeCallbacks(this.F);
        }
    }
}

