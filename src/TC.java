import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

public final class Tc {
    public final n2 a;
    public final X4 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public ZH i;
    public oI j;
    public Yt k;
    public bn l;
    public Vy m;
    public Vy n;
    public final CursorAnchorInfo.Builder o;
    public final float[] p;
    public final Matrix q;

    public Tc(n2 n20, X4 x40) {
        this.a = n20;
        this.b = x40;
        this.l = g2.Y;
        this.o = new CursorAnchorInfo.Builder();
        this.p = Qr.a();
        this.q = new Matrix();
    }

    public final void a() {
        CursorAnchorInfo.Builder cursorAnchorInfo$Builder1;
        Az az1;
        Object object0 = this.b.b;
        InputMethodManager inputMethodManager0 = (InputMethodManager)((Mn)object0).getValue();
        n2 n20 = (n2)this.b.a;
        if(!inputMethodManager0.isActive(((n2)this.b.a))) {
            return;
        }
        ((bj)this.l).n(new Qr(this.p));
        this.a.A();
        Qr.e(this.p, this.a.k0);
        float f = Wt.d(this.a.o0);
        float f1 = Wt.e(this.a.o0);
        Qr.d(this.a.j0);
        Qr.f(this.a.j0, f, f1);
        CM.z(this.p, this.a.j0);
        qJ.l0(this.q, this.p);
        ZH zH0 = this.i;
        Yt yt0 = this.k;
        oI oI0 = this.j;
        Vy vy0 = this.m;
        Vy vy1 = this.n;
        boolean z = this.e;
        boolean z1 = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        CursorAnchorInfo.Builder cursorAnchorInfo$Builder0 = this.o;
        cursorAnchorInfo$Builder0.reset();
        cursorAnchorInfo$Builder0.setMatrix(this.q);
        int v = sI.e(zH0.b);
        cursorAnchorInfo$Builder0.setSelectionRange(v, sI.d(zH0.b));
        Az az0 = Az.A;
        if(!z || v < 0) {
            az1 = az0;
            cursorAnchorInfo$Builder1 = cursorAnchorInfo$Builder0;
        }
        else {
            int v1 = yt0.d(v);
            Vy vy2 = oI0.c(v1);
            float f2 = Lk.l0(vy2.a, 0.0f, ((int)(oI0.c >> 0x20)));
            boolean z4 = qJ.A(vy0, f2, vy2.b);
            boolean z5 = qJ.A(vy0, f2, vy2.d);
            boolean z6 = oI0.a(v1) == az0;
            int v2 = z4 || z5 ? 1 : 0;
            if(!z4 || !z5) {
                v2 |= 2;
            }
            az1 = az0;
            cursorAnchorInfo$Builder1 = cursorAnchorInfo$Builder0;
            cursorAnchorInfo$Builder0.setInsertionMarkerLocation(f2, vy2.b, vy2.d, vy2.d, (z6 ? v2 | 4 : v2));
        }
        if(z1) {
            int v3 = -1;
            sI sI0 = zH0.c;
            int v4 = sI0 == null ? -1 : sI.e(sI0.a);
            if(sI0 != null) {
                v3 = sI.d(sI0.a);
            }
            if(v4 >= 0 && v4 < v3) {
                cursorAnchorInfo$Builder1.setComposingText(v4, zH0.a.a.subSequence(v4, v3));
                int v5 = yt0.d(v4);
                int v6 = yt0.d(v3);
                float[] arr_f = new float[(v6 - v5) * 4];
                long v7 = Lk.c(v5, v6);
                oI0.b.c(sI.e(v7));
                oI0.b.d(sI.d(v7));
                Yy yy0 = new Yy();  // initializer: Ljava/lang/Object;-><init>()V
                yy0.z = 0;
                Gs gs0 = new Gs(v7, arr_f, yy0, new Xy());  // initializer: Ljava/lang/Object;-><init>()V
                ol.u(oI0.b.h, v7, gs0);
                for(int v8 = v4; v8 < v3; ++v8) {
                    int v9 = yt0.d(v8);
                    int v10 = (v9 - v5) * 4;
                    float f3 = arr_f[v10];
                    float f4 = arr_f[v10 + 1];
                    float f5 = arr_f[v10 + 2];
                    float f6 = arr_f[v10 + 3];
                    vy0.getClass();
                    int v11 = vy0.c <= f3 || f5 <= vy0.a || vy0.d <= f4 || f6 <= vy0.b ? 0 : 1;
                    if(!qJ.A(vy0, f3, f4) || !qJ.A(vy0, f5, f6)) {
                        v11 |= 2;
                    }
                    if(oI0.a(v9) == az1) {
                        v11 |= 4;
                    }
                    cursorAnchorInfo$Builder1.addCharacterBounds(v8, f3, f4, f5, f6, v11);
                }
            }
        }
        int v12 = Build.VERSION.SDK_INT;
        if(v12 >= 33 && z2) {
            Rc.a(cursorAnchorInfo$Builder1, vy1);
        }
        if(v12 >= 34 && z3) {
            Sc.a(cursorAnchorInfo$Builder1, oI0, vy0);
        }
        CursorAnchorInfo cursorAnchorInfo0 = cursorAnchorInfo$Builder1.build();
        ((InputMethodManager)((Mn)object0).getValue()).updateCursorAnchorInfo(n20, cursorAnchorInfo0);
        this.d = false;
    }
}

