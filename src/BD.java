import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public abstract class Bd {
    public static final HashMap a;

    static {
        Bd.a = new HashMap();
        if(!"en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            Locale[] arr_locale = Locale.getAvailableLocales();
            for(int v = 0; v != arr_locale.length; ++v) {
                if("en".equalsIgnoreCase(arr_locale[v].getLanguage())) {
                    Locale locale0 = arr_locale[v];
                    return;
                }
            }
        }
        Locale.getDefault();
    }

    public static Date a(Date date0) {
        Locale locale0 = Locale.getDefault();
        if(locale0 == null) {
            return date0;
        }
        HashMap hashMap0 = Bd.a;
        synchronized(hashMap0) {
            Long long0 = (Long)hashMap0.get(locale0);
            if(long0 == null) {
                long0 = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                hashMap0.put(locale0, long0);
            }
            return ((long)long0) != 0L ? new Date(date0.getTime() - ((long)long0)) : date0;
        }
    }
}

