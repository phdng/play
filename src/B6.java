import java.util.concurrent.locks.LockSupport;

public final class B6 extends Q {
    public final Thread C;
    public final eh D;

    public B6(xc xc0, Thread thread0, eh eh0) {
        super(xc0, true);
        this.C = thread0;
        this.D = eh0;
    }

    @Override  // xm
    public final void w(Object object0) {
        Thread thread0 = this.C;
        if(!Jk.j(Thread.currentThread(), thread0)) {
            LockSupport.unpark(thread0);
        }
    }
}

