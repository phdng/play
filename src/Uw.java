import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

public final class Uw extends ReplacementSpan {
    public int A;
    public int B;
    public boolean C;
    public Paint.FontMetricsInt z;

    public final int a() {
        if(!this.C) {
            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
        }
        return this.B;
    }

    @Override  // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas0, CharSequence charSequence0, int v, int v1, float f, int v2, int v3, int v4, Paint paint0) {
    }

    @Override  // android.text.style.ReplacementSpan
    public final int getSize(Paint paint0, CharSequence charSequence0, int v, int v1, Paint.FontMetricsInt paint$FontMetricsInt0) {
        this.C = true;
        paint0.getTextSize();
        Paint.FontMetricsInt paint$FontMetricsInt1 = paint0.getFontMetricsInt();
        this.z = paint$FontMetricsInt1;
        Paint.FontMetricsInt paint$FontMetricsInt2 = null;
        int v2 = (paint$FontMetricsInt1 == null ? null : paint$FontMetricsInt1).descent;
        if(paint$FontMetricsInt1 == null) {
            paint$FontMetricsInt1 = null;
        }
        if(v2 <= paint$FontMetricsInt1.ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        this.A = 0;
        this.B = 0;
        if(paint$FontMetricsInt0 != null) {
            Paint.FontMetricsInt paint$FontMetricsInt3 = this.z;
            int v3 = (paint$FontMetricsInt3 == null ? null : paint$FontMetricsInt3).ascent;
            paint$FontMetricsInt0.ascent = v3;
            paint$FontMetricsInt0.descent = (paint$FontMetricsInt3 == null ? null : paint$FontMetricsInt3).descent;
            if(paint$FontMetricsInt3 == null) {
                paint$FontMetricsInt3 = null;
            }
            paint$FontMetricsInt0.leading = paint$FontMetricsInt3.leading;
            if(v3 > -this.a()) {
                paint$FontMetricsInt0.ascent = -this.a();
            }
            paint$FontMetricsInt0.top = Math.min((this.z == null ? null : this.z).top, paint$FontMetricsInt0.ascent);
            Paint.FontMetricsInt paint$FontMetricsInt4 = this.z;
            if(paint$FontMetricsInt4 != null) {
                paint$FontMetricsInt2 = paint$FontMetricsInt4;
            }
            paint$FontMetricsInt0.bottom = Math.max(paint$FontMetricsInt2.bottom, paint$FontMetricsInt0.descent);
        }
        if(!this.C) {
            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
        }
        return this.A;
    }
}

