import android.view.PointerIcon;
import android.view.View;

public final class H2 {
    public static final H2 a;

    static {
        H2.a = new H2();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final void a(View view0, rx rx0) {
        PointerIcon pointerIcon0 = rx0 instanceof z3 ? PointerIcon.getSystemIcon(view0.getContext(), ((z3)rx0).b) : PointerIcon.getSystemIcon(view0.getContext(), 1000);
        if(!Jk.j(view0.getPointerIcon(), pointerIcon0)) {
            view0.setPointerIcon(pointerIcon0);
        }
    }
}

