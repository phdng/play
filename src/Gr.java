import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

public abstract class Gr {
    public static final Pj a;

    static {
        Iterator iterator0;
        Object object0 = null;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        }
        catch(SecurityException unused_ex) {
        }
        try {
            iterator0 = Arrays.asList(new e3[]{new e3()}).iterator();  // initializer: Ljava/lang/Object;-><init>()V
        }
        catch(Throwable throwable0) {
            throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
        }
        Iterator iterator1 = NC.X(new wb(new PC(iterator0))).iterator();
        if(iterator1.hasNext()) {
            object0 = iterator1.next();
            if(iterator1.hasNext()) {
                while(true) {
                    iterator1.next();
                    if(!iterator1.hasNext()) {
                        break;
                    }
                }
            }
        }
        e3 e30 = (e3)object0;
        if(e30 != null) {
            try {
                e30.getClass();
                Looper looper0 = Looper.getMainLooper();
                if(looper0 == null) {
                    throw new IllegalStateException("The main looper is not available");
                }
                Gr.a = new Pj(Qj.a(looper0));
                return;
            }
            catch(Throwable throwable1) {
                e30.getClass();
                throw throwable1;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. \'kotlinx-coroutines-android\' and ensure it has the same version as \'kotlinx-coroutines-core\'");
    }
}

