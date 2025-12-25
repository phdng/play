import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class Ap extends k0 implements Serializable, RandomAccess {
    public final int A;
    public int B;
    public final Ap C;
    public final Bp D;
    public Object[] z;

    public Ap(Object[] arr_object, int v, int v1, Ap ap0, Bp bp0) {
        this.z = arr_object;
        this.A = v;
        this.B = v1;
        this.C = ap0;
        this.D = bp0;
        this.modCount = bp0.modCount;
    }

    @Override  // k0
    public final int a() {
        this.h();
        return this.B;
    }

    @Override
    public final void add(int v, Object object0) {
        this.i();
        this.h();
        int v1 = this.B;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        this.g(this.A + v, object0);
    }

    @Override
    public final boolean add(Object object0) {
        this.i();
        this.h();
        this.g(this.A + this.B, object0);
        return true;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        this.i();
        this.h();
        int v1 = this.B;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        int v2 = collection0.size();
        this.f(this.A + v, collection0, v2);
        return v2 > 0;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        this.i();
        this.h();
        int v = collection0.size();
        this.f(this.A + this.B, collection0, v);
        return v > 0;
    }

    @Override  // k0
    public final Object c(int v) {
        this.i();
        this.h();
        int v1 = this.B;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.j(this.A + v);
    }

    @Override
    public final void clear() {
        this.i();
        this.h();
        this.k(this.A, this.B);
    }

    @Override
    public final boolean equals(Object object0) {
        this.h();
        return object0 == this || object0 instanceof List && Jk.h(this.z, this.A, this.B, ((List)object0));
    }

    public final void f(int v, Collection collection0, int v1) {
        ++this.modCount;
        Bp bp0 = this.D;
        Ap ap0 = this.C;
        if(ap0 == null) {
            bp0.f(v, collection0, v1);
        }
        else {
            ap0.f(v, collection0, v1);
        }
        this.z = bp0.z;
        this.B += v1;
    }

    public final void g(int v, Object object0) {
        ++this.modCount;
        Bp bp0 = this.D;
        Ap ap0 = this.C;
        if(ap0 == null) {
            bp0.g(v, object0);
        }
        else {
            ap0.g(v, object0);
        }
        this.z = bp0.z;
        ++this.B;
    }

    @Override
    public final Object get(int v) {
        this.h();
        int v1 = this.B;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.z[this.A + v];
    }

    public final void h() {
        if(this.D.modCount != this.modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public final int hashCode() {
        this.h();
        Object[] arr_object = this.z;
        int v = this.B;
        int v1 = 1;
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = arr_object[this.A + v2];
            v1 = v1 * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v1;
    }

    public final void i() {
        if(this.D.B) {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public final int indexOf(Object object0) {
        this.h();
        for(int v = 0; v < this.B; ++v) {
            if(Jk.j(this.z[this.A + v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public final boolean isEmpty() {
        this.h();
        return this.B == 0;
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator(0);
    }

    public final Object j(int v) {
        ++this.modCount;
        Object object0 = this.C == null ? this.D.j(v) : this.C.j(v);
        --this.B;
        return object0;
    }

    public final void k(int v, int v1) {
        if(v1 > 0) {
            ++this.modCount;
        }
        Ap ap0 = this.C;
        if(ap0 == null) {
            this.D.k(v, v1);
        }
        else {
            ap0.k(v, v1);
        }
        this.B -= v1;
    }

    public final int l(int v, int v1, Collection collection0, boolean z) {
        int v2 = this.C == null ? this.D.l(v, v1, collection0, z) : this.C.l(v, v1, collection0, z);
        if(v2 > 0) {
            ++this.modCount;
        }
        this.B -= v2;
        return v2;
    }

    @Override
    public final int lastIndexOf(Object object0) {
        this.h();
        for(int v = this.B - 1; v >= 0; --v) {
            if(Jk.j(this.z[this.A + v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public final ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override
    public final ListIterator listIterator(int v) {
        this.h();
        int v1 = this.B;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return new Zj(this, v);
    }

    @Override
    public final boolean remove(Object object0) {
        this.i();
        this.h();
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.c(v);
        }
        return v >= 0;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        this.i();
        this.h();
        return this.l(this.A, this.B, collection0, false) > 0;
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        this.i();
        this.h();
        return this.l(this.A, this.B, collection0, true) > 0;
    }

    @Override
    public final Object set(int v, Object object0) {
        this.i();
        this.h();
        int v1 = this.B;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        Object[] arr_object = this.z;
        Object object1 = arr_object[this.A + v];
        arr_object[this.A + v] = object0;
        return object1;
    }

    @Override
    public final List subList(int v, int v1) {
        Lm.A(v, v1, this.B);
        return new Ap(this.z, this.A + v, v1 - v, this, this.D);
    }

    @Override
    public final Object[] toArray() {
        this.h();
        return p5.d0(this.z, this.A, this.B + this.A);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        this.h();
        int v = this.B;
        int v1 = this.A;
        if(arr_object.length < v) {
            return Arrays.copyOfRange(this.z, v1, v + v1, arr_object.getClass());
        }
        p5.a0(this.z, arr_object, 0, v1, v + v1);
        int v2 = this.B;
        if(v2 < arr_object.length) {
            arr_object[v2] = null;
        }
        return arr_object;
    }

    @Override
    public final String toString() {
        this.h();
        return Jk.i(this.z, this.A, this.B, this);
    }
}

