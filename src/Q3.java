import android.graphics.Paint;
import android.text.TextPaint;

public final class Q3 extends TextPaint {
    public final q3 a;
    public iH b;
    public aD c;
    public Nf d;

    public Q3(float f) {
        super(1);
        this.density = f;
        this.a = new q3(this);
        this.b = iH.b;
        this.c = aD.d;
    }

    public final void a(j7 j70, long v, float f) {
        q3 q30 = this.a;
        if(j70 instanceof GE && ((GE)j70).a != M9.h || j70 instanceof YC && v != xD.c) {
            j70.a((Float.isNaN(f) ? ((float)((Paint)q30.b).getAlpha()) / 255.0f : Lk.l0(f, 0.0f, 1.0f)), v, q30);
            return;
        }
        if(j70 == null) {
            q30.o(null);
        }
    }

    public final void b(Nf nf0) {
        if(nf0 == null) {
            return;
        }
        if(!Jk.j(this.d, nf0)) {
            this.d = nf0;
            boolean z = nf0.equals(uh.a);
            q3 q30 = this.a;
            if(z) {
                q30.s(0);
                return;
            }
            if(nf0 instanceof CF) {
                q30.s(1);
                q30.r(((CF)nf0).a);
                ((Paint)q30.b).setStrokeMiter(((CF)nf0).b);
                q30.q(((CF)nf0).d);
                q30.p(((CF)nf0).c);
                ((Paint)q30.b).setPathEffect(null);
            }
        }
    }

    public final void c(aD aD0) {
        if(aD0 == null) {
            return;
        }
        if(!Jk.j(this.c, aD0)) {
            this.c = aD0;
            if(aD0.equals(aD.d)) {
                this.clearShadowLayer();
                return;
            }
            this.setShadowLayer((this.c.c == 0.0f ? 1.401298E-45f : this.c.c), Wt.d(this.c.b), Wt.e(this.c.b), Fd.M(this.c.a));
        }
    }

    public final void d(iH iH0) {
        if(iH0 == null) {
            return;
        }
        if(!Jk.j(this.b, iH0)) {
            this.b = iH0;
            boolean z = false;
            this.setUnderlineText((iH0.a | 1) == iH0.a);
            iH iH1 = this.b;
            iH1.getClass();
            if((iH1.a | 2) == iH1.a) {
                z = true;
            }
            this.setStrikeThruText(z);
        }
    }
}

