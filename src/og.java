import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class Og implements Cm, Serializable, Set {
    public static final Og z;

    static {
        Og.z = new Og();  // initializer: Ljava/lang/Object;-><init>()V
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
        return false;
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        return collection0.isEmpty();
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Set && ((Set)object0).isEmpty();
    }

    @Override
    public final int hashCode() {
        return 0;
    }

    @Override
    public final boolean isEmpty() {
        return true;
    }

    @Override
    public final Iterator iterator() {
        return Ig.z;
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
        return 0;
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
        return "[]";
    }
}

