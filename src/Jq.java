import android.content.Context;
import android.net.Uri;

public final class Jq implements Zi {
    public final Context A;
    public final Ws B;
    public final Ws C;
    public final Ws z;

    public Jq(Ws ws0, Ws ws1, Ws ws2, Context context0) {
        this.z = ws0;
        this.A = context0;
        this.B = ws1;
        this.C = ws2;
    }

    @Override  // Zi
    public final Object c() {
        Uri uri0 = (Uri)this.z.getValue();
        if(uri0 != null) {
            Fr.t(this.A, this.B, this.C, uri0);
        }
        return PJ.a;
    }
}

