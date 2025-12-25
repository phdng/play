import android.view.View;

public final class I2 {
    public static final I2 a;

    static {
        I2.a = new I2();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final void a(View view0, int v, boolean z) {
        view0.setFocusable(v);
        view0.setDefaultFocusHighlightEnabled(z);
    }
}

