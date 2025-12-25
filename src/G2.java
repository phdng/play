import android.view.View;
import android.view.translation.ViewTranslationCallback;

public final class G2 {
    public static final G2 a;

    static {
        G2.a = new G2();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final void a(View view0) {
        view0.clearViewTranslationCallback();
    }

    public final void b(View view0, ViewTranslationCallback viewTranslationCallback0) {
        view0.setViewTranslationCallback(viewTranslationCallback0);
    }
}

