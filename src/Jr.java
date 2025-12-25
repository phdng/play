import java.util.Map.Entry;

public class Jr implements Cm, Map.Entry {
    public final Object A;
    public final Object z;

    public Jr(Object object0, Object object1) {
        this.z = object0;
        this.A = object1;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        Map.Entry map$Entry0 = object0 instanceof Map.Entry ? ((Map.Entry)object0) : null;
        return map$Entry0 != null && Jk.j(map$Entry0.getKey(), this.z) && Jk.j(map$Entry0.getValue(), this.getValue());
    }

    @Override
    public final Object getKey() {
        return this.z;
    }

    @Override
    public Object getValue() {
        return this.A;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.z == null ? 0 : this.z.hashCode();
        Object object0 = this.getValue();
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v ^ v1;
    }

    @Override
    public Object setValue(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final String toString() {
        return this.z + '=' + this.getValue();
    }
}

