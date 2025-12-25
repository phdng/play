import android.os.Bundle;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

public abstract class B0 {
    public static AccessibilityNodeProvider a(View.AccessibilityDelegate view$AccessibilityDelegate0, View view0) {
        return view$AccessibilityDelegate0.getAccessibilityNodeProvider(view0);
    }

    public static boolean b(View.AccessibilityDelegate view$AccessibilityDelegate0, View view0, int v, Bundle bundle0) {
        return view$AccessibilityDelegate0.performAccessibilityAction(view0, v, bundle0);
    }
}

