import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class D9 extends MetricAffectingSpan {
    public final Object A;
    public final int z;

    public D9(int v, Object object0) {
        this.z = v;
        super();
        this.A = object0;
    }

    @Override  // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint0) {
        switch(this.z) {
            case 0: {
                ((Mr)this.A).getClass();
                textPaint0.setTypeface(Typeface.MONOSPACE);
                textPaint0.setTextSize(textPaint0.getTextSize() * 0.87f);
                ((Mr)this.A).getClass();
                textPaint0.bgColor = Lm.s(textPaint0.getColor(), 25);
                return;
            }
            case 1: {
                textPaint0.setFontFeatureSettings(((String)this.A));
                return;
            }
            default: {
                textPaint0.setTypeface(((Typeface)this.A));
            }
        }
    }

    @Override  // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint0) {
        switch(this.z) {
            case 0: {
                ((Mr)this.A).getClass();
                textPaint0.setTypeface(Typeface.MONOSPACE);
                textPaint0.setTextSize(textPaint0.getTextSize() * 0.87f);
                return;
            }
            case 1: {
                textPaint0.setFontFeatureSettings(((String)this.A));
                return;
            }
            default: {
                textPaint0.setTypeface(((Typeface)this.A));
            }
        }
    }
}

