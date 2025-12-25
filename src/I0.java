import java.util.ListIterator;

public abstract class i0 implements Cm, ListIterator {
    public int A;
    public int z;

    public i0(int v, int v1) {
        this.z = v;
        this.A = v1;
    }

    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean hasNext() {
        return this.z < this.A;
    }

    @Override
    public final boolean hasPrevious() {
        return this.z > 0;
    }

    @Override
    public final int nextIndex() {
        return this.z;
    }

    @Override
    public final int previousIndex() {
        return this.z - 1;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

