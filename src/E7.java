import java.security.GeneralSecurityException;

public final class E7 extends Exception {
    public Exception A;
    public final int z;

    public E7(String s) {
        this.z = 1;
        super(s);
    }

    public E7(String s, Exception exception0) {
        this.z = 0;
        super(s);
        this.A = exception0;
    }

    @Override
    public final Throwable getCause() {
        return this.z != 0 ? ((GeneralSecurityException)this.A) : this.A;
    }
}

