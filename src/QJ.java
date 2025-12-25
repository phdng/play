import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

public abstract class Qj {
    public static final int a;
    private static volatile Choreographer choreographer;

    static {
        try {
            new Pj(Qj.a(Looper.getMainLooper()));
        }
        catch(Throwable throwable0) {
            new Dz(throwable0);
        }
    }

    public static final Handler a(Looper looper0) {
        Class class0 = Looper.class;
        Class class1 = Handler.class;
        if(Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper0);
        }
        try {
            return (Handler)class1.getDeclaredConstructor(class0, Handler.Callback.class, Boolean.TYPE).newInstance(looper0, 0, Boolean.TRUE);
        }
        catch(NoSuchMethodException unused_ex) {
            return new Handler(looper0);
        }
    }
}

