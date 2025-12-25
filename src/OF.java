import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

public final class Of extends CharacterStyle implements UpdateAppearance {
    public final Nf z;

    public Of(Nf nf0) {
        this.z = nf0;
    }

    @Override  // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint0) {
        Paint.Cap paint$Cap0;
        Paint.Join paint$Join0;
        if(textPaint0 != null) {
            Nf nf0 = this.z;
            if(Jk.j(nf0, uh.a)) {
                textPaint0.setStyle(Paint.Style.FILL);
                return;
            }
            if(nf0 instanceof CF) {
                textPaint0.setStyle(Paint.Style.STROKE);
                textPaint0.setStrokeWidth(((CF)nf0).a);
                textPaint0.setStrokeMiter(((CF)nf0).b);
                int v = ((CF)nf0).d;
                if(Lk.w0(v, 0)) {
                    paint$Join0 = Paint.Join.MITER;
                }
                else if(Lk.w0(v, 1)) {
                    paint$Join0 = Paint.Join.ROUND;
                }
                else {
                    paint$Join0 = Lk.w0(v, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint0.setStrokeJoin(paint$Join0);
                int v1 = ((CF)nf0).c;
                if(Jk.u(v1, 0)) {
                    paint$Cap0 = Paint.Cap.BUTT;
                }
                else if(Jk.u(v1, 1)) {
                    paint$Cap0 = Paint.Cap.ROUND;
                }
                else {
                    paint$Cap0 = Jk.u(v1, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint0.setStrokeCap(paint$Cap0);
                ((CF)nf0).getClass();
                textPaint0.setPathEffect(null);
            }
        }
    }
}

