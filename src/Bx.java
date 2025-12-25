import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.KeyEvent.DispatcherState;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.view.WindowManager;
import java.util.UUID;

public final class Bx extends P {
    public Zi F;
    public Dx G;
    public final View H;
    public final Qm I;
    public final WindowManager J;
    public final WindowManager.LayoutParams K;
    public Kj L;
    public final Wv M;
    public final Wv N;
    public Ml O;
    public final we P;
    public final Rect Q;
    public final BE R;
    public final Wv S;
    public boolean T;
    public final int[] U;

    public Bx(Zi zi0, Dx dx0, View view0, se se0, Kj kj0, UUID uUID0) {
        Qm qm0 = Build.VERSION.SDK_INT >= 29 ? new Cx(20) : new Qm(20);  // initializer: LQm;-><init>(I)V
        super(view0.getContext());
        this.F = zi0;
        this.G = dx0;
        this.H = view0;
        this.I = qm0;
        this.J = (WindowManager)view0.getContext().getSystemService("window");
        WindowManager.LayoutParams windowManager$LayoutParams0 = new WindowManager.LayoutParams();
        windowManager$LayoutParams0.gravity = 0x800033;
        windowManager$LayoutParams0.flags = windowManager$LayoutParams0.flags & 0xFF7D7FE7 | 0x40000;
        windowManager$LayoutParams0.type = 1002;
        windowManager$LayoutParams0.token = view0.getApplicationWindowToken();
        windowManager$LayoutParams0.width = -2;
        windowManager$LayoutParams0.height = -2;
        windowManager$LayoutParams0.format = -3;
        windowManager$LayoutParams0.setTitle("Pop-Up Window");
        this.K = windowManager$LayoutParams0;
        this.L = kj0;
        this.M = ol.G(null, B1.j0);
        this.N = ol.G(null, B1.j0);
        this.P = ol.n(new K(26, this));
        this.Q = new Rect();
        this.R = new BE(new D3(this, 2));
        this.setId(0x1020002);
        Ik.U(this, Ik.t(view0));
        this.setTag(0x7F07005A, Lk.z0(view0));  // id:view_tree_view_model_store_owner
        Jk.N(this, Jk.z(view0));
        this.setTag(0x7F07002B, "Popup:" + uUID0);  // id:compose_view_saveable_id_tag
        this.setClipChildren(false);
        this.setElevation(se0.O(8.0f));
        this.setOutlineProvider(new Fe(1));
        this.S = ol.G(Ea.a, B1.j0);
        this.U = new int[2];
    }

