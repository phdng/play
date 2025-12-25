import java.util.ConcurrentModificationException;
import java.util.Iterator;

public final class Hj implements Cm, Iterator {
    public final int A;
    public int B;
    public final int C;
    public final BD z;

    public Hj(BD bD0, int v, int v1) {
        this.z = bD0;
        this.A = v1;
        this.B = v;
        this.C = bD0.F;
        if(bD0.E) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public final boolean hasNext() {
        return this.B < this.A;
    }

    @Override
    public final Object next() {
        BD bD0 = this.z;
        int v = this.C;
        if(bD0.F != v) {
            throw new ConcurrentModificationException();
        }
        int v1 = this.B;
        this.B = Lk.o(bD0.z, v1) + v1;
        return new CD(bD0, v1, v);
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

