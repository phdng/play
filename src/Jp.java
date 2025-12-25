import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public final class Jp {
    public static final Jp a;

    static {
        Jp.a = new Jp();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final Object a(Ip ip0) {
        ArrayList arrayList0 = new ArrayList(H9.J(ip0));
        for(Object object0: ip0.z) {
            arrayList0.add(((Locale)((Hp)object0).a.A));
        }
        Locale[] arr_locale = (Locale[])arrayList0.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList(((Locale[])Arrays.copyOf(arr_locale, arr_locale.length))));
    }

    public final void b(Q3 q30, Ip ip0) {
        ArrayList arrayList0 = new ArrayList(H9.J(ip0));
        for(Object object0: ip0.z) {
            arrayList0.add(((Locale)((Hp)object0).a.A));
        }
        Locale[] arr_locale = (Locale[])arrayList0.toArray(new Locale[0]);
        q30.setTextLocales(new LocaleList(((Locale[])Arrays.copyOf(arr_locale, arr_locale.length))));
    }
}

