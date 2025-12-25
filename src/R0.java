import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo.ExtraRenderingInfo;
import android.view.accessibility.AccessibilityNodeInfo;

public abstract class R0 {
    public static T0 a(boolean z, int v, int v1, int v2, int v3, boolean z1, String s, String s1) {
        return new T0(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z).setColumnIndex(v).setRowIndex(v1).setColumnSpan(v2).setRowSpan(v3).setSelected(z1).setRowTitle(s).setColumnTitle(s1).build());
    }

    public static U0 b(AccessibilityNodeInfo accessibilityNodeInfo0, int v, int v1) {
        AccessibilityNodeInfo accessibilityNodeInfo1 = accessibilityNodeInfo0.getChild(v, v1);
        return accessibilityNodeInfo1 == null ? null : new U0(accessibilityNodeInfo1, 0);
    }

    public static String c(Object object0) {
        return ((AccessibilityNodeInfo.CollectionItemInfo)object0).getColumnTitle();
    }

    public static String d(Object object0) {
        return ((AccessibilityNodeInfo.CollectionItemInfo)object0).getRowTitle();
    }

    public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getExtraRenderingInfo();
    }

    public static U0 f(AccessibilityNodeInfo accessibilityNodeInfo0, int v) {
        AccessibilityNodeInfo accessibilityNodeInfo1 = accessibilityNodeInfo0.getParent(v);
        return accessibilityNodeInfo1 == null ? null : new U0(accessibilityNodeInfo1, 0);
    }

    public static String g(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getUniqueId();
    }

    public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.isTextSelectable();
    }

    public static void i(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setTextSelectable(z);
    }

    public static void j(AccessibilityNodeInfo accessibilityNodeInfo0, String s) {
        accessibilityNodeInfo0.setUniqueId(s);
    }
}

