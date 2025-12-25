import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public final class Ty implements TA {
    public final LinkedHashSet a;

    public Ty(UA uA0) {
        this.a = new LinkedHashSet();
        uA0.c("androidx.savedstate.Restarter", this);
    }

    @Override  // TA
    public final Bundle a() {
        Bundle bundle0 = new Bundle();
        bundle0.putStringArrayList("classes_to_restore", new ArrayList(this.a));
        return bundle0;
    }
}

