import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

public final class Pj extends yc implements ie {
    public final Handler A;
    public final String B;
    public final boolean C;
    public final Pj D;
    private volatile Pj _immediate;

    public Pj(Handler handler0) {
        this(handler0, null, false);
    }

    public Pj(Handler handler0, String s, boolean z) {
        this.A = handler0;
        this.B = s;
        this.C = z;
        this._immediate = z ? this : null;
        Pj pj0 = this._immediate;
        if(pj0 == null) {
            pj0 = new Pj(handler0, s, true);
            this._immediate = pj0;
        }
        this.D = pj0;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Pj && ((Pj)object0).A == this.A;
    }

    @Override  // ie
    public final void f(long v, U7 u70) {
        Oj oj0 = new Oj(u70, this);
        if(v > 0x3FFFFFFFFFFFFFFFL) {
            v = 0x3FFFFFFFFFFFFFFFL;
        }
        if(this.A.postDelayed(oj0, v)) {
            u70.x(new N2(this, 11, oj0));
            return;
        }
        this.i(u70.D, oj0);
    }

    @Override  // yc
    public final void g(xc xc0, Runnable runnable0) {
        if(!this.A.post(runnable0)) {
            this.i(xc0, runnable0);
        }
    }

    // Deobfuscation rating: LOW(20)
    @Override  // yc
    public final boolean h() {
        return !this.C || !Jk.j(Looper.myLooper(), this.A.getLooper());
    }

    @Override
    public final int hashCode() {
        return System.identityHashCode(this.A);
    }

    public final void i(xc xc0, Runnable runnable0) {
        CancellationException cancellationException0 = new CancellationException("The task was rejected, the handler underlying the dispatcher \'" + this + "\' was closed");
        om om0 = (om)xc0.c(B1.T);
        if(om0 != null) {
            om0.a(cancellationException0);
        }
        Le.b.g(xc0, runnable0);
    }

    @Override  // yc
    public final String toString() {
        String s;
        Pj pj0 = Gr.a;
        if(this == pj0) {
            s = "Dispatchers.Main";
        }
        else {
            s = this == pj0.D ? "Dispatchers.Main.immediate" : null;
        }
        if(s == null) {
            s = this.B == null ? this.A.toString() : this.B;
            return this.C ? s + ".immediate" : s;
        }
        return s;
    }
}

