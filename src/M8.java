import java.util.Iterator;

public abstract class M8 implements Cm, Iterable {
    public final char A;
    public final int B;
    public final char z;

    public M8(char c, char c1) {
        this.z = c;
        this.A = (char)pl.x(c, c1, 1);
        this.B = 1;
    }

    @Override
    public final Iterator iterator() {
        return new N8(this.z, this.A, this.B);
    }
}

