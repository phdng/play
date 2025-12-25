import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class Aw extends AbstractMap implements Fm, Jw, Map {
    public Qm A;
    public jJ B;
    public Object C;
    public int D;
    public int E;
    public yw z;

    public Aw(yw yw0) {
        this.z = yw0;
        this.A = new Qm(6);
        this.B = yw0.z;
        yw0.getClass();
        this.E = yw0.A;
    }

    public yw a() {
        yw yw0 = this.z;
        if(this.B != yw0.z) {
            this.A = new Qm(6);
            yw0 = new yw(this.B, this.E);
        }
        this.z = yw0;
        return yw0;
    }

    @Override  // Jw
    public Kw b() {
        return this.a();
    }

    public final void c(int v) {
        this.E = v;
        ++this.D;
    }

    @Override
    public final void clear() {
        this.B = jJ.e;
        this.c(0);
    }

    @Override
    public boolean containsKey(Object object0) {
        jJ jJ0 = this.B;
        return object0 == null ? jJ0.d(0, 0, null) : jJ0.d(object0.hashCode(), 0, object0);
    }

    @Override
    public final Set entrySet() {
        return new Cw(0, this);
    }

    @Override
    public Object get(Object object0) {
        jJ jJ0 = this.B;
        return object0 == null ? jJ0.g(0, 0, null) : jJ0.g(object0.hashCode(), 0, object0);
    }

    @Override
    public final Set keySet() {
        return new Cw(1, this);
    }

    @Override
    public final Object put(Object object0, Object object1) {
        this.C = null;
        this.B = this.B.l((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        return this.C;
    }

    @Override
    public final void putAll(Map map0) {
        yw yw0 = null;
        yw yw1 = map0 instanceof yw ? ((yw)map0) : null;
        if(yw1 == null) {
            Aw aw0 = map0 instanceof Aw ? ((Aw)map0) : null;
            if(aw0 != null) {
                yw0 = aw0.a();
            }
        }
        else {
            yw0 = yw1;
        }
        if(yw0 == null) {
            super.putAll(map0);
        }
        else {
            re re0 = new re();  // initializer: Ljava/lang/Object;-><init>()V
            re0.a = 0;
            int v = this.E;
            this.B = this.B.m(yw0.z, 0, re0, this);
            int v1 = yw0.A + v - re0.a;
            if(v != v1) {
                this.c(v1);
            }
        }
    }

    @Override
    public Object remove(Object object0) {
        this.C = null;
        jJ jJ0 = this.B.n((object0 == null ? 0 : object0.hashCode()), object0, 0, this);
        if(jJ0 == null) {
            jJ0 = jJ.e;
        }
        this.B = jJ0;
        return this.C;
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        int v = this.E;
        jJ jJ0 = this.B.o((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        if(jJ0 == null) {
            jJ0 = jJ.e;
        }
        this.B = jJ0;
        return v != this.E;
    }

    @Override
    public final int size() {
        return this.E;
    }

    @Override
    public final Collection values() {
        return new Fw(this);
    }
}

