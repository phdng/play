import java.math.BigInteger;
import java.util.Enumeration;

public final class By extends o {
    public BigInteger A;
    public BigInteger z;

    @Override  // g
    public final v d() {
        h h0 = new h(2);
        h0.a(new m(this.z));
        h0.a(new m(this.A));
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static By i(Object object0) {
        if(object0 instanceof By) {
            return (By)object0;
        }
        if(object0 != null) {
            y y0 = y.u(object0);
            By by0 = new By();  // initializer: Ljava/lang/Object;-><init>()V
            if(y0.size() != 2) {
                throw new IllegalArgumentException("Bad sequence size: " + y0.size());
            }
            Enumeration enumeration0 = y0.w();
            m m0 = m.r(enumeration0.nextElement());
            m0.getClass();
            by0.z = new BigInteger(1, m0.z);
            m m1 = m.r(enumeration0.nextElement());
            m1.getClass();
            by0.A = new BigInteger(1, m1.z);
            return by0;
        }
        return null;
    }
}

