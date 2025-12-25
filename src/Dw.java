import java.util.Iterator;
import java.util.Map.Entry;

public final class Dw implements Cm, Iterator {
    public final Iterator A;
    public final int z;

    public Dw(Aw aw0) {
        this.z = 0;
        super();
        kJ[] arr_kJ = new kJ[8];
        for(int v = 0; v < 8; ++v) {
            arr_kJ[v] = new mJ(this);
        }
        this.A = new Bw(aw0, arr_kJ);
    }

    public Dw(jK jK0) {
        this.z = 1;
        super();
        this.A = jK0.I.iterator();
    }

    @Override
    public final boolean hasNext() {
        return this.z == 0 ? ((Bw)this.A).B : this.A.hasNext();
    }

    @Override
    public final Object next() {
        return this.z != 0 ? this.A.next() : ((Map.Entry)((Bw)this.A).next());
    }

    @Override
    public final void remove() {
        if(this.z != 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        ((Bw)this.A).remove();
    }
}

