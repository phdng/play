import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.view.accessibility.AccessibilityNodeInfo;

public abstract class P0 {
    public static T0 a(int v, int v1, int v2, int v3, boolean z) {
        return new T0(AccessibilityNodeInfo.CollectionItemInfo.obtain(v, v1, v2, v3, z));
    }

    public static Object b(int v, float f, float f1, float f2) {
        return AccessibilityNodeInfo.RangeInfo.obtain(v, f, f1, f2);
    }

    public static Bundle c(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getExtras();
    }
}

