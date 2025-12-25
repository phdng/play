import android.content.res.Configuration;

public final class J2 extends bn implements bj {
    public final int A;
    public final Ws B;

    public J2(Ws ws0, int v) {
        this.A = v;
        this.B = ws0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        switch(this.A) {
            case 0: {
                Configuration configuration0 = new Configuration(((Configuration)object0));
                this.B.setValue(configuration0);
                return PJ.a;
            }
            case 1: {
                return (Float)((bj)this.B.getValue()).n(((Number)object0).floatValue());
            }
            default: {
                ((bj)this.B.getValue()).n(new Wt(((Wt)object0).a));
                return PJ.a;
            }
        }
    }
}

