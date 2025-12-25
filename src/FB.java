import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

public abstract class Fb {
    public static void a(ContentCaptureSession contentCaptureSession0, List list0) {
        contentCaptureSession0.notifyViewsAppeared(list0);
    }
}

