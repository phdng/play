import java.io.Serializable;

public abstract class Q7 implements Serializable, zm {
    public final Object A;
    public final Class B;
    public final String C;
    public final String D;
    public final boolean E;
    public transient zm z;

    public Q7(Object object0, Class class0, String s, String s1, boolean z) {
        this.A = object0;
        this.B = class0;
        this.C = s;
        this.D = s1;
        this.E = z;
    }

    public abstract zm a();

    public final k9 b() {
        Class class0 = this.B;
        if(this.E) {
            bz.a.getClass();
            return new zv(class0);
        }
        return bz.a(class0);
    }
}

