import java.math.BigInteger;

public abstract class Mx {
    public static final BigInteger a;
    public static final BigInteger b;

    static {
        Mx.a = BigInteger.valueOf(1L);
        Mx.b = BigInteger.valueOf(2L);
        BigInteger.valueOf(3L);
    }

    public static void a(BigInteger bigInteger0) {
        if(bigInteger0.signum() < 1 || bigInteger0.bitLength() < 2) {
            throw new IllegalArgumentException("\'candidate\' must be non-null and >= 2");
        }
    }
}

