import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

public final class V0 {
    public static final V0 a;

    static {
        V0.a = new V0();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final void a(AccessibilityNodeInfo accessibilityNodeInfo0, List list0) {
        accessibilityNodeInfo0.setAvailableExtraData(list0);
    }
}

