import android.view.inputmethod.CursorAnchorInfo.Builder;

public abstract class Sc {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, oI oI0, Vy vy0) {
        if(vy0.a < vy0.c) {
            float f = vy0.b;
            float f1 = vy0.d;
            if(f < f1) {
                int v = oI0.g(f);
                int v1 = oI0.g(f1);
                if(v <= v1) {
                    while(true) {
                        cursorAnchorInfo$Builder0.addVisibleLineBounds(oI0.h(v), oI0.k(v), oI0.i(v), oI0.d(v));
                        if(v == v1) {
                            break;
                        }
                        ++v;
                    }
                }
            }
        }
        return cursorAnchorInfo$Builder0;
    }
}

