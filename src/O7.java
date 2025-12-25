import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

public final class O7 implements N7 {
    public final int[] A;
    public final Matrix z;

    public O7() {
        this.z = new Matrix();
        this.A = new int[2];
    }

    @Override  // N7
    public void e(View view0, float[] arr_f) {
        Matrix matrix0 = this.z;
        matrix0.reset();
        view0.transformMatrixToGlobal(matrix0);
        for(ViewParent viewParent0 = view0.getParent(); viewParent0 instanceof View; viewParent0 = view0.getParent()) {
            view0 = (View)viewParent0;
        }
        view0.getLocationOnScreen(this.A);
        int v = this.A[0];
        int v1 = this.A[1];
        view0.getLocationInWindow(this.A);
        matrix0.postTranslate(((float)(this.A[0] - v)), ((float)(this.A[1] - v1)));
        qJ.m0(matrix0, arr_f);
    }
}

