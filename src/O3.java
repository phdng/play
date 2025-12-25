import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build.VERSION;

public final class O3 extends bn implements bj {
    public final long A;
    public final K B;
    public final boolean C;

    public O3(long v, K k0, boolean z) {
        this.A = v;
        this.B = k0;
        this.C = z;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        n3 n30 = Lm.C(((M7)object0), xD.d(((M7)object0).z.d()) / 2.0f);
        long v = this.A;
        BlendModeColorFilter blendModeColorFilter0 = Build.VERSION.SDK_INT >= 29 ? s6.a.a(v, 5) : new PorterDuffColorFilter(Fd.M(v), qJ.s0(5));
        r6 r60 = new r6(v, 5, blendModeColorFilter0);
        return ((M7)object0).b(new N3(this.B, this.C, n30, r60));
    }
}

