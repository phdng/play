import android.view.Choreographer;

public final class S3 extends XF implements dj {
    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new S3(2, pb0);  // initializer: LXF;-><init>(ILPb;)V
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        return Choreographer.getInstance();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((S3)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

