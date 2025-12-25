import android.os.Handler;
import android.os.Looper;

public abstract class Nj {
    public static Handler a(Looper looper0) {
        return Handler.createAsync(looper0);
    }
}

