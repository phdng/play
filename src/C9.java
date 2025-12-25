import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;

public final class C9 extends MetricAffectingSpan implements LeadingMarginSpan {
    public final Rect A;
    public final Paint B;
    public final Mr z;

    public C9(Mr mr0) {
        this.A = Tt.a;
        this.B = Tt.c;
        this.z = mr0;
    }

    @Override  // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas0, Paint paint0, int v, int v1, int v2, int v3, int v4, CharSequence charSequence0, int v5, int v6, boolean z, Layout layout0) {
        int v7;
        Paint paint1 = this.B;
        paint1.setStyle(Paint.Style.FILL);
        this.z.getClass();
        paint1.setColor(Lm.s(paint0.getColor(), 25));
        if(v1 > 0) {
            v7 = canvas0.getWidth();
        }
        else {
            int v8 = v;
            v -= canvas0.getWidth();
            v7 = v8;
        }
        this.A.set(v, v2, v7, v4);
        canvas0.drawRect(this.A, paint1);
    }

    @Override  // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return this.z.d;
    }

    @Override  // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint0) {
        this.z.getClass();
        textPaint0.setTypeface(Typeface.MONOSPACE);
        textPaint0.setTextSize(textPaint0.getTextSize() * 0.87f);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint0) {
        this.z.getClass();
        textPaint0.setTypeface(Typeface.MONOSPACE);
        textPaint0.setTextSize(textPaint0.getTextSize() * 0.87f);
    }
}

