import java.util.NoSuchElementException;

public final class Pw extends i0 {
    public final Object[] B;
    public final iJ C;

    public Pw(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
        super(v, v1);
        this.B = arr_object1;
        int v3 = v1 - 1 & 0xFFFFFFE0;
        if(v > v3) {
            v = v3;
        }
        this.C = new iJ(arr_object, v, v3, v2);
    }

    @Override
    public final Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        iJ iJ0 = this.C;
        if(iJ0.hasNext()) {
            ++this.z;
            return iJ0.next();
        }
        int v = this.z;
        this.z = v + 1;
        return this.B[v - iJ0.A];
    }

    @Override
    public final Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        int v = this.z;
        iJ iJ0 = this.C;
        int v1 = iJ0.A;
        if(v > v1) {
            this.z = v - 1;
            return this.B[v - 1 - v1];
        }
        this.z = v - 1;
        return iJ0.previous();
    }
}

