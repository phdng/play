import android.content.Context;
import android.util.SparseArray;
import android.view.View;

public final class UK extends h4 {
    public final View W;
    public X4 a0;
    public bj b0;
    public bj c0;

    public UK(Context context0, bj bj0, ab ab0, HA hA0, int v, rv rv0) {
        View view0 = (View)bj0.n(context0);
        super(context0, ab0, v, new X4(6), view0, rv0);
        this.W = view0;
        this.setClipChildren(false);
        String s = String.valueOf(v);
        SparseArray sparseArray0 = null;
        Object object0 = hA0 == null ? null : hA0.e(s);
        if(object0 instanceof SparseArray) {
            sparseArray0 = (SparseArray)object0;
        }
        if(sparseArray0 != null) {
            view0.restoreHierarchyState(sparseArray0);
        }
        if(hA0 != null) {
            X4 x40 = hA0.a(s, new TK(this, 0));
            X4 x41 = this.a0;
            if(x41 != null) {
                x41.r();
            }
            this.a0 = x40;
        }
        this.b0 = g2.L;
        this.c0 = g2.L;
    }
}

