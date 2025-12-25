import java.util.Iterator;
import java.util.NoSuchElementException;

public final class Kl implements Cm, Iterator {
    public final int A;
    public boolean B;
    public int C;
    public final int z;

    public Kl(int v, int v1, int v2) {
        this.z = v2;
        this.A = v1;
        boolean z = false;
        if(v2 <= 0) {
            if(v >= v1) {
                z = true;
            }
        }
        else if(v <= v1) {
            z = true;
        }
        this.B = z;
        if(!z) {
            v = v1;
        }
        this.C = v;
    }

    public final int a() {
        int v = this.C;
        if(v == this.A) {
            if(!this.B) {
                throw new NoSuchElementException();
            }
            this.B = false;
            return v;
        }
        this.C = this.z + v;
        return v;
    }

    @Override
    public final boolean hasNext() {
        return this.B;
    }

    @Override
    public final Object next() {
        return this.a();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

