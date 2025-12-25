import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

public class Bw extends zw {
    public final Aw C;
    public Object D;
    public boolean E;
    public int F;

    public Bw(Aw aw0, kJ[] arr_kJ) {
        super(aw0.B, arr_kJ);
        this.C = aw0;
        this.F = aw0.D;
    }

    public final void e(int v, jJ jJ0, Object object0, int v1) {
        kJ[] arr_kJ = this.z;
        if(v1 * 5 > 30) {
            arr_kJ[v1].a(jJ0.d, jJ0.d.length, 0);
            while(true) {
                kJ kJ0 = arr_kJ[v1];
                if(Jk.j(kJ0.z[kJ0.B], object0)) {
                    break;
                }
                kJ kJ1 = arr_kJ[v1];
                kJ1.B += 2;
            }
            this.A = v1;
            return;
        }
        int v2 = v >> v1 * 5 & 0x1F;
        if(jJ0.h(1 << v2)) {
            arr_kJ[v1].a(jJ0.d, Integer.bitCount(jJ0.a) * 2, jJ0.f(1 << v2));
            this.A = v1;
            return;
        }
        int v3 = jJ0.t(1 << v2);
        jJ jJ1 = jJ0.s(v3);
        arr_kJ[v1].a(jJ0.d, Integer.bitCount(jJ0.a) * 2, v3);
        this.e(v, jJ1, object0, v1 + 1);
    }

    @Override  // zw
    public final Object next() {
        if(this.C.D != this.F) {
            throw new ConcurrentModificationException();
        }
        if(!this.B) {
            throw new NoSuchElementException();
        }
        kJ kJ0 = this.z[this.A];
        this.D = kJ0.z[kJ0.B];
        this.E = true;
        return super.next();
    }

    @Override  // zw
    public final void remove() {
        if(!this.E) {
            throw new IllegalStateException();
        }
        Aw aw0 = this.C;
        if(this.B) {
            kJ kJ0 = this.z[this.A];
            Object object0 = kJ0.z[kJ0.B];
            Object object1 = this.D;
            qJ.n(aw0).remove(object1);
            this.e((object0 == null ? 0 : object0.hashCode()), aw0.B, object0, 0);
        }
        else {
            Object object2 = this.D;
            qJ.n(aw0).remove(object2);
        }
        this.D = null;
        this.E = false;
        this.F = aw0.D;
    }
}

