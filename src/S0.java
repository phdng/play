import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.time.Duration;

public abstract class S0 {
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo0, Rect rect0) {
        accessibilityNodeInfo0.getBoundsInWindow(rect0);
    }

    public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getContainerTitle();
    }

    public static long c(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getMinDurationBetweenContentChanges().toMillis();
    }

    public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.hasRequestInitialAccessibilityFocus();
    }

    public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.isAccessibilityDataSensitive();
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setAccessibilityDataSensitive(z);
    }

    public static void g(AccessibilityNodeInfo accessibilityNodeInfo0, Rect rect0) {
        accessibilityNodeInfo0.setBoundsInWindow(rect0);
    }

    public static void h(AccessibilityNodeInfo accessibilityNodeInfo0, CharSequence charSequence0) {
        accessibilityNodeInfo0.setContainerTitle(charSequence0);
    }

    public static void i(AccessibilityNodeInfo accessibilityNodeInfo0, long v) {
        accessibilityNodeInfo0.setMinDurationBetweenContentChanges(Duration.ofMillis(v));
    }

    public static void j(AccessibilityNodeInfo accessibilityNodeInfo0, View view0, boolean z) {
        accessibilityNodeInfo0.setQueryFromAppProcessEnabled(view0, z);
    }

    public static void k(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setRequestInitialAccessibilityFocus(z);
    }
}

