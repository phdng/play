import android.text.TextPaint;

public final class Rd {
    public final TextPaint a;
    public static final ThreadLocal b;

    static {
        Rd.b = new ThreadLocal();
    }

    public Rd() {
        TextPaint textPaint0 = new TextPaint();
        this.a = textPaint0;
        textPaint0.setTextSize(10.0f);
    }
}

