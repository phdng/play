import android.graphics.PorterDuffColorFilter;
import android.os.Build.VERSION;

public final class U2 extends bn implements bj {
    public final int A;
    public final long B;

    public U2(long v, int v1) {
        this.A = v1;
        this.B = v;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            kC kC0 = new kC(Jj.z, this.B, 2, true);
            ((tC)object0).c(lC.c, kC0);
            return PJ.a;
        }
        float f = xD.d(((M7)object0).z.d());
        n3 n30 = Lm.C(((M7)object0), f / 2.0f);
        return Build.VERSION.SDK_INT < 29 ? ((M7)object0).b(new T2(f / 2.0f, n30, new r6(this.B, 5, new PorterDuffColorFilter(Fd.M(this.B), qJ.s0(5))))) : ((M7)object0).b(new T2(f / 2.0f, n30, new r6(this.B, 5, s6.a.a(this.B, 5))));
    }
}

