import android.graphics.Rect;
import android.view.DisplayCutout;
import java.util.List;

public abstract class Me {
    public static DisplayCutout a(Rect rect0, List list0) {
        return new DisplayCutout(rect0, list0);
    }

    public static List b(DisplayCutout displayCutout0) {
        return displayCutout0.getBoundingRects();
    }

    public static int c(DisplayCutout displayCutout0) {
        return displayCutout0.getSafeInsetBottom();
    }

    public static int d(DisplayCutout displayCutout0) {
        return displayCutout0.getSafeInsetLeft();
    }

    public static int e(DisplayCutout displayCutout0) {
        return displayCutout0.getSafeInsetRight();
    }

    public static int f(DisplayCutout displayCutout0) {
        return displayCutout0.getSafeInsetTop();
    }
}

