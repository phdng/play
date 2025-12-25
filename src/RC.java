import android.graphics.RectF;
import android.view.inputmethod.CursorAnchorInfo.Builder;

public abstract class Rc {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, Vy vy0) {
        return cursorAnchorInfo$Builder0.setEditorBoundsInfo(L0.h().setEditorBounds(new RectF(vy0.a, vy0.b, vy0.c, vy0.d)).setHandwritingBounds(new RectF(vy0.a, vy0.b, vy0.c, vy0.d)).build());
    }
}

