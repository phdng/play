import androidx.compose.foundation.layout.c;

public final class Ha implements dj {
    public final Hr A;
    public final int z;

    public Ha(Hr hr0, int v) {
        this.z = v;
        this.A = hr0;
        super();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        if(this.z != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return PJ.a;
            }
            long v = ((Q9)((cb)object0).k(R9.a)).n;
            Ca ca0 = CM.j(((cb)object0), -635061461, new Ha(this.A, 0));
            TF.a(c.b, null, v, 0L, 0.0f, 0.0f, null, ca0, ((cb)object0), 0xC00006, 0x7A);
            return PJ.a;
        }
        if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
            ((cb)object0).Q();
            return PJ.a;
        }
        Fr.j(this.A, ((cb)object0), 8);
        return PJ.a;
    }
}

