import android.animation.ValueAnimator;
import android.view.View;

public final class Oj implements Runnable {
    public Object A;
    public final Object B;
    public final int z;

    public Oj(U7 u70, Pj pj0) {
        this.z = 0;
        super();
        this.A = u70;
        this.B = pj0;
    }

    public Oj(View view0, yL yL0, G7 g70, ValueAnimator valueAnimator0) {
        this.z = 2;
        super();
        this.A = view0;
        this.B = valueAnimator0;
    }

    public Oj(hp hp0, Runnable runnable0) {
        this.z = 1;
        super();
        this.B = hp0;
        this.A = runnable0;
    }

    @Override
    public final void run() {
        switch(this.z) {
            case 0: {
                ((U7)this.A).F(((Pj)this.B));
                return;
            }
            case 1: {
                int v = 0;
                while(true) {
                    try {
                        ((Runnable)this.A).run();
                    }
                    catch(Throwable throwable0) {
                        Wl.D(Hg.z, throwable0);
                    }
                    hp hp0 = (hp)this.B;
                    Runnable runnable0 = hp0.i();
                    if(runnable0 == null) {
                        break;
                    }
                    this.A = runnable0;
                    ++v;
                    if(v >= 16) {
                        QJ.A.g(hp0, this);
                        return;
                    }
                }
                return;
            }
            default: {
                uL.g(((View)this.A));
                ((ValueAnimator)this.B).start();
            }
        }
    }
}

