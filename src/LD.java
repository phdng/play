import android.content.pm.PackageManager;
import android.content.pm.Signature;

public final class Ld extends h1 {
    @Override  // h1
    public final Signature[] j(PackageManager packageManager0, String s) {
        return packageManager0.getPackageInfo(s, 0x40).signatures;
    }
}

