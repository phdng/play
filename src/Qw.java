import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

public final class Qw extends i0 {
    public final Ow B;
    public int C;
    public iJ D;
    public int E;

    public Qw(Ow ow0, int v) {
        super(v, ow0.a());
        this.B = ow0;
        this.C = ow0.g();
        this.E = -1;
        this.c();
    }

    public final void a() {
        if(this.C != this.B.g()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override  // i0
    public final void add(Object object0) {
        this.a();
        this.B.add(this.z, object0);
        ++this.z;
        this.A = this.B.a();
        this.C = this.B.g();
        this.E = -1;
        this.c();
    }

    public final void c() {
        Ow ow0 = this.B;
        Object[] arr_object = ow0.E;
        if(arr_object == null) {
            this.D = null;
            return;
        }
        int v = ow0.G - 1 & 0xFFFFFFE0;
        int v1 = this.z <= v ? this.z : v;
        int v2 = ow0.C / 5 + 1;
        iJ iJ0 = this.D;
        if(iJ0 == null) {
            this.D = new iJ(arr_object, v1, v, v2);
            return;
        }
        iJ0.z = v1;
        iJ0.A = v;
        iJ0.B = v2;
        if(iJ0.C.length < v2) {
            iJ0.C = new Object[v2];
        }
        int v3 = 0;
        iJ0.C[0] = arr_object;
        if(v1 == v) {
            v3 = 1;
        }
        iJ0.D = v3;
        iJ0.c(v1 - v3, 1);
    }

    @Override
    public final Object next() {
        this.a();
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.z;
        this.E = v;
        iJ iJ0 = this.D;
        Ow ow0 = this.B;
        if(iJ0 == null) {
            this.z = v + 1;
            return ow0.F[v];
        }
        if(iJ0.hasNext()) {
            ++this.z;
            return iJ0.next();
        }
        int v1 = this.z;
        this.z = v1 + 1;
        return ow0.F[v1 - iJ0.A];
    }

    @Override
    public final Object previous() {
        this.a();
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        int v = this.z;
        this.E = v - 1;
        iJ iJ0 = this.D;
        Ow ow0 = this.B;
        if(iJ0 == null) {
            this.z = v - 1;
            return ow0.F[v - 1];
        }
        int v1 = iJ0.A;
        if(v > v1) {
            this.z = v - 1;
            return ow0.F[v - 1 - v1];
        }
        this.z = v - 1;
        return iJ0.previous();
    }

    @Override  // i0
    public final void remove() {
        this.a();
        int v = this.E;
        if(v == -1) {
            throw new IllegalStateException();
        }
        Ow ow0 = this.B;
        ow0.c(v);
        int v1 = this.E;
        if(v1 < this.z) {
            this.z = v1;
        }
        this.A = ow0.a();
        this.C = ow0.g();
        this.E = -1;
        this.c();
    }

    @Override  // i0
    public final void set(Object object0) {
        this.a();
        int v = this.E;
        if(v == -1) {
            throw new IllegalStateException();
        }
        this.B.set(v, object0);
        this.C = this.B.g();
        this.c();
    }
}

