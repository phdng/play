import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class zw implements Cm, Iterator {
    public int A;
    public boolean B;
    public final kJ[] z;

    public zw(jJ jJ0, kJ[] arr_kJ) {
        this.z = arr_kJ;
        this.B = true;
        arr_kJ[0].a(jJ0.d, Integer.bitCount(jJ0.a) * 2, 0);
        this.A = 0;
        this.a();
    }

    public final void a() {
        int v = this.A;
        kJ[] arr_kJ = this.z;
        kJ kJ0 = arr_kJ[v];
        if(kJ0.B < kJ0.A) {
            return;
        }
        while(-1 < v) {
            int v1 = this.c(v);
            if(v1 == -1) {
                kJ kJ1 = arr_kJ[v];
                int v2 = kJ1.B;
                if(v2 < kJ1.z.length) {
                    kJ1.B = v2 + 1;
                    v1 = this.c(v);
                }
            }
            if(v1 != -1) {
                this.A = v1;
                return;
            }
            if(v > 0) {
                kJ kJ2 = arr_kJ[v - 1];
                ++kJ2.B;
            }
            arr_kJ[v].a(jJ.e.d, 0, 0);
            --v;
        }
        this.B = false;
    }

    public final int c(int v) {
        kJ[] arr_kJ = this.z;
        kJ kJ0 = arr_kJ[v];
        int v1 = kJ0.B;
        if(v1 < kJ0.A) {
            return v;
        }
        Object[] arr_object = kJ0.z;
        if(v1 < arr_object.length) {
            jJ jJ0 = (jJ)arr_object[v1];
            if(v == 6) {
                arr_kJ[7].a(jJ0.d, jJ0.d.length, 0);
                return this.c(7);
            }
            arr_kJ[v + 1].a(jJ0.d, Integer.bitCount(jJ0.a) * 2, 0);
            return this.c(v + 1);
        }
        return -1;
    }

    @Override
    public final boolean hasNext() {
        return this.B;
    }

    @Override
    public Object next() {
        if(!this.B) {
            throw new NoSuchElementException();
        }
        Object object0 = this.z[this.A].next();
        this.a();
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

