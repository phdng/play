import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

public final class Fe extends ViewOutlineProvider {
    public final int a;

    public Fe(int v) {
        this.a = v;
        super();
    }

    @Override  // android.view.ViewOutlineProvider
    public final void getOutline(View view0, Outline outline0) {
        switch(this.a) {
            case 0: {
                outline0.setRect(0, 0, view0.getWidth(), view0.getHeight());
                outline0.setAlpha(0.0f);
                return;
            }
            case 1: {
                outline0.setRect(0, 0, view0.getWidth(), view0.getHeight());
                outline0.setAlpha(0.0f);
                return;
            }
            default: {
                outline0.set(((WK)view0).D.b());
            }
        }
    }
}

