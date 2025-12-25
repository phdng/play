import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class Uo extends MetricAffectingSpan {
    public final float z;

    public Uo(float f) {
        this.z = f;
    }

    @Override  // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint0) {
        float f = textPaint0.getTextSize();
        float f1 = textPaint0.getTextScaleX() * f;
        if(f1 != 0.0f) {
            textPaint0.setLetterSpacing(this.z / f1);
        }
    }

    @Override  // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint0) {
        float f = textPaint0.getTextSize();
        float f1 = textPaint0.getTextScaleX() * f;
        if(f1 != 0.0f) {
            textPaint0.setLetterSpacing(this.z / f1);
        }
    }
}

