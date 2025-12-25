import android.graphics.Canvas;
import android.widget.EdgeEffect;

public final class Lf extends cl implements Jf {
    public final i3 c;

    public Lf(i3 i30) {
        this.c = i30;
    }

    @Override  // Jf
    public final void e(xn xn0) {
        boolean z1;
        xn0.b();
        i3 i30 = this.c;
        if(!xD.e(i30.p)) {
            W7 w70 = xn0.z.A.o();
            i30.l = i30.m.g();
            Canvas canvas0 = ((V1)w70).a;
            EdgeEffect edgeEffect0 = i30.j;
            if(CM.u(edgeEffect0) != 0.0f) {
                i30.h(xn0, edgeEffect0, canvas0);
                edgeEffect0.finish();
            }
            EdgeEffect edgeEffect1 = i30.e;
            boolean z = false;
            if(edgeEffect1.isFinished()) {
                z1 = false;
            }
            else {
                z1 = i30.g(xn0, edgeEffect1, canvas0);
                CM.y(edgeEffect0, CM.u(edgeEffect1));
            }
            EdgeEffect edgeEffect2 = i30.h;
            if(CM.u(edgeEffect2) != 0.0f) {
                i30.f(xn0, edgeEffect2, canvas0);
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = i30.c;
            boolean z2 = edgeEffect3.isFinished();
            nv nv0 = i30.a;
            if(!z2) {
                int v = canvas0.save();
                canvas0.translate(0.0f, xn0.O(nv0.b.d()));
                boolean z3 = edgeEffect3.draw(canvas0);
                canvas0.restoreToCount(v);
                z1 = z3 || z1;
                CM.y(edgeEffect2, CM.u(edgeEffect3));
            }
            EdgeEffect edgeEffect4 = i30.k;
            if(CM.u(edgeEffect4) != 0.0f) {
                i30.g(xn0, edgeEffect4, canvas0);
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = i30.f;
            if(!edgeEffect5.isFinished()) {
                z1 = i30.h(xn0, edgeEffect5, canvas0) || z1;
                CM.y(edgeEffect4, CM.u(edgeEffect5));
            }
            EdgeEffect edgeEffect6 = i30.i;
            if(CM.u(edgeEffect6) != 0.0f) {
                int v1 = canvas0.save();
                canvas0.translate(0.0f, xn0.O(nv0.b.d()));
                edgeEffect6.draw(canvas0);
                canvas0.restoreToCount(v1);
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = i30.d;
            if(!edgeEffect7.isFinished()) {
                if(i30.f(xn0, edgeEffect7, canvas0) || z1) {
                    z = true;
                }
                CM.y(edgeEffect6, CM.u(edgeEffect7));
                z1 = z;
            }
            if(z1) {
                i30.i();
            }
        }
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Lf ? Jk.j(this.c, ((Lf)object0).c) : false;
    }

    @Override
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override
    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.c + ')';
    }
}

