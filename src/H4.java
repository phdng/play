import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.a;
import java.util.Arrays;

public abstract class h4 extends ViewGroup implements Qa, sv {
    public final View A;
    public final rv B;
    public bn C;
    public boolean D;
    public final bn E;
    public bn F;
    public js G;
    public final N2 H;
    public se I;
    public final H1 J;
    public dp K;
    public VA L;
    public final g4 M;
    public final g4 N;
    public final xz O;
    public final int[] P;
    public int Q;
    public int R;
    public final Qm S;
    public boolean T;
    public final a U;
    public static final int V;
    public final X4 z;

    public h4(Context context0, eb eb0, int v, X4 x40, View view0, rv rv0) {
        super(context0);
        this.z = x40;
        this.A = view0;
        this.B = rv0;
        if(eb0 != null) {
            this.setTag(0x7F070026, eb0);  // id:androidx_compose_ui_view_composition_context
        }
        this.setSaveFromParentEnabled(false);
        this.addView(view0);
        this.C = o1.O;
        this.E = o1.N;
        this.F = o1.M;
        this.G = gs.a;
        this.I = new te(1.0f, 1.0f);
        this.M = new g4(this, 1);
        this.N = new g4(this, 0);
        this.P = new int[2];
        this.Q = 0x80000000;
        this.R = 0x80000000;
        this.S = new Qm(7);
        a a0 = new a(3, 0, false);
        a0.I = this;
        js js0 = uC.a(androidx.compose.ui.input.nestedscroll.a.a(x40), true, g2.K);
        xx xx0 = new xx();
        xx0.a = new b4(this, 1);
        xz xz0 = new xz();  // initializer: Ljava/lang/Object;-><init>()V
        xz xz1 = xx0.b;
        if(xz1 != null) {
            xz1.z = null;
        }
        xx0.b = xz0;
        xz0.z = xx0;
        this.O = xz0;
        js js1 = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(js0.d(xx0), new d4(this, a0, this)), new a4(this, a0, 2));
        a0.W(this.G.d(js1));
        this.H = new N2(a0, 4, js1);
        a0.T(this.I);
        this.J = new H1(3, a0);
        a0.b0 = new a4(this, a0, 0);
        a0.c0 = new b4(this, 0);
        a0.V(new c4(this, a0));
        this.U = a0;
    }

    @Override  // sv
    public final boolean R() {
        return this.isAttachedToWindow();
    }

    @Override  // Qa
    public final void a() {
        ((Zi)this.E).c();
        this.removeAllViewsInLayout();
    }

    @Override  // Qa
    public final void b() {
        View view0 = this.A;
        if(view0.getParent() != this) {
            this.addView(view0);
            return;
        }
        ((Zi)this.E).c();
    }

    @Override  // Qa
    public final void c() {
        ((Zi)this.F).c();
    }

    public static final int d(h4 h40, int v, int v1, int v2) {
        h40.getClass();
        if(v2 < 0 && v != v1) {
            if(v2 == -2 && v1 != 0x7FFFFFFF) {
                return View.MeasureSpec.makeMeasureSpec(v1, 0x80000000);
            }
            return v2 != -1 || v1 == 0x7FFFFFFF ? 0 : View.MeasureSpec.makeMeasureSpec(v1, 0x40000000);
        }
        return View.MeasureSpec.makeMeasureSpec(Lk.m0(v2, v, v1), 0x40000000);
    }

    @Override  // android.view.ViewGroup
    public final boolean gatherTransparentRegion(Region region0) {
        if(region0 == null) {
            return true;
        }
        this.getLocationInWindow(this.P);
        int v = this.P[0];
        int v1 = this.P[1];
        int v2 = this.getWidth();
        int v3 = this.P[1];
        region0.op(v, v1, v2 + v, this.getHeight() + v3, Region.Op.DIFFERENCE);
        return true;
    }

    @Override  // android.view.ViewGroup
    public final CharSequence getAccessibilityClassName() {
        return this.getClass().getName();
    }

    @Override  // android.view.View
    public final ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.A.getLayoutParams();
        return viewGroup$LayoutParams0 == null ? new ViewGroup.LayoutParams(-1, -1) : viewGroup$LayoutParams0;
    }

    @Override  // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        this.S.getClass();
        return 0;
    }

    @Override  // android.view.ViewGroup
    public final ViewParent invalidateChildInParent(int[] arr_v, Rect rect0) {
        super.invalidateChildInParent(arr_v, rect0);
        if(this.T) {
            c2 c20 = new c2(2, this.N);
            this.A.postOnAnimation(c20);
            return null;
        }
        this.U.w();
        return null;
    }

    @Override  // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.A.isNestedScrollingEnabled();
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M.c();
    }

    @Override  // android.view.ViewGroup
    public final void onDescendantInvalidated(View view0, View view1) {
        super.onDescendantInvalidated(view0, view1);
        if(this.T) {
            c2 c20 = new c2(2, this.N);
            this.A.postOnAnimation(c20);
            return;
        }
        this.U.w();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        int v7;
        super.onDetachedFromWindow();
        if(!this.isAttachedToWindow()) {
            throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
        }
        BE bE0 = (BE)((n2)this.B).W.b;
        synchronized(bE0.f) {
            bt bt1 = bE0.f;
            int v1 = bt1.B;
            int v2 = 0;
            int v3 = 0;
            while(v2 < v1) {
                AE aE0 = (AE)bt1.z[v2];
                Qs qs0 = (Qs)aE0.f.g(this);
                if(qs0 == null) {
                    v7 = v2;
                }
                else {
                    Object[] arr_object = qs0.b;
                    int[] arr_v = qs0.c;
                    long[] arr_v1 = qs0.a;
                    int v4 = arr_v1.length - 2;
                    if(v4 >= 0) {
                        int v5 = 0;
                        while(true) {
                            long v6 = arr_v1[v5];
                            v7 = v2;
                            if((~v6 << 7 & v6 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_35;
                            }
                            int v8 = 8 - (~(v5 - v4) >>> 0x1F);
                            for(int v9 = 0; v9 < v8; ++v9) {
                                if((v6 & 0xFFL) < 0x80L) {
                                    int v10 = (v5 << 3) + v9;
                                    Object object0 = arr_object[v10];
                                    int v11 = arr_v[v10];
                                    aE0.d(this, object0);
                                }
                                v6 >>= 8;
                            }
                            if(v8 == 8) {
                            label_35:
                                if(v5 != v4) {
                                    ++v5;
                                    v2 = v7;
                                    continue;
                                }
                            }
                            break;
                        }
                    }
                    else {
                        v7 = v2;
                    }
                }
                if(aE0.f.e == 0) {
                    ++v3;
                }
                else if(v3 > 0) {
                    bt1.z[v7 - v3] = bt1.z[v7];
                }
                v2 = v7 + 1;
            }
            int v12 = v1 - v3;
            Arrays.fill(bt1.z, v12, v1, null);
            bt1.B = v12;
        }
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.A.layout(0, 0, v2 - v, v3 - v1);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        View view0 = this.A;
        if(view0.getParent() != this) {
            this.setMeasuredDimension(View.MeasureSpec.getSize(v), View.MeasureSpec.getSize(v1));
            return;
        }
        if(view0.getVisibility() == 8) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        view0.measure(v, v1);
        this.setMeasuredDimension(view0.getMeasuredWidth(), view0.getMeasuredHeight());
        this.Q = v;
        this.R = v1;
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(!this.A.isNestedScrollingEnabled()) {
            return false;
        }
        long v = Lk.d(f * -1.0f, f1 * -1.0f);
        qJ.O(this.z.h(), null, 0, new e4(z, this, v, null), 3);
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedPreFling(View view0, float f, float f1) {
        if(!this.A.isNestedScrollingEnabled()) {
            return false;
        }
        qJ.O(this.z.h(), null, 0, new f4(this, Lk.d(f * -1.0f, f1 * -1.0f), null), 3);
        return false;
    }

    @Override  // android.view.View
    public final void onWindowVisibilityChanged(int v) {
        super.onWindowVisibilityChanged(v);
    }

    @Override  // android.view.ViewGroup
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        xz xz0 = this.O;
        if(xz0 != null) {
            xz0.n(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override  // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}

