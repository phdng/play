import android.content.Context;
import android.net.Uri;

public final class Pq implements bj {
    public final Context A;
    public final ND B;
    public final Ws C;
    public final Ws D;
    public final Ob z;

    public Pq(Ob ob0, Ws ws0, Ws ws1, ND nD0, Context context0) {
        this.z = ob0;
        this.A = context0;
        this.B = nD0;
        this.C = ws0;
        this.D = ws1;
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(((Uri)object0) != null) {
            br br0 = new br(this.A, ((Uri)object0), this.B, this.C, this.D, null);
            qJ.O(this.z, null, 0, br0, 3);
        }
        return PJ.a;
    }
}

