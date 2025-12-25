import java.io.IOException;
import java.io.OutputStream;

public abstract class v extends o {
    @Override  // g
    public final v d() {
        return this;
    }

    // Deobfuscation rating: LOW(30)
    @Override  // o
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof g && this.i(((g)object0).d());
    }

    @Override  // o
    public abstract int hashCode();

    public abstract boolean i(v arg1);

    public abstract void j(r1 arg1, boolean arg2);

    public abstract boolean k();

    public final void l(OutputStream outputStream0) {
        new ed(1, outputStream0).H(this);  // initializer: Lr1;-><init>(ILjava/lang/Object;)V
    }

    public abstract int m(boolean arg1);

    public final boolean n(v v0) {
        return this == v0 || this.i(v0);
    }

    public static v o(byte[] arr_b) {
        l l0 = new l(arr_b);
        try {
            v v0 = l0.e();
            if(l0.available() != 0) {
                throw new IOException("Extra data detected in stream");
            }
            return v0;
        }
        catch(ClassCastException unused_ex) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public v p() {
        return this;
    }

    public v q() {
        return this;
    }
}

