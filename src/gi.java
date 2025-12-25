import java.util.HashMap;
import java.util.LinkedHashSet;

public final class Gi {
    public final h1 a;
    public final hx b;
    public final G7 c;
    public final Ji d;
    public final r1 e;

    public Gi(h1 h10, m3 m30) {
        Ji ji0 = new Ji();  // initializer: Ljava/lang/Object;-><init>()V
        Ji.a.getClass();
        Lm.c(Pr.v(Ji.a, Ke.a).q(Hg.z).q(new OF(null)));  // initializer: Lrm;-><init>(Lom;)V
        r1 r10 = new r1(20);
        super();
        this.a = h10;
        this.b = m30;
        this.c = Hi.a;
        this.d = ji0;
        this.e = r10;
        new H1(10, this);
    }

    public final CJ a(BJ bJ0) {
        Object object0;
        CJ cJ0;
        G7 g70 = this.c;
        synchronized(((MA)g70.A)) {
            cJ0 = (CJ)((zg)g70.B).a(bJ0);
            if(cJ0 != null) {
                goto label_5;
            }
            goto label_24;
        }
    label_5:
        if(cJ0.A) {
            return cJ0;
        }
        zg zg0 = (zg)g70.B;
        synchronized(((MA)zg0.e)) {
            object0 = ((HashMap)zg0.f).remove(bJ0);
            ((LinkedHashSet)zg0.g).remove(bJ0);
            if(object0 != null) {
                zg0.b = zg0.e() - 1;
            }
        }
        CJ cJ1 = (CJ)object0;
    label_24:
        try {
            this.d.getClass();
            this.e.getClass();
            pG pG0 = bJ0.a;
            Qm qm0 = (Qm)this.e.A;
            int v1 = bJ0.c;
            Vi vi0 = bJ0.b;
            if((pG0 == null ? true : pG0 instanceof Qd)) {
                cJ0 = new CJ((qm0.z == 18 ? Qm.g(null, vi0, v1) : Qm.h(null, vi0, v1)));
            }
            else {
                cJ0 = pG0 instanceof tj ? new CJ(qm0.i(((tj)pG0), vi0, v1)) : null;
            }
        }
        catch(Exception exception0) {
            throw new IllegalStateException("Could not load font", exception0);
        }
        if(cJ0 != null) {
            synchronized(((MA)g70.A)) {
                if(((zg)g70.B).a(bJ0) == null && cJ0.A) {
                    ((zg)g70.B).b(bJ0, cJ0);
                }
                return cJ0;
            }
        }
        try {
            throw new IllegalStateException("Could not load font");
        }
        catch(Exception exception0) {
            throw new IllegalStateException("Could not load font", exception0);
        }
    }

    public final CJ b(pG pG0, Vi vi0, int v, int v1) {
        this.b.getClass();
        this.a.getClass();
        return this.a(new BJ(pG0, this.b.a(vi0), v, v1, null));
    }
}

