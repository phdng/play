import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public final class Fw extends AbstractCollection implements Dm, Collection {
    public final Aw z;

    public Fw(Aw aw0) {
        this.z = aw0;
    }

    @Override
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        this.z.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return this.z.containsValue(object0);
    }

    @Override
    public final Iterator iterator() {
        kJ[] arr_kJ = new kJ[8];
        for(int v = 0; v < 8; ++v) {
            arr_kJ[v] = new lJ(2);
        }
        return new Ew(this.z, arr_kJ);  // initializer: LBw;-><init>(LAw;[LkJ;)V
    }

    @Override
    public final int size() {
        this.z.getClass();
        return this.z.E;
    }
}

