import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

public abstract class Ac {
    public static final List a;

    static {
        Iterator iterator0;
        try {
            iterator0 = Arrays.asList(new zc[]{new j3()}).iterator();
        }
        catch(Throwable throwable0) {
            throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
        }
        Ac.a = NC.X(new wb(new PC(iterator0)));
    }
}

