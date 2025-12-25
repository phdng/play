import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

public abstract class N0 {
    public static Bitmap b(int v, int v1, Bitmap.Config bitmap$Config0, boolean z, ColorSpace colorSpace0) {
        return Bitmap.createBitmap(null, v, v1, bitmap$Config0, z, colorSpace0);
    }

    public static AutofillId h(Object object0) [...] // Inlined contents

    public static AutofillManager i(Object object0) {
        return (AutofillManager)object0;
    }

    public static AutofillValue j(Object object0) {
        return (AutofillValue)object0;
    }

    public static void m(n2 n20) {
        n20.setImportantForAutofill(1);
    }
}

