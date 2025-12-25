import android.app.DownloadManager.Query;
import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

public final class Er implements Runnable {
    public final long A;
    public final DownloadManager B;
    public final pr C;
    public final Handler D;
    public final Context E;
    public final sr F;
    public final rr G;
    public final wq H;
    public final Wy z;

    public Er(Wy wy0, long v, DownloadManager downloadManager0, pr pr0, Handler handler0, Context context0, sr sr0, rr rr0, wq wq0) {
        this.z = wy0;
        this.A = v;
        this.B = downloadManager0;
        this.C = pr0;
        this.D = handler0;
        this.E = context0;
        this.F = sr0;
        this.G = rr0;
        this.H = wq0;
    }

    @Override
    public final void run() {
        Wy wy0 = this.z;
        if(!wy0.z) {
            return;
        }
        DownloadManager.Query downloadManager$Query0 = new DownloadManager.Query();
        long v = this.A;
        DownloadManager.Query downloadManager$Query1 = downloadManager$Query0.setFilterById(new long[]{v});
        DownloadManager downloadManager0 = this.B;
        Cursor cursor0 = downloadManager0.query(downloadManager$Query1);
        if(cursor0.moveToFirst()) {
            int v1 = cursor0.getInt(cursor0.getColumnIndexOrThrow("status"));
            pr pr0 = this.C;
            Handler handler0 = this.D;
            switch(v1) {
                case 1: 
                case 2: {
                    long v3 = cursor0.getLong(cursor0.getColumnIndexOrThrow("bytes_so_far"));
                    long v4 = cursor0.getLong(cursor0.getColumnIndexOrThrow("total_size"));
                    if(v4 > 0L) {
                        pr0.n(((int)(v3 * 100L / v4)));
                    }
                    handler0.postDelayed(this, 500L);
                    break;
                }
                case 4: {
                    cursor0.getInt(cursor0.getColumnIndexOrThrow("reason"));
                    handler0.postDelayed(this, 1000L);
                    break;
                }
                case 8: {
                    wy0.z = false;
                    pr0.n(100);
                    Uri uri0 = downloadManager0.getUriForDownloadedFile(v);
                    Objects.toString(uri0);
                    handler0.postDelayed(new Tq(this.G, uri0, this.H, cursor0, 4), 500L);
                    break;
                }
                case 16: {
                    wy0.z = false;
                    int v2 = cursor0.getInt(cursor0.getColumnIndexOrThrow("reason"));
                    this.E.getSharedPreferences("app", 0).edit().remove("updpath").apply();
                    this.F.n("Download failed: " + v2);
                }
            }
        }
        cursor0.close();
    }
}

