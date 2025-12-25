import java.util.Iterator;
import java.util.NoSuchElementException;

public final class Ah implements Cm, Iterator {
    public int A;
    public Object B;
    public final Bh C;
    public final Iterator z;

    public Ah(Bh bh0) {
        this.C = bh0;
        this.z = new UI(((Bh)bh0.b));
        this.A = -1;
    }

    public final void a() {
        while(true) {
            Iterator iterator0 = this.z;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            if(!((Boolean)((n8)this.C.c).n(object0)).booleanValue()) {
                this.B = object0;
                this.A = 1;
                return;
            }
        }
        this.A = 0;
    }

    @Override
    public final boolean hasNext() {
        if(this.A == -1) {
            this.a();
        }
        return this.A == 1;
    }

    @Override
    public final Object next() {
        if(this.A == -1) {
            this.a();
        }
        if(this.A == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = this.B;
        this.B = null;
        this.A = -1;
        return object0;
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

