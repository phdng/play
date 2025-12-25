import java.util.ArrayList;
import java.util.Iterator;

public final class Tb implements Nr {
    public final Ub a;

    public Tb(Ub ub0) {
        this.a = ub0;
    }

    @Override  // Nr
    public final void a(Li li0, Ct ct0) {
        String s = ((aH)ct0).f;
        ((ME)li0.d).a.append(s);
        ArrayList arrayList0 = this.a.a;
        if(!arrayList0.isEmpty()) {
            s.getClass();
            Iterator iterator0 = arrayList0.iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                object0.getClass();
                throw new ClassCastException();
            }
        }
    }
}

