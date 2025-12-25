import java.io.Serializable;

public final class Jv implements Serializable {
    public final Object A;
    public final Object z;

    public Jv(Object object0, Object object1) {
        this.z = object0;
        this.A = object1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Jv)) {
            return false;
        }
        return Jk.j(this.z, ((Jv)object0).z) ? Jk.j(this.A, ((Jv)object0).A) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.z == null ? 0 : this.z.hashCode();
        Object object0 = this.A;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "(" + this.z + ", " + this.A + ')';
    }
}

