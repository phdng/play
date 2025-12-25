import android.graphics.text.LineBreakConfig.Builder;
import android.text.BoringLayout.Metrics;
import android.text.BoringLayout;
import android.text.Layout.Alignment;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;
import android.view.inputmethod.EditorBoundsInfo.Builder;

public abstract class L0 {
    public static LineBreakConfig.Builder a() {
        return new LineBreakConfig.Builder();
    }

    public static BoringLayout.Metrics d(CharSequence charSequence0, TextPaint textPaint0, TextDirectionHeuristic textDirectionHeuristic0) {
        return BoringLayout.isBoring(charSequence0, textPaint0, textDirectionHeuristic0, true, null);
    }

    public static BoringLayout e(CharSequence charSequence0, TextPaint textPaint0, int v, Layout.Alignment layout$Alignment0, float f, float f1, BoringLayout.Metrics boringLayout$Metrics0, boolean z, boolean z1, TextUtils.TruncateAt textUtils$TruncateAt0, int v1) {
        return new BoringLayout(charSequence0, textPaint0, v, layout$Alignment0, f, f1, boringLayout$Metrics0, z, textUtils$TruncateAt0, v1, z1);
    }

    public static EditorBoundsInfo.Builder h() {
        return new EditorBoundsInfo.Builder();
    }
}

