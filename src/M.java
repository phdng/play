import java.util.Map.Entry;

public final class M implements bj {
    public final Cm A;
    public final int z;

    public M(Cm cm0, int v) {
        this.z = v;
        this.A = cm0;
        super();
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.z != 0) {
            ((j0)this.A).getClass();
            StringBuilder stringBuilder0 = new StringBuilder();
            Object object1 = ((Map.Entry)object0).getKey();
            String s = "(this Map)";
            stringBuilder0.append((object1 == ((j0)this.A) ? "(this Map)" : String.valueOf(object1)));
            stringBuilder0.append('=');
            Object object2 = ((Map.Entry)object0).getValue();
            if(object2 != ((j0)this.A)) {
                s = String.valueOf(object2);
            }
            stringBuilder0.append(s);
            return stringBuilder0.toString();
        }
        return object0 == ((N)this.A) ? "(this Collection)" : String.valueOf(object0);
    }
}

