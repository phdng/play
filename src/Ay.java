import java.math.BigInteger;
import java.util.Enumeration;

public final class Ay extends o {
    public BigInteger A;
    public BigInteger B;
    public BigInteger C;
    public BigInteger D;
    public BigInteger E;
    public BigInteger F;
    public BigInteger G;
    public BigInteger H;
    public y I;
    public BigInteger z;

    @Override  // g
    public final v d() {
        h h0 = new h(10);
        h0.a(new m(this.z));
        h0.a(new m(this.A));
        h0.a(new m(this.B));
        h0.a(new m(this.C));
        h0.a(new m(this.D));
        h0.a(new m(this.E));
        h0.a(new m(this.F));
        h0.a(new m(this.G));
        h0.a(new m(this.H));
        y y0 = this.I;
        if(y0 != null) {
            h0.a(y0);
        }
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static Ay i(y y0) {
        y y1 = y.u(y0);
        Ay ay0 = new Ay();  // initializer: Ljava/lang/Object;-><init>()V
        ay0.I = null;
        Enumeration enumeration0 = y1.w();
        m m0 = (m)enumeration0.nextElement();
        int v = m0.v();
        if(v < 0 || v > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        ay0.z = m0.s();
        ay0.A = ((m)enumeration0.nextElement()).s();
        ay0.B = ((m)enumeration0.nextElement()).s();
        ay0.C = ((m)enumeration0.nextElement()).s();
        ay0.D = ((m)enumeration0.nextElement()).s();
        ay0.E = ((m)enumeration0.nextElement()).s();
        ay0.F = ((m)enumeration0.nextElement()).s();
        ay0.G = ((m)enumeration0.nextElement()).s();
        ay0.H = ((m)enumeration0.nextElement()).s();
        if(enumeration0.hasMoreElements()) {
            ay0.I = (y)enumeration0.nextElement();
        }
        return ay0;
    }
}

