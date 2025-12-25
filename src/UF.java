import java.math.BigInteger;
import java.security.SecureRandom;

public abstract class Uf extends Xf {
    @Override  // Xf
    public final qJ g(SecureRandom secureRandom0) {
        BigInteger bigInteger2;
        BigInteger bigInteger1;
        BigInteger bigInteger0 = this.a.a();
        do {
            bigInteger1 = p6.a(bigInteger0.bitLength(), secureRandom0);
        }
        while(bigInteger1.signum() <= 0 || bigInteger1.compareTo(bigInteger0) >= 0);
        qJ qJ0 = this.d(bigInteger1);
        do {
            bigInteger2 = p6.a(bigInteger0.bitLength(), secureRandom0);
        }
        while(bigInteger2.signum() <= 0 || bigInteger2.compareTo(bigInteger0) >= 0);
        return qJ0.Q(this.d(bigInteger2));
    }
}

