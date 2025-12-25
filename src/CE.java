import android.content.Context;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.Window;

public final class Ce extends P {
    public final Window F;
    public final Wv G;
    public boolean H;
    public boolean I;

    public Ce(Context context0, Window window0) {
        super(context0);
        this.F = window0;
        this.G = ol.G(Da.a, B1.j0);
    }

    @Override  // P
    public final void a(int v, cb cb0) {
        cb0.W(0x6770D814);
        ((dj)this.G.getValue()).k(cb0, 0);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Ua(v, 2, this);
        }
    }

    @Override  // P
    public final boolean d() {
        return this.I;
    }

    @Override  // P
    public final void e(boolean z, int v, int v1, int v2, int v3) {
        super.e(z, v, v1, v2, v3);
        if(!this.H) {
            View view0 = this.getChildAt(0);
            if(view0 == null) {
                return;
            }
            int v4 = view0.getMeasuredWidth();
            int v5 = view0.getMeasuredHeight();
            this.F.setLayout(v4, v5);
        }
    }

    @Override  // P
    public final void f(int v, int v1) {
        if(this.H) {
            super.f(v, v1);
            return;
        }
        float f = this.getContext().getResources().getDisplayMetrics().density;
        int v2 = View.MeasureSpec.makeMeasureSpec(Pr.z(((float)this.getContext().getResources().getConfiguration().screenWidthDp) * f), 0x80000000);
        float f1 = this.getContext().getResources().getDisplayMetrics().density;
        super.f(v2, View.MeasureSpec.makeMeasureSpec(Pr.z(((float)this.getContext().getResources().getConfiguration().screenHeightDp) * f1), 0x80000000));
    }
}

