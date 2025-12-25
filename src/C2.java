import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.compose.ui.node.a;
import java.util.Comparator;
import java.util.Locale;

public final class C2 implements Comparator {
    public final int a;
    public final Object b;

    public C2(int v, Object object0) {
        this.a = v;
        this.b = object0;
        super();
    }

    public C2(Comparator comparator0) {
        this.a = 0;
        super();
        this.b = comparator0;
    }

    @Override
    public final int compare(Object object0, Object object1) {
        String s;
        switch(this.a) {
            case 0: {
                int v = ((Comparator)this.b).compare(object0, object1);
                return v == 0 ? a.j0.compare(((xC)object0).c, ((xC)object1).c) : v;
            }
            case 1: {
                int v1 = ((C2)this.b).compare(object0, object1);
                return v1 == 0 ? Pr.n(((xC)object0).g, ((xC)object1).g) : v1;
            }
            default: {
                PackageManager packageManager0 = (PackageManager)this.b;
                PackageInfo packageInfo0 = (PackageInfo)object0;
                try {
                    s = packageManager0.getApplicationLabel(packageInfo0.applicationInfo).toString().toLowerCase(Locale.ROOT);
                }
                catch(Exception unused_ex) {
                    s = packageInfo0.packageName.toLowerCase(Locale.ROOT);
                }
                PackageInfo packageInfo1 = (PackageInfo)object1;
                try {
                    return Pr.n(s, packageManager0.getApplicationLabel(packageInfo1.applicationInfo).toString().toLowerCase(Locale.ROOT));
                }
                catch(Exception unused_ex) {
                    return Pr.n(s, packageInfo1.packageName.toLowerCase(Locale.ROOT));
                }
            }
        }
    }
}

