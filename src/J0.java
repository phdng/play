import android.graphics.Insets;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

public abstract class J0 {
    public static int C() {
        return 2;
    }

    public static int D() {
        return 4;
    }

    public static int b() {
        return 8;
    }

    public static WindowInsetsAnimation.Bounds g(Insets insets0, Insets insets1) {
        return new WindowInsetsAnimation.Bounds(insets0, insets1);
    }

    public static WindowInsetsAnimation h(int v, Interpolator interpolator0, long v1) {
        return new WindowInsetsAnimation(v, interpolator0, v1);
    }

    public static WindowInsetsAnimation i(Object object0) {
        return (WindowInsetsAnimation)object0;
    }

    public static void l() {
    }

    public static int w() {
        return 1;
    }
}

