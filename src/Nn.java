import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

public final class Nn implements Enumeration {
    public l a;
    public v b;

    public final v a() {
        try {
            return this.a.e();
        }
        catch(IOException iOException0) {
            throw new u("malformed ASN.1: " + iOException0, iOException0, 0);
        }
    }

    @Override
    public final boolean hasMoreElements() {
        return this.b != null;
    }

    @Override
    public final Object nextElement() {
        v v0 = this.b;
        if(v0 == null) {
            throw new NoSuchElementException();
        }
        this.b = this.a();
        return v0;
    }
}

