import java.nio.charset.Charset;

public abstract class Q8 {
    public static final Charset a;

    static {
        Q8.a = Charset.forName("UTF-8");
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
    }
}

