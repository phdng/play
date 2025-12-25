import android.view.autofill.AutofillManager;

public final class S1 {
    public final n2 a;
    public final F5 b;
    public final AutofillManager c;

    public S1(n2 n20, F5 f50) {
        this.a = n20;
        this.b = f50;
        AutofillManager autofillManager0 = N0.i(n20.getContext().getSystemService(AutofillManager.class));
        if(autofillManager0 == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.c = autofillManager0;
        N0.m(n20);
    }
}

