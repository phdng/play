import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.view.accessibility.AccessibilityNodeInfo;

public abstract class Q0 {
    public static Object a(int v, float f, float f1, float f2) {
        return new AccessibilityNodeInfo.RangeInfo(v, f, f1, f2);
    }

    public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getStateDescription();
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo0, CharSequence charSequence0) {
        accessibilityNodeInfo0.setStateDescription(charSequence0);
    }
}

