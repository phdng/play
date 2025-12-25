import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderNode;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

public abstract class T1 {
    public static BlendModeColorFilter f(int v, BlendMode blendMode0) {
        return new BlendModeColorFilter(v, blendMode0);
    }

    public static ContentCaptureSession h(Object object0) [...] // Inlined contents

    public static void i() {
    }

    public static void q(View view0) {
        view0.setForceDarkAllowed(false);
    }

    public static boolean s(RenderNode renderNode0) {
        return renderNode0.setHasOverlappingRendering(true);
    }
}

