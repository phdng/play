import android.graphics.Insets;
import android.graphics.Rect;
import android.view.DisplayCutout;

public abstract class Ne {
    public static DisplayCutout a(Insets insets0, Rect rect0, Rect rect1, Rect rect2, Rect rect3, Insets insets1) {
        return new DisplayCutout(insets0, rect0, rect1, rect2, rect3, insets1);
    }

    public static Insets b(DisplayCutout displayCutout0) {
        return displayCutout0.getWaterfallInsets();
    }
}

