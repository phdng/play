import java.util.concurrent.CancellationException;

public final class Jb extends XF implements dj {
    public int D;
    public Object E;
    public final Kb F;

    public Jb(Kb kb0, Pb pb0) {
        this.F = kb0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Jb(this.F, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        Kb kb0 = this.F;
        CancellationException cancellationException0 = null;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                om om0 = pl.v(((Ec)this.E).k());
                try {
                    try {
                        kb0.W = true;
                        LB lB0 = kb0.N;
                        Ib ib0 = new Ib(kb0, om0, null);
                        this.D = 1;
                        if(lB0.e(dt.z, ib0, this) == fc0) {
                            return fc0;
                        label_13:
                            Lk.M0(object0);
                        }
                        kb0.Q.e();
                        goto label_24;
                    }
                    catch(CancellationException cancellationException1) {
                        cancellationException0 = cancellationException1;
                        throw cancellationException0;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                goto label_13;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        kb0.W = false;
        kb0.Q.b(cancellationException0);
        kb0.U = false;
        throw throwable0;
    label_24:
        kb0.W = false;
        kb0.Q.b(null);
        kb0.U = false;
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Jb)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

