import android.app.Activity;
import android.os.Build.VERSION;
import android.os.Bundle;

public final class Qx extends Eg {
    public Qx(Rx rx0) {
        Rx.this = rx0;
        super();
    }

    @Override  // Eg
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        if(Build.VERSION.SDK_INT < 29) {
            wz wz0 = (wz)activity0.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            wz0.z = Rx.this.G;
        }
    }

    @Override  // Eg
    public void onActivityPaused(Activity activity0) {
        Rx rx0 = Rx.this;
        int v = rx0.A - 1;
        rx0.A = v;
        if(v == 0) {
            rx0.D.postDelayed(rx0.F, 700L);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity0, Bundle bundle0) {
        Ox.a(activity0, new Px(Rx.this));
    }

    @Override  // Eg
    public void onActivityStopped(Activity activity0) {
        Rx rx0 = Rx.this;
        int v = rx0.z - 1;
        rx0.z = v;
        if(v == 0 && rx0.B) {
            rx0.E.d(Xo.ON_STOP);
            rx0.C = true;
        }
    }
}

