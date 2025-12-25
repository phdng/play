import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

public final class V3 extends yc {
    public final Choreographer A;
    public final Handler B;
    public final Object C;
    public final g5 D;
    public ArrayList E;
    public ArrayList F;
    public boolean G;
    public boolean H;
    public final U3 I;
    public final X3 J;
    public static final oG K;
    public static final T3 L;

    static {
        V3.K = new oG(o1.L);
        V3.L = new T3(0);
    }

    public V3(Choreographer choreographer0, Handler handler0) {
        this.A = choreographer0;
        this.B = handler0;
        this.C = new Object();
        this.D = new g5();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.I = new U3(this);
        this.J = new X3(choreographer0, this);
    }

    @Override  // yc
    public final void g(xc xc0, Runnable runnable0) {
        synchronized(this.C) {
            this.D.e(runnable0);
            if(!this.G) {
                this.G = true;
                this.B.post(this.I);
                if(!this.H) {
                    this.H = true;
                    this.A.postFrameCallback(this.I);
                }
            }
        }
    }

    public static final void i(V3 v30) {
        Runnable runnable0;
        boolean z;
        do {
            synchronized(v30.C) {
                runnable0 = (Runnable)(v30.D.isEmpty() ? null : v30.D.m());
            }
            while(runnable0 != null) {
                runnable0.run();
                synchronized(v30.C) {
                    runnable0 = (Runnable)(v30.D.isEmpty() ? null : v30.D.m());
                }
            }
            synchronized(v30.C) {
                if(v30.D.isEmpty()) {
                    z = false;
                    v30.G = false;
                }
                else {
                    z = true;
                }
            }
        }
        while(z);
    }
}

