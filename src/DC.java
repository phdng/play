import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

public final class Dc implements Closeable, Executor {
    public final int A;
    public final long B;
    public final String C;
    public final wj D;
    public final wj E;
    public final yz F;
    public static final AtomicLongFieldUpdater G;
    public static final AtomicLongFieldUpdater H;
    public static final AtomicIntegerFieldUpdater I;
    public static final yg J;
    private volatile int _isTerminated;
    private volatile long controlState;
    private volatile long parkedWorkersStack;
    public final int z;

    static {
        Dc.G = AtomicLongFieldUpdater.newUpdater(Dc.class, "parkedWorkersStack");
        Dc.H = AtomicLongFieldUpdater.newUpdater(Dc.class, "controlState");
        Dc.I = AtomicIntegerFieldUpdater.newUpdater(Dc.class, "_isTerminated");
        Dc.J = new yg("NOT_IN_STACK", 1);
    }

    public Dc(int v, int v1, long v2, String s) {
        this.z = v;
        this.A = v1;
        this.B = v2;
        this.C = s;
        if(v < 1) {
            throw new IllegalArgumentException(("Core pool size " + v + " should be at least 1").toString());
        }
        if(v1 < v) {
            throw new IllegalArgumentException(("Max pool size " + v1 + " should be greater than or equals to core pool size " + v).toString());
        }
        if(v1 > 0x1FFFFE) {
            throw new IllegalArgumentException(("Max pool size " + v1 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if(v2 <= 0L) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + v2 + " must be positive").toString());
        }
        this.D = new wj();  // initializer: LLp;-><init>()V
        this.E = new wj();  // initializer: LLp;-><init>()V
        this.F = new yz((v + 1) * 2);
        this.controlState = ((long)v) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        Cc cc0;
        int v1;
        AtomicLongFieldUpdater atomicLongFieldUpdater0;
        synchronized(this.F) {
            if(Dc.I.get(this) == 0) {
                goto label_5;
            }
            else {
                goto label_3;
            }
            goto label_6;
        }
    label_3:
        boolean z = true;
        goto label_6;
    label_5:
        z = false;
    label_6:
        if(z) {
            return -1;
        }
        atomicLongFieldUpdater0 = Dc.H;
        long v = atomicLongFieldUpdater0.get(this);
        v1 = ((int)(v & 0x1FFFFFL)) - ((int)((v & 0x3FFFFE00000L) >> 21)) >= 0 ? ((int)(v & 0x1FFFFFL)) - ((int)((v & 0x3FFFFE00000L) >> 21)) : 0;
        if(v1 >= this.z) {
            return 0;
        }
        if(((int)(v & 0x1FFFFFL)) >= this.A) {
            return 0;
        }
        int v2 = ((int)(atomicLongFieldUpdater0.get(this) & 0x1FFFFFL)) + 1;
        if(v2 <= 0 || this.F.b(v2) != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        cc0 = new Cc(this, v2);
        this.F.c(v2, cc0);
        if(v2 != ((int)(0x1FFFFFL & atomicLongFieldUpdater0.incrementAndGet(this)))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        cc0.start();
        return v1 + 1;
    }

    public final void b(Runnable runnable0, WG wG0, boolean z) {
        VG vG0;
        YG.f.getClass();
        long v = System.nanoTime();
        if(runnable0 instanceof VG) {
            vG0 = (VG)runnable0;
            vG0.z = v;
            vG0.A = wG0;
        }
        else {
            vG0 = new XG(runnable0, v, wG0);
        }
        boolean z1 = false;
        boolean z2 = vG0.A.a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater0 = Dc.H;
        long v1 = z2 ? atomicLongFieldUpdater0.addAndGet(this, 0x200000L) : 0L;
        Thread thread0 = Thread.currentThread();
        Cc cc0 = thread0 instanceof Cc ? ((Cc)thread0) : null;
        if(cc0 == null || !Jk.j(cc0.G, this)) {
            cc0 = null;
        }
        if(cc0 != null && (cc0.B != 5 && (vG0.A.a != 0 || cc0.B != 2))) {
            cc0.F = true;
            cM cM0 = cc0.z;
            if(z) {
                vG0 = cM0.a(vG0);
            }
            else {
                cM0.getClass();
                VG vG1 = (VG)cM.b.getAndSet(cM0, vG0);
                vG0 = vG1 == null ? null : cM0.a(vG1);
            }
        }
        if(vG0 != null && !(vG0.A.a == 1 ? this.E.a(vG0) : this.D.a(vG0))) {
            throw new RejectedExecutionException(C4.n(new StringBuilder(), this.C, " was terminated"));
        }
        if(z && cc0 != null) {
            z1 = true;
        }
        if(!z2) {
            if(z1) {
                return;
            }
            if(!this.f() && !this.e(atomicLongFieldUpdater0.get(this))) {
                this.f();
            }
        }
        else if(!z1 && !this.f() && !this.e(v1)) {
            this.f();
        }
    }

    public static void c(Dc dc0, Runnable runnable0, boolean z, int v) {
        WG wG0 = YG.g;
        if((v & 4) != 0) {
            z = false;
        }
        dc0.b(runnable0, wG0, z);
    }

    @Override
    public final void close() {
        VG vG3;
        if(Dc.I.compareAndSet(this, 0, 1)) {
            Thread thread0 = Thread.currentThread();
            Cc cc0 = thread0 instanceof Cc ? ((Cc)thread0) : null;
            if(cc0 == null || !Jk.j(cc0.G, this)) {
                cc0 = null;
            }
            synchronized(this.F) {
                long v1 = Dc.H.get(this);
            }
            if(1 <= ((int)(v1 & 0x1FFFFFL))) {
                for(int v2 = 1; true; ++v2) {
                    Cc cc1 = (Cc)this.F.b(v2);
                    if(cc1 != cc0) {
                        while(cc1.isAlive()) {
                            LockSupport.unpark(cc1);
                            cc1.join(10000L);
                        }
                        cM cM0 = cc1.z;
                        wj wj0 = this.E;
                        cM0.getClass();
                        VG vG0 = (VG)cM.b.getAndSet(cM0, null);
                        if(vG0 != null) {
                            wj0.a(vG0);
                        }
                        VG vG1;
                        while((vG1 = cM0.b()) != null) {
                            wj0.a(vG1);
                        }
                    }
                    if(v2 == ((int)(v1 & 0x1FFFFFL))) {
                        break;
                    }
                }
            }
            this.E.b();
            this.D.b();
            while(true) {
                if(cc0 != null) {
                    VG vG2 = cc0.a(true);
                    if(vG2 != null) {
                        vG3 = vG2;
                        goto label_45;
                    }
                }
                VG vG4 = (VG)this.D.d();
                if(vG4 == null) {
                    vG3 = (VG)this.E.d();
                    if(vG3 != null) {
                        goto label_45;
                    }
                    break;
                }
                else {
                    vG3 = vG4;
                }
                try {
                label_45:
                    vG3.run();
                }
                catch(Throwable throwable0) {
                    Thread thread1 = Thread.currentThread();
                    thread1.getUncaughtExceptionHandler().uncaughtException(thread1, throwable0);
                }
            }
            if(cc0 != null) {
                cc0.h(5);
            }
            Dc.G.set(this, 0L);
            Dc.H.set(this, 0L);
        }
    }

    public final void d(Cc cc0, int v, int v1) {
        do {
            long v2 = Dc.G.get(this);
            int v3 = (int)(0x1FFFFFL & v2);
            if(v3 == v) {
                if(v1 == 0) {
                    for(Object object0 = cc0.c(); true; object0 = ((Cc)object0).c()) {
                        if(object0 == Dc.J) {
                            v3 = -1;
                            break;
                        }
                        if(object0 == null) {
                            v3 = 0;
                            break;
                        }
                        int v4 = ((Cc)object0).b();
                        if(v4 != 0) {
                            v3 = v4;
                            break;
                        }
                    }
                }
                else {
                    v3 = v1;
                }
            }
        }
        while(v3 < 0 || !Dc.G.compareAndSet(this, v2, ((long)v3) | v2 + 0x200000L & 0xFFFFFFFFFFE00000L));
    }

    public final boolean e(long v) {
        int v1 = this.z;
        if((((int)(0x1FFFFFL & v)) - ((int)((v & 0x3FFFFE00000L) >> 21)) >= 0 ? ((int)(0x1FFFFFL & v)) - ((int)((v & 0x3FFFFE00000L) >> 21)) : 0) < v1) {
            int v2 = this.a();
            if(v2 == 1 && v1 > 1) {
                this.a();
            }
            return v2 > 0;
        }
        return false;
    }

    @Override
    public final void execute(Runnable runnable0) {
        Dc.c(this, runnable0, false, 6);
    }

    public final boolean f() {
        int v1;
        Object object0;
    alab1:
        while(true) {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = Dc.G;
                long v = atomicLongFieldUpdater0.get(this);
                Cc cc0 = (Cc)this.F.b(((int)(0x1FFFFFL & v)));
                if(cc0 == null) {
                    cc0 = null;
                }
                else {
                    object0 = cc0.c();
                label_7:
                    yg yg0 = Dc.J;
                    if(object0 == yg0) {
                        v1 = -1;
                    }
                    else if(object0 == null) {
                        v1 = 0;
                    }
                    else {
                        int v2 = ((Cc)object0).b();
                        if(v2 == 0) {
                            break alab1;
                        }
                        else {
                            v1 = v2;
                        }
                    }
                    if(v1 >= 0 && atomicLongFieldUpdater0.compareAndSet(this, v, v + 0x200000L & 0xFFFFFFFFFFE00000L | ((long)v1))) {
                        cc0.g(yg0);
                        goto label_21;
                    }
                    break;
                }
            label_21:
                if(cc0 == null) {
                    return false;
                }
                if(!Cc.H.compareAndSet(cc0, -1, 0)) {
                    break;
                }
                LockSupport.unpark(cc0);
                return true;
            }
        }
        object0 = ((Cc)object0).c();
        goto label_7;
    }

    @Override
    public final String toString() {
        ArrayList arrayList0 = new ArrayList();
        yz yz0 = this.F;
        int v = yz0.a();
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        for(int v6 = 1; v6 < v; ++v6) {
            Cc cc0 = (Cc)yz0.b(v6);
            if(cc0 != null) {
                cc0.z.getClass();
                int v7 = cM.b.get(cc0.z) == null ? cM.c.get(cc0.z) - cM.d.get(cc0.z) : cM.c.get(cc0.z) - cM.d.get(cc0.z) + 1;
                switch(C4.v(cc0.B)) {
                    case 0: {
                        ++v1;
                        arrayList0.add(v7 + 'c');
                        break;
                    }
                    case 1: {
                        ++v2;
                        arrayList0.add(v7 + 'b');
                        break;
                    }
                    case 2: {
                        ++v3;
                        break;
                    }
                    case 3: {
                        ++v4;
                        if(v7 > 0) {
                            arrayList0.add(v7 + 'd');
                        }
                        break;
                    }
                    case 4: {
                        ++v5;
                    }
                }
            }
        }
        long v8 = Dc.H.get(this);
        return this.C + '@' + Fd.y(this) + "[Pool Size {core = " + this.z + ", max = " + this.A + "}, Worker States {CPU = " + v1 + ", blocking = " + v2 + ", parked = " + v3 + ", dormant = " + v4 + ", terminated = " + v5 + "}, running workers queues = " + arrayList0 + ", global CPU queue size = " + this.D.c() + ", global blocking queue size = " + this.E.c() + ", Control State {created workers= " + ((int)(0x1FFFFFL & v8)) + ", blocking tasks = " + ((int)((0x3FFFFE00000L & v8) >> 21)) + ", CPUs acquired = " + (this.z - ((int)((v8 & 0x7FFFFC0000000000L) >> 42))) + "}]";
    }
}

