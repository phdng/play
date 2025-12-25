import java.util.Map;

public final class Oo extends bn implements bj {
    public final int A;
    public final HA B;

    public Oo(HA hA0, int v) {
        this.A = v;
        this.B = hA0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            return new Po(this.B, ((Map)object0));
        }
        return this.B == null ? true : Boolean.valueOf(this.B.d(object0));
    }
}

