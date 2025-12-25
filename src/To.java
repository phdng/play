import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class To extends MetricAffectingSpan {
    public final float z;

    public To(float f) {
        this.z = f;
    }

    @Override  // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint0) {
        textPaint0.setLetterSpacing(this.z);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint0) {
        textPaint0.setLetterSpacing(this.z);
    }
}

