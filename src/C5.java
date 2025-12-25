import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

public final class C5 {
    public static final C5 a;

    static {
        C5.a = new C5();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public final AutofillId a(ViewStructure viewStructure0) {
        return viewStructure0.getAutofillId();
    }

    public final boolean b(AutofillValue autofillValue0) {
        return autofillValue0.isDate();
    }

    public final boolean c(AutofillValue autofillValue0) {
        return autofillValue0.isList();
    }

    public final boolean d(AutofillValue autofillValue0) {
        return autofillValue0.isText();
    }

    public final boolean e(AutofillValue autofillValue0) {
        return autofillValue0.isToggle();
    }

    public final void f(ViewStructure viewStructure0, String[] arr_s) {
        viewStructure0.setAutofillHints(arr_s);
    }

    public final void g(ViewStructure viewStructure0, AutofillId autofillId0, int v) {
        viewStructure0.setAutofillId(autofillId0, v);
    }

    public final void h(ViewStructure viewStructure0, int v) {
        viewStructure0.setAutofillType(v);
    }

    public final CharSequence i(AutofillValue autofillValue0) {
        return autofillValue0.getTextValue();
    }
}

