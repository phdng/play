import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

public final class Pn extends y {
    public byte[] B;

    @Override  // y
    public final z A() {
        return ((y)this.q()).A();
    }

    public final void B() {
        synchronized(this) {
            if(this.B != null) {
                l l0 = new l(this.B, 0);
                try {
                    h h0 = l0.g();
                    l0.close();
                    this.z = h0.d();
                    this.B = null;
                }
                catch(IOException iOException0) {
                    throw new u("malformed ASN.1: " + iOException0, iOException0, 0);
                }
            }
        }
    }

    @Override  // y
    public final int hashCode() {
        this.B();
        return super.hashCode();
    }

    @Override  // y
    public final Iterator iterator() {
        this.B();
        return super.iterator();
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        byte[] arr_b;
        synchronized(this) {
            arr_b = this.B;
        }
        if(arr_b != null) {
            r10.D(0x30, z, arr_b);
            return;
        }
        super.q().j(r10, z);
    }

    @Override  // v
    public final int m(boolean z) {
        byte[] arr_b;
        synchronized(this) {
            arr_b = this.B;
        }
        return arr_b == null ? super.q().m(z) : r1.q(arr_b.length, z);
    }

    @Override  // y
    public final v p() {
        this.B();
        return super.p();
    }

    @Override  // y
    public final v q() {
        this.B();
        return super.q();
    }

    @Override  // y
    public final int size() {
        this.B();
        return this.z.length;
    }

    @Override  // y
    public final g v(int v) {
        this.B();
        return this.z[v];
    }

    @Override  // y
    public final Enumeration w() {
        byte[] arr_b;
        synchronized(this) {
            arr_b = this.B;
        }
        if(arr_b != null) {
            Enumeration enumeration0 = new Nn();  // initializer: Ljava/lang/Object;-><init>()V
            enumeration0.a = new l(arr_b, 0);
            enumeration0.b = ((Nn)enumeration0).a();
            return enumeration0;
        }
        return new x(this);
    }

    @Override  // y
    public final c x() {
        return ((y)this.q()).x();
    }

    @Override  // y
    public final Wc y() {
        return ((y)this.q()).y();
    }

    @Override  // y
    public final s z() {
        return ((y)this.q()).z();
    }
}

