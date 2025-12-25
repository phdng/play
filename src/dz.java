import java.io.Serializable;

public final class Dz implements Serializable {
    public final Throwable z;

    public Dz(Throwable throwable0) {
        this.z = throwable0;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Dz && Jk.j(this.z, ((Dz)object0).z);
    }

    @Override
    public final int hashCode() {
        return this.z.hashCode();
    }

    @Override
    public final String toString() {
        return "Failure(" + this.z + ')';
    }
}

