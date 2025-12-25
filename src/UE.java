public final class Ue implements Nt, bj {
    public final Object A;
    public final int z;

    public Ue(int v, Object object0) {
        this.z = v;
        this.A = object0;
        super();
    }

    public final void a(Throwable throwable0) {
        if(this.z != 0) {
            ((bj)this.A).n(throwable0);
            return;
        }
        ((Se)this.A).a();
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.z != 0) {
            this.a(((Throwable)object0));
            return PJ.a;
        }
        this.a(((Throwable)object0));
        return PJ.a;
    }

    @Override
    public final String toString() {
        return this.z == 0 ? "DisposeOnCancel[" + ((Se)this.A) + ']' : "InvokeOnCancel[" + ((bj)this.A).getClass().getSimpleName() + '@' + Fd.y(this) + ']';
    }
}

