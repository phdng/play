import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public final class Ip implements Cm, Collection {
    public final int A;
    public final List z;

    public Ip(List list0) {
        this.z = list0;
        this.A = list0.size();
    }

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
    public final boolean contains(Object object0) {
        return object0 instanceof Hp ? this.z.contains(((Hp)object0)) : false;
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        return this.z.containsAll(collection0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Ip ? Jk.j(this.z, ((Ip)object0).z) : false;
    }

    @Override
    public final int hashCode() {
        return this.z.hashCode();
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
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean removeIf(Predicate predicate0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.A;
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
        return "LocaleList(localeList=" + this.z + ')';
    }
}

