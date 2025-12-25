import java.util.List;

public final class Hn extends un {
    public final Kn b;
    public final dj c;

    public Hn(Kn kn0, dj dj0, String s) {
        this.b = kn0;
        this.c = dj0;
        super(s);
    }

    @Override  // Ur
    public final Vr a(Wr wr0, List list0, long v) {
        Kn kn0 = this.b;
        jn jn0 = wr0.getLayoutDirection();
        Fn fn0 = kn0.G;
        fn0.z = jn0;
        fn0.A = wr0.a();
        fn0.B = wr0.p();
        boolean z = wr0.B();
        dj dj0 = this.c;
        if(!z && kn0.z.B != null) {
            kn0.D = 0;
            xb xb0 = new xb(v);
            Object object0 = dj0.k(kn0.H, xb0);
            return new Gn(((Vr)object0), kn0, kn0.D, ((Vr)object0), 0);
        }
        kn0.C = 0;
        Object object1 = dj0.k(fn0, new xb(v));
        return new Gn(((Vr)object1), kn0, kn0.C, ((Vr)object1), 1);
    }
}

