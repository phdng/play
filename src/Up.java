import java.util.List;

public final class Up extends Cz implements dj {
    public tx B;
    public int C;
    public Object D;
    public final mH E;

    public Up(mH mH0, Pb pb0) {
        this.E = mH0;
        super(pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Up(this.E, pb0);
        pb1.D = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        tx tx0;
        cG cG1;
        cG cG0;
        Fc fc0 = Fc.z;
        mH mH0 = this.E;
        switch(this.C) {
            case 0: {
                Lk.M0(object0);
                cG0 = (cG)this.D;
                this.D = cG0;
                this.C = 1;
                object0 = TG.c(cG0, this, 2);
                if(object0 == fc0) {
                    return fc0;
                }
                mH0.f();
                cG1 = cG0;
                tx0 = (tx)object0;
                goto label_28;
            }
            case 1: {
                cG0 = (cG)this.D;
                Lk.M0(object0);
                mH0.f();
                cG1 = cG0;
                tx0 = (tx)object0;
                goto label_28;
            }
            case 2: {
                tx0 = this.B;
                cG1 = (cG)this.D;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            Object object1 = ((mx)object0).a;
            int v = ((List)object1).size();
            int v1 = 0;
            while(true) {
                if(v1 >= v) {
                    break alab1;
                }
                tx tx1 = (tx)((List)object1).get(v1);
                if(!sx.a(tx1.a, tx0.a) || !tx1.d) {
                    ++v1;
                    continue;
                }
            label_28:
                this.D = cG1;
                this.B = tx0;
                this.C = 2;
                object0 = cG1.b(nx.A, this);
                if(object0 != fc0) {
                    break;
                }
                return fc0;
            }
        }
        mH0.b();
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Up)this.b(((Pb)object1), ((cG)object0))).f(PJ.a);
    }
}