    @Override  // P
    public final void a(int v, cb cb0) {
        cb0.W(-857613600);
        ((dj)this.S.getValue()).k(cb0, 0);
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Ua(v, 5, this);
        }
    }

    @Override  // P
    public final boolean d() {
        return this.T;
    }

    @Override  // android.view.ViewGroup
    public final boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(keyEvent0.getKeyCode() != 4 || !this.G.b || this.getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent0);
        }
        if(keyEvent0.getAction() == 0 && keyEvent0.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyEvent$DispatcherState0 = this.getKeyDispatcherState();
            if(keyEvent$DispatcherState0 != null) {
                keyEvent$DispatcherState0.startTracking(keyEvent0, this);
            }
            return true;
        }
        if(keyEvent0.getAction() == 1) {
            KeyEvent.DispatcherState keyEvent$DispatcherState1 = this.getKeyDispatcherState();
            if(keyEvent$DispatcherState1 != null && keyEvent$DispatcherState1.isTracking(keyEvent0) && !keyEvent0.isCanceled()) {
                Zi zi0 = this.F;
                if(zi0 != null) {
                    zi0.c();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent0);
    }

    @Override  // P
    public final void e(boolean z, int v, int v1, int v2, int v3) {
        super.e(z, v, v1, v2, v3);
        this.G.getClass();
        View view0 = this.getChildAt(0);
        if(view0 == null) {
            return;
        }
        this.K.width = view0.getMeasuredWidth();
        this.K.height = view0.getMeasuredHeight();
        this.I.getClass();
        this.J.updateViewLayout(this, this.K);
    }

    @Override  // P
    public final void f(int v, int v1) {
        this.G.getClass();
        float f = this.getContext().getResources().getDisplayMetrics().density;
        int v2 = View.MeasureSpec.makeMeasureSpec(Pr.z(((float)this.getContext().getResources().getConfiguration().screenWidthDp) * f), 0x80000000);
        float f1 = this.getContext().getResources().getDisplayMetrics().density;
        super.f(v2, View.MeasureSpec.makeMeasureSpec(Pr.z(((float)this.getContext().getResources().getConfiguration().screenHeightDp) * f1), 0x80000000));
    }

    public final void i(Zi zi0, Dx dx0, jn jn0) {
        this.F = zi0;
        dx0.getClass();
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.K;
        this.G = dx0;
        windowManager$LayoutParams0.flags = dx0.a ? windowManager$LayoutParams0.flags & -9 : windowManager$LayoutParams0.flags | 8;
        Qm qm0 = this.I;
        qm0.getClass();
        WindowManager windowManager0 = this.J;
        windowManager0.updateViewLayout(this, windowManager$LayoutParams0);
        boolean z = G3.b(this.H);
        int v = 0;
        switch(C4.v(dx0.d)) {
            case 0: {
                break;
            }
            case 1: {
                z = true;
                break;
            }
            case 2: {
                z = false;
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        windowManager$LayoutParams0.flags = z ? windowManager$LayoutParams0.flags | 0x2000 : windowManager$LayoutParams0.flags & 0xFFFFDFFF;
        qm0.getClass();
        windowManager0.updateViewLayout(this, windowManager$LayoutParams0);
        windowManager$LayoutParams0.flags = dx0.f ? windowManager$LayoutParams0.flags & 0xFFFFFDFF : windowManager$LayoutParams0.flags | 0x200;
        qm0.getClass();
        windowManager0.updateViewLayout(this, windowManager$LayoutParams0);
        int v1 = jn0.ordinal();
        if(v1 != 0) {
            if(v1 != 1) {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
            v = 1;
        }
        super.setLayoutDirection(v);
    }

    public final void j() {
        in in0 = (in)this.N.getValue();
        if(in0 == null) {
            return;
        }
        long v = in0.x();
        long v1 = in0.n(Wt.b);
        long v2 = ol.b(Pr.z(Wt.d(v1)), Pr.z(Wt.e(v1)));
        Ml ml0 = new Ml(((int)(v2 >> 0x20)), ((int)(v2 & 0xFFFFFFFFL)), ((int)(v >> 0x20)) + ((int)(v2 >> 0x20)), ((int)(v & 0xFFFFFFFFL)) + ((int)(v2 & 0xFFFFFFFFL)));
        if(!ml0.equals(this.O)) {
            this.O = ml0;
            this.k();
        }
    }

    public final void k() {
        Ml ml0 = this.O;
        if(ml0 == null) {
            return;
        }
        Pl pl0 = (Pl)this.M.getValue();
        if(pl0 != null) {
            Qm qm0 = this.I;
            qm0.getClass();
            this.H.getWindowVisibleDisplayFrame(this.Q);
            long v = ((long)(this.Q.bottom - this.Q.top)) & 0xFFFFFFFFL | ((long)(this.Q.right - this.Q.left)) << 0x20;
            Zy zy0 = new Zy();  // initializer: Ljava/lang/Object;-><init>()V
            zy0.z = Il.b;
            Ax ax0 = new Ax(zy0, this, ml0, v, pl0.a);
            this.R.c(this, ni.X, ax0);
            WindowManager.LayoutParams windowManager$LayoutParams0 = this.K;
            windowManager$LayoutParams0.x = (int)(zy0.z >> 0x20);
            windowManager$LayoutParams0.y = (int)(zy0.z & 0xFFFFFFFFL);
            if(this.G.e) {
                qm0.m(this, ((int)(v >> 0x20)), ((int)(v & 0xFFFFFFFFL)));
            }
            this.J.updateViewLayout(this, windowManager$LayoutParams0);
        }
    }

    @Override  // P
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R.d();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BE bE0 = this.R;
        l1 l10 = bE0.g;
        if(l10 != null) {
            l10.a();
        }
        bE0.b();
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        if(!this.G.c) {
            return super.onTouchEvent(motionEvent0);
        }
        if(motionEvent0 != null && motionEvent0.getAction() == 0 && (motionEvent0.getX() < 0.0f || motionEvent0.getX() >= ((float)this.getWidth()) || motionEvent0.getY() < 0.0f || motionEvent0.getY() >= ((float)this.getHeight()))) {
            Zi zi0 = this.F;
            if(zi0 != null) {
                zi0.c();
            }
            return true;
        }
        if(motionEvent0 != null && motionEvent0.getAction() == 4) {
            Zi zi1 = this.F;
            if(zi1 != null) {
                zi1.c();
            }
            return true;
        }
        return super.onTouchEvent(motionEvent0);
    }

    @Override  // android.view.View
    public final void setLayoutDirection(int v) {
    }
}

