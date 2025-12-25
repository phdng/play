import androidx.compose.foundation.gestures.a;
import java.util.List;

public final class Bs extends Cz implements dj {
    public int B;
    public Object C;
    public final Ds D;

    public Bs(Ds ds0, Pb pb0) {
        this.D = ds0;
        super(pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Bs(this.D, pb0);
        pb1.C = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        long v5;
        cG cG0;
        Fc fc0 = Fc.z;
        switch(this.B) {
            case 0: {
                Lk.M0(object0);
                cG0 = (cG)this.C;
                goto label_34;
            }
            case 1: {
                cG0 = (cG)this.C;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            Object object1 = ((mx)object0).a;
            int v = ((List)object1).size();
            int v2 = 0;
            while(v2 < v) {
                if(((tx)((List)object1).get(v2)).b()) {
                    goto label_34;
                }
                ++v2;
            }
            Ds ds0 = this.D;
            ds0.P.getClass();
            Wt wt0 = new Wt(Wt.b);
            Object object2 = ((mx)object0).a;
            int v3 = ((List)object2).size();
            for(int v4 = 0; true; ++v4) {
                v5 = wt0.a;
                if(v4 >= v3) {
                    break;
                }
                wt0 = new Wt(Wt.g(v5, ((tx)((List)object2).get(v4)).j));
            }
            long v6 = Wt.h(v5, -cG0.O(64.0f));
            qJ.O(ds0.s0(), null, 0, new As(ds0.O, v6, null), 3);
            int v7 = ((List)object2).size();
            for(int v1 = 0; v1 < v7; ++v1) {
                ((tx)((List)object2).get(v1)).a();
            }
        label_34:
            this.C = cG0;
            this.B = 1;
            object0 = a.a(cG0, this);
        }
        while(object0 != fc0);
        return fc0;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Bs)this.b(((Pb)object1), ((cG)object0))).f(PJ.a);
        return Fc.z;
    }
}

