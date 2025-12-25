import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

public final class Tq implements Runnable {
    public final Object A;
    public final Object B;
    public final Object C;
    public final Object D;
    public final int z;

    public Tq(Object object0, Object object1, Object object2, Object object3, int v) {
        this.z = v;
        this.A = object0;
        this.B = object1;
        this.C = object2;
        this.D = object3;
        super();
    }

    @Override
    public final void run() {
        switch(this.z) {
            case 0: {
                Uq uq0 = new Uq(((ND)this.C), ((String)this.D), null);
                qJ.O(((Ob)this.A), null, 0, uq0, 3);
                ((Hr)this.B).c();
                return;
            }
            case 1: {
                Wq wq1 = new Wq(((ND)this.C), ((String)this.D), null);
                qJ.O(((Ob)this.A), null, 0, wq1, 3);
                ((Hr)this.B).c();
                return;
            }
            case 2: {
                Vq vq0 = new Vq(((ND)this.C), ((String)this.D), null);
                qJ.O(((Ob)this.A), null, 0, vq0, 3);
                ((Hr)this.B).c();
                return;
            }
            case 3: {
                Yq yq0 = new Yq(((ND)this.C), ((String)this.D), null);
                qJ.O(((Ob)this.A), null, 0, yq0, 3);
                ((Hr)this.B).c();
                return;
            }
            default: {
                ((rr)this.A).c();
                wq wq0 = (wq)this.C;
                Uri uri0 = (Uri)this.B;
                if(uri0 != null) {
                    wq0.n(uri0);
                    return;
                }
                int v = ((Cursor)this.D).getColumnIndexOrThrow("local_uri");
                String s = ((Cursor)this.D).getString(v);
                Log.w("MainActivity", "Content URI is null, using local URI: " + s);
                wq0.n(Uri.parse(s));
            }
        }
    }
}

