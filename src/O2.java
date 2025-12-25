import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map.Entry;

public final class O2 implements ComponentCallbacks2 {
    public final Pk A;
    public final Configuration z;

    public O2(Configuration configuration0, Pk pk0) {
        this.z = configuration0;
        this.A = pk0;
    }

    @Override  // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration0) {
        Configuration configuration1 = this.z;
        configuration1.updateFrom(configuration0);
        Iterator iterator0 = this.A.a.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((WeakReference)((Map.Entry)object0).getValue()).get() != null) {
                throw new ClassCastException();
            }
            iterator0.remove();
        }
        configuration1.setTo(configuration0);
    }

    @Override  // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.A.a.clear();
    }

    @Override  // android.content.ComponentCallbacks2
    public final void onTrimMemory(int v) {
        this.A.a.clear();
    }
}

