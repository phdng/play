public final class Ei extends is implements ls, vj {
    public boolean M;
    public Jt N;

    @Override  // vj
    public final void E(Jt jt0) {
        bj bj0 = null;
        this.N = jt0;
        if(!this.M) {
            return;
        }
        if(!jt0.H0().L) {
            bj bj1 = this.L ? ((bj)this.n(Di.a)) : null;
            if(bj1 != null) {
                bj1.n(null);
            }
        }
        else if(this.N != null && this.N.H0().L) {
            if(this.L) {
                bj0 = (bj)this.n(Di.a);
            }
            if(bj0 != null) {
                bj0.n(this.N);
            }
        }
    }
}

