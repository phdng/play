import android.view.Choreographer.FrameCallback;
import java.util.ArrayList;

public final class U3 implements Choreographer.FrameCallback, Runnable {
    public final V3 z;

    public U3(V3 v30) {
        this.z = v30;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        ArrayList arrayList0;
        this.z.B.removeCallbacks(this);
        V3.i(this.z);
        V3 v30 = this.z;
        synchronized(v30.C) {
            if(!v30.H) {
                return;
            }
            v30.H = false;
            arrayList0 = v30.E;
            v30.E = v30.F;
            v30.F = arrayList0;
        }
        int v2 = arrayList0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            ((Choreographer.FrameCallback)arrayList0.get(v1)).doFrame(v);
        }
        arrayList0.clear();
    }

    @Override
    public final void run() {
        V3.i(this.z);
        V3 v30 = this.z;
        synchronized(v30.C) {
            if(v30.E.isEmpty()) {
                v30.A.removeFrameCallback(this);
                v30.H = false;
            }
        }
    }
}

