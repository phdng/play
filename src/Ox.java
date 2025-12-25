import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;

public abstract class Ox {
    public static final void a(Activity activity0, Application.ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks0) {
        activity0.registerActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks0);
    }
}

