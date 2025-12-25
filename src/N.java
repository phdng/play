import java.util.Collection;

public abstract class N implements Cm, Collection {
    public abstract int a();

    @Override
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean contains(Object object0) {
        if(!this.isEmpty()) {
            for(Object object1: this) {
                if(Jk.j(object1, object0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(!collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!this.contains(object0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isEmpty() {
        return this.a() == 0;
    }

    @Override
    public final boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.a();
    }

    @Override
    public final Object[] toArray() {
        return Pr.C(this);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        return Pr.D(this, arr_object);
    }

    @Override
    public final String toString() {
        return F9.T(this, ", ", "[", "]", new M(this, 0), 24);
    }
}

