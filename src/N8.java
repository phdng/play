import java.util.Iterator;
import java.util.NoSuchElementException;

public final class N8 implements Cm, Iterator {
    public final int A;
    public boolean B;
    public int C;
    public final int z;

    public N8(char c, char c1, int v) {
        this.z = v;
        this.A = c1;
        boolean z = false;
        if(v <= 0) {
            if(Jk.n(c, c1) >= 0) {
                z = true;
            }
        }
        else if(Jk.n(c, c1) <= 0) {
            z = true;
        }
        this.B = z;
        if(!z) {
            c = c1;
        }
        this.C = c;
    }

    @Override
    public final boolean hasNext() {
        return this.B;
    }

    @Override
    public final Object next() {
        int v = this.C;
        if(v == this.A) {
            if(!this.B) {
                throw new NoSuchElementException();
            }
            this.B = false;
            return Character.valueOf(((char)v));
        }
        this.C = this.z + v;
        return Character.valueOf(((char)v));
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

