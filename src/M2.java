import android.content.Context;
import android.view.View;

public final class M2 implements Qe {
    public final int a;
    public final Object b;
    public final Object c;

    public M2(Object object0, int v, Object object1) {
        this.a = v;
        this.b = object0;
        this.c = object1;
        super();
    }

    @Override  // Qe
    public final void a() {
        Object object0 = this.c;
        Object object1 = this.b;
        switch(this.a) {
            case 0: {
                ((Context)object1).getApplicationContext().unregisterComponentCallbacks(((O2)object0));
                return;
            }
            case 1: {
                ((nl)object1).a.l(((kl)object0));
                return;
            }
            case 2: {
                ((Po)object1).c.add(object0);
                return;
            }
            case 3: {
                ((dp)object1).b().f(((hq)object0));
                return;
            }
            case 4: {
                Ix ix0 = (Ix)((Ws)object1).getValue();
                if(ix0 != null) {
                    Hx hx0 = new Hx(ix0);
                    if(((Ns)object0) != null) {
                        ((Ns)object0).b(hx0);
                    }
                    ((Ws)object1).setValue(null);
                }
                return;
            }
            case 5: {
                ((bJ)object1).i.remove(((bJ)object0));
                return;
            }
            case 6: {
                VI vI0 = (VI)((WI)object0).b.getValue();
                if(vI0 != null) {
                    ((bJ)object1).h.remove(vI0.z);
                }
                return;
            }
            case 7: {
                ((bJ)object1).h.remove(((YI)object0));
                return;
            }
            default: {
                int v = ((NL)object1).s - 1;
                ((NL)object1).s = v;
                if(v == 0) {
                    FK.u(((View)object0), null);
                    MK.b(((View)object0), null);
                    ((View)object0).removeOnAttachStateChangeListener(((NL)object1).t);
                }
            }
        }
    }
}

