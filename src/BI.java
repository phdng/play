public final class Bi extends is implements Ut, ib {
    public eo M;
    public boolean N;

    @Override  // Ut
    public final void o0() {
        az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
        ol.H(this, new j2(az0, 8, this));
        eo eo0 = (eo)az0.z;
        if(this.N) {
            eo eo1 = this.M;
            if(eo1 != null) {
                eo1.b();
            }
            if(eo0 == null) {
                eo0 = null;
            }
            else {
                eo0.a();
            }
            this.M = eo0;
        }
    }

    @Override  // is
    public final void y0() {
        eo eo0 = this.M;
        if(eo0 != null) {
            eo0.b();
        }
        this.M = null;
    }
}

