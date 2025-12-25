import android.content.Context;
import android.os.ParcelFileDescriptor;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public final class Qq implements Zi {
    public final Ob A;
    public final Context B;
    public final Ws C;
    public final ND D;
    public final Ws z;

    public Qq(Ob ob0, Ws ws0, Ws ws1, ND nD0, Context context0) {
        this.z = ws0;
        this.A = ob0;
        this.B = context0;
        this.C = ws1;
        this.D = nD0;
    }

    @Override  // Zi
    public final Object c() {
        String s2;
        Context context0 = this.B;
        zM zM0 = (zM)this.z.getValue();
        if(zM0 != null) {
            Yy yy0 = new Yy();  // initializer: Ljava/lang/Object;-><init>()V
            az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
            az0.z = new ArrayList();
            for(Object object0: Lr.W(new Jv[]{new Jv("r.pem", "root.pem"), new Jv("i.pem", "inter.pem"), new Jv("l.pem", "leaf.pem"), new Jv("k.pem", "key.pem")}).entrySet()) {
                String s = (String)((Map.Entry)object0).getKey();
                String s1 = (String)((Map.Entry)object0).getValue();
                try {
                    BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(context0.getAssets().open(s), Q8.a), 0x2000);
                    try {
                        s2 = cl.N(bufferedReader0);
                    }
                    catch(Throwable throwable0) {
                        Pr.l(bufferedReader0, throwable0);
                        throw throwable0;
                    }
                    Pr.l(bufferedReader0, null);
                    try {
                        zM0.a(s1);
                    }
                    catch(Exception unused_ex) {
                    }
                    ParcelFileDescriptor parcelFileDescriptor0 = zM0.c(s1);
                    try {
                        FileWriter fileWriter0 = new FileWriter(parcelFileDescriptor0.getFileDescriptor());
                        try {
                            fileWriter0.write(s2);
                            fileWriter0.flush();
                        }
                        catch(Throwable throwable2) {
                            Pr.l(fileWriter0, throwable2);
                            throw throwable2;
                        }
                        Pr.l(fileWriter0, null);
                    }
                    catch(Throwable throwable1) {
                        Pr.l(parcelFileDescriptor0, throwable1);
                        throw throwable1;
                    }
                    Pr.l(parcelFileDescriptor0, null);
                    ++yy0.z;
                }
                catch(Exception exception0) {
                    ((List)az0.z).add(s + ": " + exception0.getMessage());
                }
            }
            if(((List)az0.z).isEmpty()) {
                Integer integer0 = (int)(((Number)this.C.getValue()).intValue() + 1);
                this.C.setValue(integer0);
            }
            ar ar0 = new ar(this.D, az0, yy0, null);
            qJ.O(this.A, null, 0, ar0, 3);
        }
        return PJ.a;
    }
}

