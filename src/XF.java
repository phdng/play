import java.math.BigInteger;
import java.security.SecureRandom;

public abstract class Xf {
    public final Eh a;
    public qJ b;
    public qJ c;
    public int d;

    public Xf(Eh eh0) {
        this.d = 0;
        this.a = eh0;
    }

    public ag a(BigInteger bigInteger0, BigInteger bigInteger1) {
        return this.b(this.d(bigInteger0), this.d(bigInteger1));
    }

    public abstract ag b(qJ arg1, qJ arg2);

    // Deobfuscation rating: LOW(30)
    public final boolean c(Xf xf0) {
        return this == xf0 || xf0 != null && this.a.equals(xf0.a) && this.b.r0().equals(xf0.b.r0()) && this.c.r0().equals(xf0.c.r0());
    }

    public abstract qJ d(BigInteger arg1);

    public abstract ag e();

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof Xf && this.c(((Xf)object0));
    }

    public ag f(ag ag0) {
        if(this == ag0.a) {
            return ag0;
        }
        if(ag0.c()) {
            return this.e();
        }
        ag ag1 = ag0.d();
        return this.a(ag1.b.r0(), ag1.a().r0());
    }

    public abstract qJ g(SecureRandom arg1);

    @Override
    public final int hashCode() {
        int v = Integer.rotateLeft(this.b.r0().hashCode(), 8);
        int v1 = Integer.rotateLeft(this.c.r0().hashCode(), 16);
        return this.a.hashCode() ^ v ^ v1;
    }
}

