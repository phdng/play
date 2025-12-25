import android.text.BoringLayout.Metrics;
import android.text.BoringLayout;
import android.text.Layout.Alignment;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;

public abstract class I6 {
    public static final BoringLayout a(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1) {
        return L0.e(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, z1, textUtils$TruncateAt0, v1);
    }

    public static final BoringLayout.Metrics b(CharSequence charSequence0, TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0) {
        return L0.d(charSequence0, textPaint0, textDirectionHeuristic0);
    }
}

