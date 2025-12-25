import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class Oq implements Zi {
    public final Context A;
    public final int z;

    public Oq(Context context0, int v) {
        this.z = v;
        this.A = context0;
        super();
    }

    @Override  // Zi
    public final Object c() {
        switch(this.z) {
            case 0: {
                Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/mhm72dd"));
                this.A.startActivity(intent0);
                return PJ.a;
            }
            case 1: {
                za za1 = this.A instanceof za ? ((za)this.A) : null;
                if(za1 == null) {
                    return PJ.a;
                }
                za1.finishAndRemoveTask();
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            case 2: {
                za za2 = this.A instanceof za ? ((za)this.A) : null;
                if(za2 == null) {
                    return PJ.a;
                }
                za2.finishAndRemoveTask();
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            default: {
                za za0 = this.A instanceof za ? ((za)this.A) : null;
                if(za0 == null) {
                    return PJ.a;
                }
                za0.finishAndRemoveTask();
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        }
    }
}

