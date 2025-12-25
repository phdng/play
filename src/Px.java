import android.app.Activity;

public final class Px extends Eg {
    public Px(Rx rx0) {
        Rx.this = rx0;
        super();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity0) {
        Rx.this.c();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity0) {
        Rx rx0 = Rx.this;
        int v = rx0.z + 1;
        rx0.z = v;
        if(v == 1 && rx0.C) {
            rx0.E.d(Xo.ON_START);
            rx0.C = false;
        }
    }
}

