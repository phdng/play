import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public final class Cw extends AbstractSet implements Gm, Set {
    public final Aw A;
    public final int z;

    public Cw(int v, Aw aw0) {
        this.z = v;
        super();
        this.A = aw0;
    }

    @Override
    public final boolean add(Object object0) {
        if(this.z != 0) {
            throw new UnsupportedOperationException();
        }
        Map.Entry map$Entry0 = (Map.Entry)object0;
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        if(this.z != 0) {
            this.A.clear();
            return;
        }
        this.A.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        if(this.z != 0) {
            return this.A.containsKey(object0);
        }
        if(object0 instanceof Map.Entry && (((Map.Entry)object0) == null ? null : ((Map.Entry)object0)) != null) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = this.A.get(object1);
            return object2 == null ? ((Map.Entry)object0).getValue() == null && this.A.containsKey(((Map.Entry)object0).getKey()) : object2.equals(((Map.Entry)object0).getValue());
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        if(this.z != 0) {
            kJ[] arr_kJ = new kJ[8];
            for(int v = 0; v < 8; ++v) {
                arr_kJ[v] = new lJ(1);
            }
            return new Ew(this.A, arr_kJ);  // initializer: LBw;-><init>(LAw;[LkJ;)V
        }
        return new Dw(this.A);
    }

    @Override
    public final boolean remove(Object object0) {
        if(this.z != 0) {
            Aw aw0 = this.A;
            if(aw0.containsKey(object0)) {
                aw0.remove(object0);
                return true;
            }
            return false;
        }
        if(object0 instanceof Map.Entry && (((Map.Entry)object0) == null ? null : ((Map.Entry)object0)) != null) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = ((Map.Entry)object0).getValue();
            return this.A.remove(object1, object2);
        }
        return false;
    }

    @Override
    public final int size() {
        if(this.z != 0) {
            this.A.getClass();
            return this.A.E;
        }
        this.A.getClass();
        return this.A.E;
    }
}

