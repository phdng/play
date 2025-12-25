import java.math.BigInteger;

public final class Lx implements Eh {
    public final BigInteger a;

    public Lx(BigInteger bigInteger0) {
        this.a = bigInteger0;
    }

    @Override  // Eh
    public final BigInteger a() {
        return this.a;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Lx ? this.a.equals(((Lx)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

