import java.util.concurrent.CancellationException;
import jeb.synthetic.FIN;

public final class Bj extends XF implements dj {
    public Iy D;
    public n7 E;
    public int F;
    public final o7 G;

    public Bj(o7 o70, Pb pb0) {
        this.G = o70;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Bj(this.G, pb0);
    }

    // This method was un-flattened
    @Override  // e6
    public final Object f(Object object0) {
        Iy iy0;
        Fc fc0 = Fc.z;
        CancellationException cancellationException0 = null;
        switch(this.F) {
            case 0: {
                Lk.M0(object0);
                iy0 = this.G;
                try {
                    n7 n70 = new n7(((o7)iy0));
                    goto label_25;
                label_8:
                    n70 = this.E;
                    iy0 = this.D;
                    Lk.M0(object0);
                    while(true) {
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_39;
                        }
                        PJ pJ0 = (PJ)n70.c();
                        Cj.b.set(false);
                        Object object1 = gE.b;
                        __monitor_enter(object1);
                        int v = FIN.finallyOpen$NT();
                        Gk gk0 = ((Aj)gE.i.get()).h;
                        if(gk0 == null || !gk0.e()) {
                            FIN.finallyExec$NT(v);
                        }
                        else {
                            FIN.finallyCodeBegin$NT(v);
                            __monitor_exit(object1);
                            FIN.finallyCodeEnd$NT(v);
                            gE.a();
                        }
                    label_25:
                        this.D = iy0;
                        this.E = n70;
                        this.F = 1;
                        object0 = n70.b(this);
                        if(object0 != fc0) {
                            continue;
                        }
                        return fc0;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                goto label_8;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(throwable0 instanceof CancellationException) {
            cancellationException0 = (CancellationException)throwable0;
        }
        if(cancellationException0 == null) {
            cancellationException0 = new CancellationException("Channel was consumed, consumer had failed");
            cancellationException0.initCause(throwable0);
        }
        iy0.a(cancellationException0);
        throw throwable0;
    label_39:
        iy0.a(null);
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Bj)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

