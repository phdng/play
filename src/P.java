import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

public abstract class P extends ViewGroup {
    public IBinder A;
    public hM B;
    public eb C;
    public boolean D;
    public boolean E;
    public WeakReference z;

    public P(Context context0) {
        this(context0, null, 0);
    }

    public P(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.addOnAttachStateChangeListener(new r2(1, this));
        Y9 y90 = new Y9(7);
        zx zx0 = (zx)this.getTag(0x7F070041);  // id:pooling_container_listener_holder_tag
        if(zx0 == null) {
            zx0 = new zx();
            this.setTag(0x7F070041, zx0);  // id:pooling_container_listener_holder_tag
        }
        zx0.a.add(y90);
    }

    public abstract void a(int arg1, cb arg2);

    @Override  // android.view.ViewGroup
    public final void addView(View view0) {
        this.b();
        super.addView(view0);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, int v) {
        this.b();
        super.addView(view0, v);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, int v, int v1) {
        this.b();
        super.addView(view0, v, v1);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.b();
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.b();
        super.addView(view0, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public final boolean addViewInLayout(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.b();
        return super.addViewInLayout(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public final boolean addViewInLayout(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0, boolean z) {
        this.b();
        return super.addViewInLayout(view0, v, viewGroup$LayoutParams0, z);
    }

    public final void b() {
        if(!this.D) {
            throw new UnsupportedOperationException("Cannot add views to " + this.getClass().getSimpleName() + "; only Compose content is supported");
        }
    }

    public final void c() {
        if(this.B == null) {
            try {
                this.D = true;
                this.B = kM.a(this, this.g(), new Ca(0xD8E40040, true, new O(0, this)));
                this.D = false;
            }
            catch(Throwable throwable0) {
                this.D = false;
                throw throwable0;
            }
        }
    }

    public abstract boolean d();

    public void e(boolean z, int v, int v1, int v2, int v3) {
        View view0 = this.getChildAt(0);
        if(view0 != null) {
            view0.layout(this.getPaddingLeft(), this.getPaddingTop(), v2 - v - this.getPaddingRight(), v3 - v1 - this.getPaddingBottom());
        }
    }

    public void f(int v, int v1) {
        View view0 = this.getChildAt(0);
        if(view0 == null) {
            super.onMeasure(v, v1);
            return;
        }
        int v2 = Math.max(0, View.MeasureSpec.getSize(v) - this.getPaddingLeft() - this.getPaddingRight());
        int v3 = Math.max(0, View.MeasureSpec.getSize(v1) - this.getPaddingTop() - this.getPaddingBottom());
        view0.measure(View.MeasureSpec.makeMeasureSpec(v2, View.MeasureSpec.getMode(v)), View.MeasureSpec.makeMeasureSpec(v3, View.MeasureSpec.getMode(v1)));
        int v4 = view0.getMeasuredWidth();
        int v5 = this.getPaddingLeft();
        int v6 = this.getPaddingRight();
        int v7 = view0.getMeasuredHeight();
        int v8 = this.getPaddingTop();
        this.setMeasuredDimension(v6 + (v5 + v4), this.getPaddingBottom() + (v8 + v7));
    }

    public final eb g() {
        X3 x30;
        xc xc0;
        eb eb0 = this.C;
        if(eb0 == null) {
            eb0 = ZL.b(this);
            if(eb0 == null) {
                for(ViewParent viewParent0 = this.getParent(); eb0 == null && viewParent0 instanceof View; viewParent0 = viewParent0.getParent()) {
                    eb0 = ZL.b(((View)viewParent0));
                }
            }
            eb eb1 = null;
            if(eb0 == null) {
                eb0 = null;
            }
            else {
                eb eb2 = !(eb0 instanceof Ry) || ((Ly)((Ry)eb0).r.getValue()).compareTo(Ly.A) > 0 ? eb0 : null;
                if(eb2 != null) {
                    this.z = new WeakReference(eb2);
                }
            }
            if(eb0 == null) {
                WeakReference weakReference0 = this.z;
                if(weakReference0 == null) {
                    eb0 = null;
                }
                else {
                    eb0 = (eb)weakReference0.get();
                    if(eb0 == null || eb0 instanceof Ry && ((Ly)((Ry)eb0).r.getValue()).compareTo(Ly.A) <= 0) {
                        eb0 = null;
                    }
                }
                if(eb0 == null) {
                    if(!this.isAttachedToWindow()) {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                    ViewParent viewParent1 = this.getParent();
                    View view0 = this;
                    while(viewParent1 instanceof View && ((View)viewParent1).getId() != 0x1020002) {
                        ViewParent viewParent2 = ((View)viewParent1).getParent();
                        view0 = (View)viewParent1;
                        viewParent1 = viewParent2;
                    }
                    eb eb3 = ZL.b(view0);
                    if(eb3 == null) {
                        ((PL)RL.a.get()).getClass();
                        Hg hg0 = Hg.z;
                        if(Looper.myLooper() == Looper.getMainLooper()) {
                            xc0 = (xc)V3.K.getValue();
                            goto label_42;
                        }
                        else {
                            xc0 = (xc)V3.L.get();
                            if(xc0 == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        label_42:
                            xc xc1 = xc0.q(hg0);
                            ts ts0 = (ts)xc1.c(B1.V);
                            if(ts0 == null) {
                                x30 = null;
                            }
                            else {
                                x30 = new X3(ts0);
                                synchronized(((cn)x30.B).a) {
                                    ((cn)x30.B).d = false;
                                }
                            }
                            az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
                            us us0 = (us)xc1.c(B1.W);
                            if(us0 == null) {
                                us0 = new vs();
                                az0.z = us0;
                            }
                            if(x30 != null) {
                                hg0 = x30;
                            }
                            xc xc2 = xc1.q(hg0).q(us0);
                            Ry ry0 = new Ry(xc2);
                            synchronized(ry0.b) {
                                ry0.q = true;
                            }
                            Ob ob0 = Lm.c(xc2);
                            dp dp0 = Ik.t(view0);
                            fp fp0 = dp0 == null ? null : dp0.b();
                            if(fp0 == null) {
                                throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view0).toString());
                            }
                            view0.addOnAttachStateChangeListener(new SL(view0, ry0));
                            fp0.a(new WL(ob0, x30, ry0, az0, view0));
                            view0.setTag(0x7F070026, ry0);  // id:androidx_compose_ui_view_composition_context
                            Pj pj0 = new Pj(view0.getHandler(), "windowRecomposer cleanup", false);
                            QL qL0 = new QL(ry0, view0, null);
                            view0.addOnAttachStateChangeListener(new r2(2, qJ.O(() -> Hg.z, pj0.D, 0, qL0, 2)));
                            eb0 = ry0;
                        }
                    }
                    else {
                        if(!(eb3 instanceof Ry)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        eb0 = (Ry)eb3;
                    }
                    if(((Ly)eb0.r.getValue()).compareTo(Ly.A) > 0) {
                        eb1 = eb0;
                    }
                    if(eb1 != null) {
                        this.z = new WeakReference(eb1);
                        return eb0;
                    }
                }
            }
        }
        return eb0;
    }

    public final void h(eb eb0) {
        if(this.C != eb0) {
            this.C = eb0;
            if(eb0 != null) {
                this.z = null;
            }
            hM hM0 = this.B;
            if(hM0 != null) {
                hM0.e();
                this.B = null;
                if(this.isAttachedToWindow()) {
                    this.c();
                }
            }
        }
    }

    // Deobfuscation rating: LOW(20)
    @Override  // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.E || super.isTransitionGroup();
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IBinder iBinder0 = this.getWindowToken();
        if(this.A != iBinder0) {
            this.A = iBinder0;
            this.z = null;
        }
        if(this.d()) {
            this.c();
        }
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.e(z, v, v1, v2, v3);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.c();
        this.f(v, v1);
    }

    @Override  // android.view.View
    public final void onRtlPropertiesChanged(int v) {
        View view0 = this.getChildAt(0);
        if(view0 != null) {
            view0.setLayoutDirection(v);
        }
    }

    @Override  // android.view.ViewGroup
    public final void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.E = true;
    }

    @Override  // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

