import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class Gn implements Vr {
    public final int a;
    public final Vr b;
    public final Kn c;
    public final int d;
    public final Vr e;

    public Gn(Vr vr0, Kn kn0, int v, Vr vr1, int v1) {
        this.a = v1;
        this.c = kn0;
        this.d = v;
        this.e = vr1;
        this.b = vr0;
        super();
    }

    @Override  // Vr
    public final int a() {
        return this.b.a();
    }

    @Override  // Vr
    public final int b() {
        return this.b.b();
    }

    @Override  // Vr
    public final Map c() {
        return this.b.c();
    }

    @Override  // Vr
    public final void d() {
        boolean z;
        if(this.a != 0) {
            this.c.C = this.d;
            this.e.d();
            this.c.d(this.c.C);
            return;
        }
        Kn kn0 = this.c;
        kn0.D = this.d;
        this.e.d();
        Iterator iterator0 = kn0.K.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = ((Map.Entry)object0).getKey();
            GF gF0 = (GF)((Map.Entry)object0).getValue();
            int v = kn0.L.i(object1);
            if(v < 0 || v >= kn0.D) {
                gF0.a();
                z = true;
            }
            else {
                z = false;
            }
            if(z) {
                iterator0.remove();
            }
        }
    }
}

