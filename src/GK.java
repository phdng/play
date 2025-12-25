import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class Gk implements Cm, Set {
    public Object[] A;
    public int z;

    public Gk() {
        this.A = new Object[16];
    }

    public final void a(Collection collection0) {
        Object object1;
        int v6;
        if(collection0.isEmpty()) {
            return;
        }
        if(!(collection0 instanceof Gk)) {
            for(Object object0: collection0) {
                this.add(object0);
            }
            return;
        }
        Object[] arr_object = this.A;
        Object[] arr_object1 = ((Gk)collection0).A;
        int v = this.z;
        int v1 = ((Gk)collection0).z;
        int v2 = v + v1;
        boolean z = arr_object.length < v2;
        if(!z && (v == 0 || System.identityHashCode(arr_object[v - 1]) < System.identityHashCode(arr_object1[0]))) {
            p5.a0(arr_object1, arr_object, v, 0, v1);
            this.z += v1;
            return;
        }
        Object[] arr_object2 = z ? new Object[(v <= v1 ? v1 * 2 : v * 2)] : arr_object;
        int v3 = v - 1;
        int v4 = v1 - 1;
        int v5 = v2 - 1;
    label_23:
        while(v3 >= 0 || v4 >= 0) {
            if(v3 < 0) {
                v6 = v4 - 1;
                object1 = arr_object1[v4];
            }
            else if(v4 < 0) {
                v6 = v4;
                object1 = arr_object[v3];
                --v3;
            }
            else {
                Object object2 = arr_object[v3];
                Object object3 = arr_object1[v4];
                int v7 = System.identityHashCode(object2);
                int v8 = System.identityHashCode(object3);
                if(v7 > v8) {
                    --v3;
                    v6 = v4;
                    object1 = object2;
                }
                else {
                    if(v7 >= v8) {
                        if(object2 == object3) {
                            --v3;
                            v6 = v4 - 1;
                            object1 = object2;
                            goto label_59;
                        }
                        else {
                            int v9 = v3 - 1;
                            while(v9 >= 0) {
                                Object object4 = arr_object[v9];
                                if(System.identityHashCode(object4) != v8) {
                                    break;
                                }
                                if(object3 == object4) {
                                    --v4;
                                    continue label_23;
                                }
                                --v9;
                            }
                        }
                    }
                    v6 = v4 - 1;
                    object1 = object3;
                }
            }
        label_59:
            arr_object2[v5] = object1;
            v4 = v6;
            --v5;
        }
        if(v5 >= 0) {
            p5.a0(arr_object2, arr_object2, 0, v5 + 1, v2);
        }
        int v10 = v2 - (v5 + 1);
        Arrays.fill(arr_object2, v10, v2, null);
        this.A = arr_object2;
        this.z = v10;
    }

    @Override
    public final boolean add(Object object0) {
        int v1;
        int v = this.z;
        Object[] arr_object = this.A;
        if(v > 0) {
            v1 = this.c(object0);
            if(v1 >= 0) {
                return false;
            }
        }
        else {
            v1 = -1;
        }
        if(v == arr_object.length) {
            Object[] arr_object1 = new Object[arr_object.length * 2];
            p5.a0(arr_object, arr_object1, -v1, -(v1 + 1), v);
            p5.c0(arr_object, arr_object1, 0, -(v1 + 1), 6);
            this.A = arr_object1;
        }
        else {
            p5.a0(arr_object, arr_object, -v1, -(v1 + 1), v);
        }
        this.A[-(v1 + 1)] = object0;
        ++this.z;
        return true;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int c(Object object0) {
        int v = this.z - 1;
        int v1 = System.identityHashCode(object0);
        Object[] arr_object = this.A;
        int v2 = 0;
        while(v2 <= v) {
            int v3 = v2 + v >>> 1;
            Object object1 = arr_object[v3];
            int v4 = System.identityHashCode(object1);
            if(v4 < v1) {
                v2 = v3 + 1;
                continue;
            }
            if(v4 > v1) {
                v = v3 - 1;
                continue;
            }
            if(object1 == object0) {
                return v3;
            }
            Object[] arr_object1 = this.A;
            int v5 = this.z;
            int v6;
            for(v6 = v3 - 1; -1 < v6; --v6) {
                Object object2 = arr_object1[v6];
                if(object2 == object0) {
                    return v6;
                }
                if(System.identityHashCode(object2) != v1) {
                    break;
                }
            }
            v6 = v3 + 1;
            while(v6 < v5) {
                Object object3 = arr_object1[v6];
                if(object3 != object0) {
                    if(System.identityHashCode(object3) != v1) {
                        return -(v6 + 1);
                    }
                    ++v6;
                    continue;
                }
                return v6;
            }
            return -(v5 + 1);
        }
        return -(v2 + 1);
    }

    @Override
    public final void clear() {
        Arrays.fill(this.A, 0, this.A.length, null);
        this.z = 0;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 == null ? false : this.c(object0) >= 0;
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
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

    public final boolean e() {
        return this.z > 0;
    }

    @Override
    public final boolean isEmpty() {
        return this.z == 0;
    }

    @Override
    public final Iterator iterator() {
        return new e0(2, this);
    }

    @Override
    public final boolean remove(Object object0) {
        if(object0 == null) {
            return false;
        }
        int v = this.c(object0);
        Object[] arr_object = this.A;
        int v1 = this.z;
        if(v >= 0) {
            if(v < v1 - 1) {
                p5.a0(arr_object, arr_object, v, v + 1, v1);
            }
            arr_object[v1 - 1] = null;
            --this.z;
            return true;
        }
        return false;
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
        return this.z;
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
        return F9.T(this, null, "[", "]", ni.E, 25);
    }
}

