import android.os.Build.VERSION;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.WindowInsets;

public final class Bl implements View.OnAttachStateChangeListener, du, Runnable {
    public final int A;
    public final NL B;
    public boolean C;
    public boolean D;
    public ML E;
    public WindowInsets z;

    public Bl(NL nL0) {
        this.A = !nL0.r;
        this.B = nL0;
    }

    public final ML a(View view0, ML mL0) {
        this.E = mL0;
        NL nL0 = this.B;
        nL0.getClass();
        JL jL0 = mL0.a;
        Dl dl0 = pl.Q(jL0.f(8));
        nL0.p.f(dl0);
        if(this.C) {
            if(Build.VERSION.SDK_INT == 30) {
                view0.post(this);
                return nL0.r ? ML.b : mL0;
            }
        }
        else if(!this.D) {
            Dl dl1 = pl.Q(jL0.f(8));
            nL0.q.f(dl1);
            NL.a(nL0, mL0);
        }
        return nL0.r ? ML.b : mL0;
    }

    public final void b(yL yL0) {
        this.C = false;
        this.D = false;
        ML mL0 = this.E;
        if(yL0.a.a() != 0L && mL0 != null) {
            this.B.getClass();
            Dl dl0 = pl.Q(mL0.a.f(8));
            this.B.q.f(dl0);
            Dl dl1 = pl.Q(mL0.a.f(8));
            this.B.p.f(dl1);
            NL.a(this.B, mL0);
        }
        this.E = null;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view0) {
        view0.requestApplyInsets();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view0) {
    }

    @Override
    public final void run() {
        if(this.C) {
            this.C = false;
            this.D = false;
            ML mL0 = this.E;
            if(mL0 != null) {
                this.B.getClass();
                Dl dl0 = pl.Q(mL0.a.f(8));
                this.B.q.f(dl0);
                NL.a(this.B, mL0);
                this.E = null;
            }
        }
    }
}

