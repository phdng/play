import android.view.accessibility.AccessibilityManager;

public final class U4 {
    public static final U4 a;

    static {
        U4.a = new U4();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final int a(AccessibilityManager accessibilityManager0, int v, int v1) {
        return accessibilityManager0.getRecommendedTimeoutMillis(v, v1);
    }
}

