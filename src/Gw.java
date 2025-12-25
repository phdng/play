import java.util.Iterator;
import java.util.Map.Entry;

public final class Gw extends v0 implements Uk {
    public final yw A;
    public final int z;

    public Gw(yw yw0, int v) {
        this.z = v;
        this.A = yw0;
        super();
    }

    @Override  // N
    public final int a() {
        if(this.z != 0) {
            this.A.getClass();
            return this.A.A;
        }
        this.A.getClass();
        return this.A.A;
    }

    @Override  // N
    public final boolean contains(Object object0) {
        if(this.z != 0) {
            return this.A.containsKey(object0);
        }
        if(object0 instanceof Map.Entry && ((Map.Entry)object0) != null) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = this.A.get(object1);
            return object2 == null ? ((Map.Entry)object0).getValue() == null && this.A.containsKey(((Map.Entry)object0).getKey()) : object2.equals(((Map.Entry)object0).getValue());
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        if(this.z != 0) {
            yw yw0 = this.A;
            kJ[] arr_kJ = new kJ[8];
            for(int v = 0; v < 8; ++v) {
                arr_kJ[v] = new lJ(1);
            }
            return new Hw(yw0.z, arr_kJ);  // initializer: Lzw;-><init>(LjJ;[LkJ;)V
        }
        yw yw1 = this.A;
        kJ[] arr_kJ1 = new kJ[8];
        for(int v1 = 0; v1 < 8; ++v1) {
            arr_kJ1[v1] = new lJ(0);
        }
        return new Hw(yw1.z, arr_kJ1);  // initializer: Lzw;-><init>(LjJ;[LkJ;)V
    }
}

