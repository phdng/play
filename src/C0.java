import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

public abstract class C0 {
    public final A0 A;
    public static final View.AccessibilityDelegate B;
    public final View.AccessibilityDelegate z;

    static {
        C0.B = new View.AccessibilityDelegate();
    }

    public C0() {
        this.z = C0.B;
        this.A = new A0(this);
    }

    public r1 e(View view0) {
        AccessibilityNodeProvider accessibilityNodeProvider0 = B0.a(this.z, view0);
        return accessibilityNodeProvider0 == null ? null : new r1(2, accessibilityNodeProvider0);
    }

    public void f(View view0, U0 u00) {
        this.z.onInitializeAccessibilityNodeInfo(view0, u00.a);
    }
}

