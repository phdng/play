import android.graphics.Bitmap;
import android.graphics.ColorSpace;

public abstract class T4 {
    public static final S9 a(Bitmap bitmap0) {
        ColorSpace colorSpace0 = bitmap0.getColorSpace();
        if(colorSpace0 != null) {
            S9 s90 = X9.b(colorSpace0);
            if(s90 != null) {
                return s90;
            }
        }
        return Z9.c;
    }

    public static final Bitmap b(int v, int v1, int v2, boolean z, S9 s90) {
        return N0.b(v, v1, Pr.E(v2), z, X9.a(s90));
    }
}

