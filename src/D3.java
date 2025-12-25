import android.os.Handler;
import android.os.Looper;

public final class D3 extends bn implements bj {
    public final int A;
    public final Bx B;

    public D3(Bx bx0, int v) {
        this.A = v;
        this.B = bx0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        switch(this.A) {
            case 0: {
                in in0 = ((in)object0).s();
                this.B.N.setValue(in0);
                this.B.j();
                return PJ.a;
            }
            case 1: {
                Pl pl0 = new Pl(((Pl)object0).a);
                this.B.M.setValue(pl0);
                this.B.k();
                return PJ.a;
            }
            default: {
                Bx bx0 = this.B;
                Handler handler0 = bx0.getHandler();
                if((handler0 == null ? null : handler0.getLooper()) == Looper.myLooper()) {
                    ((Zi)object0).c();
                    return PJ.a;
                }
                Handler handler1 = bx0.getHandler();
                if(handler1 != null) {
                    handler1.post(new m2(((Zi)object0), 1));
                }
                return PJ.a;
            }
        }
    }
}

