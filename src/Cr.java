import android.content.SharedPreferences;

public final class Cr extends XF implements dj {
    public final zM D;
    public final Ws E;
    public final Ws F;

    public Cr(zM zM0, Ws ws0, Ws ws1, Pb pb0) {
        this.D = zM0;
        this.E = ws0;
        this.F = ws1;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Cr(this.D, this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Ws ws0 = this.F;
        Ws ws1 = this.E;
        Lk.M0(object0);
        try {
            SharedPreferences sharedPreferences0 = this.D.b("settings");
            ws1.setValue(Boolean.valueOf(sharedPreferences0.getInt("genAKK", 1) == 1));
            ws0.setValue(Boolean.valueOf(sharedPreferences0.getBoolean("debug", false)));
        }
        catch(Exception unused_ex) {
            ws1.setValue(Boolean.TRUE);
            ws0.setValue(Boolean.FALSE);
        }
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Cr)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
        return PJ.a;
    }
}

