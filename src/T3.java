import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

public final class T3 extends ThreadLocal {
    public final int a;

    public T3(int v) {
        this.a = v;
        super();
    }

    @Override
    public final Object initialValue() {
        if(this.a != 0) {
            return new Random();
        }
        Choreographer choreographer0 = Choreographer.getInstance();
        Looper looper0 = Looper.myLooper();
        if(looper0 == null) {
            throw new IllegalStateException("no Looper on this thread");
        }
        V3 v30 = new V3(choreographer0, Wl.w(looper0));
        return Pr.v(v30, v30.J);
    }
}

