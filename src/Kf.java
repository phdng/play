import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

public final class KF implements Cm, Collection {
    public final Set z;

    public KF() {
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        super();
        this.z = linkedHashSet0;
    }

    @Override
    public final boolean add(Object object0) {
        return this.z.add(object0);
    }

    @Override
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final void clear() {
        this.z.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return this.z.contains(object0);
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        return this.z.containsAll(collection0);
    }

    @Override
    public final boolean isEmpty() {
        return this.z.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return this.z.iterator();
    }

    @Override
    public final boolean remove(Object object0) {
        return this.z.remove(object0);
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        return this.z.remove(collection0);
    }

    @Override
    public final boolean removeIf(Predicate predicate0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        return this.z.retainAll(collection0);
    }

    @Override
    public final int size() {
        return this.z.size();
    }

    @Override
    public final Object[] toArray() {
        return Pr.C(this);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        return Pr.D(this, arr_object);
    }
}

