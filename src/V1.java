import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region.Op;

public final class V1 implements W7 {
    public Canvas a;
    public Rect b;
    public Rect c;

    public V1() {
        this.a = W1.a;
    }

    @Override  // W7
    public final void b() {
        this.a.restore();
    }

    @Override  // W7
    public final void c(float f, float f1, float f2, float f3, float f4, float f5, q3 q30) {
        this.a.drawRoundRect(f, f1, f2, f3, f4, f5, ((Paint)q30.b));
    }

    @Override  // W7
    public final void e(float f, float f1) {
        this.a.scale(f, f1);
    }

    @Override  // W7
    public final void f() {
        this.a.save();
    }

    @Override  // W7
    public final void g(long v, long v1, q3 q30) {
        this.a.drawLine(Wt.d(v), Wt.e(v), Wt.d(v1), Wt.e(v1), ((Paint)q30.b));
    }

    @Override  // W7
    public final void h() {
        Pr.p(this.a, false);
    }

    @Override  // W7
    public final void i(float f, long v, q3 q30) {
        this.a.drawCircle(Wt.d(v), Wt.e(v), f, ((Paint)q30.b));
    }

    @Override  // W7
    public final void j(x3 x30, int v) {
        Canvas canvas0 = this.a;
        if(!(x30 instanceof x3)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas0.clipPath(x30.a, (v == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT));
    }

    @Override  // W7
    public final void k(Vy vy0, q3 q30) {
        this.a.saveLayer(vy0.a, vy0.b, vy0.c, vy0.d, ((Paint)q30.b), 0x1F);
    }

    @Override  // W7
    public final void l(float f, float f1, float f2, float f3, q3 q30) {
        this.a.drawRect(f, f1, f2, f3, ((Paint)q30.b));
    }

    @Override  // W7
    public final void m(float[] arr_f) {
        int v = 0;
        while(v < 4) {
            int v1 = 0;
            while(v1 < 4) {
                if(arr_f[v * 4 + v1] == (v == v1 ? 1.0f : 0.0f)) {
                    ++v1;
                    continue;
                }
                Matrix matrix0 = new Matrix();
                qJ.l0(matrix0, arr_f);
                this.a.concat(matrix0);
                return;
            }
            ++v;
        }
    }

    @Override  // W7
    public final void n() {
        Pr.p(this.a, true);
    }

    @Override  // W7
    public final void o(float f, float f1, float f2, float f3, int v) {
        this.a.clipRect(f, f1, f2, f3, (v == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT));
    }

    @Override  // W7
    public final void p(float f, float f1) {
        this.a.translate(f, f1);
    }

    @Override  // W7
    public final void q(n3 n30, long v, q3 q30) {
        Canvas canvas0 = this.a;
        float f = Wt.d(v);
        float f1 = Wt.e(v);
        canvas0.drawBitmap(n30.a, f, f1, ((Paint)q30.b));
    }

    @Override  // W7
    public final void r(x3 x30, q3 q30) {
        Canvas canvas0 = this.a;
        if(!(x30 instanceof x3)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas0.drawPath(x30.a, ((Paint)q30.b));
    }

    @Override  // W7
    public final void s(n3 n30, long v, long v1, long v2, long v3, q3 q30) {
        if(this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas0 = this.a;
        if(n30 == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        this.b.left = (int)(v >> 0x20);
        this.b.top = (int)(v & 0xFFFFFFFFL);
        this.b.right = ((int)(v >> 0x20)) + ((int)(v1 >> 0x20));
        this.b.bottom = ((int)(v & 0xFFFFFFFFL)) + ((int)(v1 & 0xFFFFFFFFL));
        this.c.left = (int)(v2 >> 0x20);
        this.c.top = (int)(v2 & 0xFFFFFFFFL);
        this.c.right = ((int)(v2 >> 0x20)) + ((int)(v3 >> 0x20));
        this.c.bottom = ((int)(v2 & 0xFFFFFFFFL)) + ((int)(v3 & 0xFFFFFFFFL));
        canvas0.drawBitmap(n30.a, this.b, this.c, ((Paint)q30.b));
    }

    @Override  // W7
    public final void t() {
        this.a.rotate(45.0f);
    }

    @Override  // W7
    public final void u(float f, float f1, float f2, float f3, float f4, float f5, q3 q30) {
        this.a.drawArc(f, f1, f2, f3, f4, f5, false, ((Paint)q30.b));
    }

    public final Canvas v() {
        return this.a;
    }

    public final void w(Canvas canvas0) {
        this.a = canvas0;
    }
}

