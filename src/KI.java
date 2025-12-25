import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;

public abstract class Ki {
    public static Cursor a(ContentResolver contentResolver0, Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1, Object object0) {
        return contentResolver0.query(uri0, arr_s, s, arr_s1, s1, ((CancellationSignal)object0));
    }
}

