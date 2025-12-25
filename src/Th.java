import android.os.Build.VERSION;
import androidx.compose.foundation.MagnifierElement;

public final class TH extends bn implements bj {
    public final int A;
    public final se B;
    public final Ws C;

    public TH(se se0, Ws ws0, int v) {
        this.A = v;
        this.B = se0;
        this.C = ws0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            jy jy0 = new jy(((Zi)object0), 1);
            TH tH0 = new TH(this.B, this.C, 0);
            return Build.VERSION.SDK_INT == 28 ? new MagnifierElement(jy0, null, tH0, NaNf, true, if.c, NaNf, NaNf, true, bx.a) : new MagnifierElement(jy0, null, tH0, NaNf, true, if.c, NaNf, NaNf, true, dx.a);
        }
        float f = if.b(((if)object0).a);
        int v = this.B.g(f);
        float f1 = if.a(((if)object0).a);
        Pl pl0 = new Pl(pl.a(v, this.B.g(f1)));
        this.C.setValue(pl0);
        return PJ.a;
    }
}

