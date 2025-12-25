import android.content.Context;

public final class Iq extends XF implements dj {
    public final Context D;
    public final Ws E;
    public final Ws F;
    public final Ws G;

    public Iq(Context context0, Ws ws0, Ws ws1, Ws ws2, Pb pb0) {
        this.D = context0;
        this.E = ws0;
        this.F = ws1;
        this.G = ws2;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Iq(this.D, this.E, this.F, this.G, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        if(((UC)this.E.getValue()) instanceof QC) {
            int v = this.D.getSharedPreferences("app", 0).getInt("versionCode", -1);
            if(v == -1 || v != 371) {
                this.F.setValue(Boolean.TRUE);
            }
            this.G.setValue(v);
        }
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Iq)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
        return PJ.a;
    }
}

