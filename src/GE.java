import android.app.Dialog;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.Window;
import java.util.UUID;

public final class Ge extends Dialog implements VA, dp {
    public final vi A;
    public final mu B;
    public Zi C;
    public De D;
    public final View E;
    public final Ce F;
    public final int G;
    public fp z;

    public Ge(Zi zi0, De de0, View view0, jn jn0, se se0, UUID uUID0) {
        Context context0 = view0.getContext();
        int v = Build.VERSION.SDK_INT;
        if(v < 0x1F) {
            de0.getClass();
        }
        super(new ContextThemeWrapper(context0, 0x7F0C0000), 0);  // style:DialogWindowTheme
        this.A = new vi(this);
        mu mu0 = new mu(new c2(5, this));
        this.B = mu0;
        this.C = zi0;
        this.D = de0;
        this.E = view0;
        Window window0 = this.getWindow();
        if(window0 == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.G = window0.getAttributes().softInputMode & 0xF0;
        window0.requestFeature(1);
        window0.setBackgroundDrawableResource(0x106000D);
        this.D.getClass();
        if(v >= 30) {
            nL.a(window0, true);
        }
        else {
            mL.a(window0, true);
        }
        Ce ce0 = new Ce(this.getContext(), window0);
        ce0.setTag(0x7F07002B, "Dialog:" + uUID0);  // id:compose_view_saveable_id_tag
        ce0.setClipChildren(false);
        ce0.setElevation(se0.O(8.0f));
        ce0.setOutlineProvider(new Fe(0));
        this.F = ce0;
        View view1 = window0.getDecorView();
        ViewGroup viewGroup0 = view1 instanceof ViewGroup ? ((ViewGroup)view1) : null;
        if(viewGroup0 != null) {
            Ge.d(viewGroup0);
        }
        this.setContentView(ce0);
        Ik.U(ce0, Ik.t(view0));
        ce0.setTag(0x7F07005A, Lk.z0(view0));  // id:view_tree_view_model_store_owner
        Jk.N(ce0, Jk.z(view0));
        this.g(this.C, this.D, jn0);
        nu nu0 = new nu(true, new X2(this, 1));
        fp fp0 = this.e();
        if(fp0.c != Yo.z) {
            ku ku0 = new ku(mu0, fp0, nu0);
            nu0.b.add(ku0);
            mu0.c();
            nu0.c = new lu(0, mu0, mu.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
        }
    }

    @Override  // VA
    public final UA a() {
        return (UA)this.A.d;
    }

    @Override  // android.app.Dialog
    public final void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.f();
        super.addContentView(view0, viewGroup$LayoutParams0);
    }

    @Override  // dp
    public final fp b() {
        return this.e();
    }

    public static void c(Ge ge0) {
        ge0.super.onBackPressed();
    }

    @Override  // android.app.Dialog
    public final void cancel() {
    }

    public static final void d(ViewGroup viewGroup0) {
        viewGroup0.setClipChildren(false);
        if(viewGroup0 instanceof Ce) {
            return;
        }
        int v1 = viewGroup0.getChildCount();
        for(int v = 0; v < v1; ++v) {
            View view0 = viewGroup0.getChildAt(v);
            ViewGroup viewGroup1 = view0 instanceof ViewGroup ? ((ViewGroup)view0) : null;
            if(viewGroup1 != null) {
                Ge.d(viewGroup1);
            }
        }
    }

    public final fp e() {
        fp fp0 = this.z;
        if(fp0 == null) {
            fp0 = new fp(this);
            this.z = fp0;
        }
        return fp0;
    }

    public final void f() {
        Ik.U(this.getWindow().getDecorView(), this);
        this.getWindow().getDecorView().setTag(0x7F070058, this);  // id:view_tree_on_back_pressed_dispatcher_owner
        Jk.N(this.getWindow().getDecorView(), this);
    }

    public final void g(Zi zi0, De de0, jn jn0) {
        this.C = zi0;
        this.D = de0;
        boolean z = G3.b(this.E);
        int v = 0;
        switch(C4.v(de0.c)) {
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
        this.getWindow().setFlags((z ? 0x2000 : 0xFFFFDFFF), 0x2000);
        int v1 = jn0.ordinal();
        if(v1 != 0) {
            if(v1 != 1) {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
            v = 1;
        }
        Ce ce0 = this.F;
        ce0.setLayoutDirection(v);
        boolean z1 = de0.d;
        if(z1 && !ce0.H) {
            Window window0 = this.getWindow();
            if(window0 != null) {
                window0.setLayout(-2, -2);
            }
        }
        ce0.H = z1;
        if(Build.VERSION.SDK_INT < 0x1F) {
            Window window1 = this.getWindow();
            if(window1 != null) {
                window1.setSoftInputMode(this.G);
            }
        }
    }

    @Override  // android.app.Dialog
    public final void onBackPressed() {
        this.B.a();
    }

    @Override  // android.app.Dialog
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(Build.VERSION.SDK_INT >= 33) {
            this.B.e = this.getOnBackInvokedDispatcher();
            this.B.b(this.B.g);
        }
        this.A.e(bundle0);
        this.e().d(Xo.ON_CREATE);
    }

    @Override  // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundle0 = super.onSaveInstanceState();
        this.A.f(bundle0);
        return bundle0;
    }

    @Override  // android.app.Dialog
    public final void onStart() {
        super.onStart();
        this.e().d(Xo.ON_RESUME);
    }

    @Override  // android.app.Dialog
    public final void onStop() {
        this.e().d(Xo.ON_DESTROY);
        this.z = null;
        super.onStop();
    }

    @Override  // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z = super.onTouchEvent(motionEvent0);
        if(z && this.D.b) {
            this.C.c();
        }
        return z;
    }

    @Override  // android.app.Dialog
    public final void setContentView(int v) {
        this.f();
        super.setContentView(v);
    }

    @Override  // android.app.Dialog
    public final void setContentView(View view0) {
        this.f();
        super.setContentView(view0);
    }

    @Override  // android.app.Dialog
    public final void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.f();
        super.setContentView(view0, viewGroup$LayoutParams0);
    }
}

