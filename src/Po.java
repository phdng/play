import java.util.LinkedHashSet;
import java.util.Map;

public final class Po implements DA, HA {
    public final IA a;
    public final Wv b;
    public final LinkedHashSet c;

    public Po(HA hA0, Map map0) {
        IA iA0 = new IA(map0, new Oo(hA0, 0));
        super();
        this.a = iA0;
        this.b = ol.G(null, B1.j0);
        this.c = new LinkedHashSet();
    }

    @Override  // HA
    public final X4 a(String s, Zi zi0) {
        return this.a.a(s, zi0);
    }

    @Override  // DA
    public final void b(Object object0, Ca ca0, cb cb0, int v) {
        cb0.W(0xD671DF0F);
        DA dA0 = (DA)this.b.getValue();
        if(dA0 == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        dA0.b(object0, ca0, cb0, v & 0x70 | 520);
        qJ.e(object0, new N2(this, 14, object0), cb0);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Z2(this, object0, ca0, v, 7);
        }
    }

    @Override  // DA
    public final void c(Object object0) {
        DA dA0 = (DA)this.b.getValue();
        if(dA0 == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        dA0.c(object0);
    }

    @Override  // HA
    public final boolean d(Object object0) {
        return this.a.d(object0);
    }

    @Override  // HA
    public final Object e(String s) {
        return this.a.e(s);
    }
}

