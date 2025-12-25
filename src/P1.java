import java.util.Collections;
import java.util.List;

public final class P1 extends bn implements bj {
    public final int A;
    public final String B;

    public P1(String s, int v) {
        this.A = v;
        this.B = s;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        PJ pJ0 = PJ.a;
        String s = this.B;
        switch(this.A) {
            case 0: {
                Hm hm0 = CC.a[2];
                AC.d.a(((tC)object0), s);
                return pJ0;
            }
            case 1: {
                List list0 = Collections.singletonList(s);
                ((tC)object0).c(AC.a, list0);
                CC.d(((tC)object0), 5);
                return pJ0;
            }
            case 2: {
                List list1 = Collections.singletonList(s);
                ((tC)object0).c(AC.a, list1);
                CC.d(((tC)object0), 5);
                return pJ0;
            }
            case 3: {
                List list2 = Collections.singletonList(s);
                ((tC)object0).c(AC.a, list2);
                return pJ0;
            }
            default: {
                ((tC)object0).c(AC.D, s);
                return pJ0;
            }
        }
    }
}

