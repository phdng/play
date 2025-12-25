import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

public final class Cc extends Thread {
    public final az A;
    public int B;
    public long C;
    public long D;
    public int E;
    public boolean F;
    public final Dc G;
    public static final AtomicIntegerFieldUpdater H;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;
    public final cM z;

    static {
        Cc.H = AtomicIntegerFieldUpdater.newUpdater(Cc.class, "workerCtl");
    }

    public Cc(Dc dc0, int v) {
        this.G = dc0;
        super();
        this.setDaemon(true);
        this.z = new cM();
        this.A = new az();  // initializer: Ljava/lang/Object;-><init>()V
        this.B = 4;
        this.nextParkedWorker = Dc.J;
        Ey.z.getClass();
        this.E = Ey.A.b();
        this.f(v);
    }

    public final VG a(boolean z) {
        VG vG3;
        boolean z1 = true;
        VG vG0 = null;
        cM cM0 = this.z;
        Dc dc0 = this.G;
        if(this.B != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = Dc.H;
            do {
                Dc dc1 = this.G;
                long v = atomicLongFieldUpdater0.get(dc1);
                if(((int)((0x7FFFFC0000000000L & v) >> 42)) == 0) {
                    cM0.getClass();
                alab1:
                    while(true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = cM.b;
                        VG vG1 = (VG)atomicReferenceFieldUpdater0.get(cM0);
                        if(vG1 != null && vG1.A.a == 1) {
                            do {
                                if(atomicReferenceFieldUpdater0.compareAndSet(cM0, vG1, null)) {
                                    vG0 = vG1;
                                    break alab1;
                                }
                            }
                            while(atomicReferenceFieldUpdater0.get(cM0) == vG1);
                        }
                        else {
                            int v1 = cM.d.get(cM0);
                            int v2 = cM.c.get(cM0);
                            while(true) {
                                if(v1 == v2 || cM.e.get(cM0) == 0) {
                                    break alab1;
                                }
                                --v2;
                                VG vG2 = cM0.c(v2, true);
                                if(vG2 == null) {
                                    continue;
                                }
                                vG0 = vG2;
                                break alab1;
                            }
                        }
                    }
                    if(vG0 == null) {
                        vG0 = (VG)dc0.E.d();
                        return vG0 == null ? this.i(1) : vG0;
                    }
                    return vG0;
                }
            }
            while(!Dc.H.compareAndSet(dc1, v, v - 0x40000000000L));
            this.B = 1;
        }
        if(z) {
            if(this.d(dc0.z * 2) == 0) {
                vG3 = this.e();
                if(vG3 == null) {
                label_38:
                    cM0.getClass();
                    vG3 = (VG)cM.b.getAndSet(cM0, null);
                    if(vG3 == null) {
                        vG3 = cM0.b();
                    }
                    if(vG3 == null) {
                        if(!z1) {
                            vG3 = this.e();
                            return vG3 == null ? this.i(3) : vG3;
                        }
                        return this.i(3);
                    }
                }
            }
            else {
                z1 = false;
                goto label_38;
            }
            return vG3;
        }
        vG3 = this.e();
        return vG3 == null ? this.i(3) : vG3;
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int v) {
        int v1 = this.E ^ this.E << 13;
        int v2 = v1 ^ v1 >> 17;
        int v3 = v2 ^ v2 << 5;
        this.E = v3;
        return (v - 1 & v) == 0 ? v3 & v - 1 : (v3 & 0x7FFFFFFF) % v;
    }

    public final VG e() {
        int v = this.d(2);
        Dc dc0 = this.G;
        if(v == 0) {
            VG vG0 = (VG)dc0.D.d();
            return vG0 == null ? ((VG)dc0.E.d()) : vG0;
        }
        VG vG1 = (VG)dc0.E.d();
        return vG1 == null ? ((VG)dc0.D.d()) : vG1;
    }

    public final void f(int v) {
        this.setName(this.G.C + "-worker-" + (v == 0 ? "TERMINATED" : String.valueOf(v)));
        this.indexInArray = v;
    }

    public final void g(Object object0) {
        this.nextParkedWorker = object0;
    }

    public final boolean h(int v) {
        int v1 = this.B;
        if(v1 == 1) {
            Dc.H.addAndGet(this.G, 0x40000000000L);
        }
        if(v1 != v) {
            this.B = v;
        }
        return true;
    }

    public final VG i(int v) {
        long v9;
        int v8;
        VG vG0;
        Dc dc0 = this.G;
        long v1 = Dc.H.get(dc0);
        if(((int)(v1 & 0x1FFFFFL)) < 2) {
            return null;
        }
        int v2 = this.d(((int)(v1 & 0x1FFFFFL)));
        int v3 = 0;
        long v4 = 0x7FFFFFFFFFFFFFFFL;
        while(v3 < ((int)(v1 & 0x1FFFFFL))) {
            int v5 = v2 + 1 <= ((int)(v1 & 0x1FFFFFL)) ? v2 + 1 : 1;
            Cc cc0 = (Cc)dc0.F.b(v5);
            if(cc0 == null || cc0 == this) {
                v8 = v5;
            }
            else {
                cM cM0 = cc0.z;
                if(v == 3) {
                    vG0 = cM0.b();
                    goto label_24;
                }
                else {
                    cM0.getClass();
                    int v6 = cM.d.get(cM0);
                    int v7 = cM.c.get(cM0);
                    while(true) {
                        if(v6 != v7 && (v != 1 || cM.e.get(cM0) != 0)) {
                            VG vG1 = cM0.c(v6, v == 1);
                            if(vG1 == null) {
                                goto label_56;
                            }
                            else {
                                vG0 = vG1;
                            }
                        }
                        else {
                            vG0 = null;
                        }
                    label_24:
                        az az0 = this.A;
                        if(vG0 == null) {
                        alab1:
                            while(true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = cM.b;
                                VG vG2 = (VG)atomicReferenceFieldUpdater0.get(cM0);
                                if(vG2 == null || ((vG2.A.a == 1 ? 1 : 2) & v) == 0) {
                                    v8 = v5;
                                    v9 = -2L;
                                    break;
                                }
                                YG.f.getClass();
                                v8 = v5;
                                long v10 = System.nanoTime() - vG2.z;
                                long v11 = YG.b;
                                if(v10 < v11) {
                                    v9 = v11 - v10;
                                    break;
                                }
                                do {
                                    if(atomicReferenceFieldUpdater0.compareAndSet(cM0, vG2, null)) {
                                        az0.z = vG2;
                                        v9 = -1L;
                                        break alab1;
                                    }
                                }
                                while(atomicReferenceFieldUpdater0.get(cM0) == vG2);
                                v5 = v8;
                            }
                        }
                        else {
                            az0.z = vG0;
                            v8 = v5;
                            v9 = -1L;
                        }
                        if(v9 == -1L) {
                            VG vG3 = (VG)az0.z;
                            az0.z = null;
                            return vG3;
                        }
                        if(v9 <= 0L) {
                            break;
                        }
                        v4 = Math.min(v4, v9);
                        break;
                    label_56:
                        ++v6;
                    }
                }
            }
            ++v3;
            v2 = v8;
        }
        if(v4 == 0x7FFFFFFFFFFFFFFFL) {
            v4 = 0L;
        }
        this.D = v4;
        return null;
    }

    @Override
    public final void run() {
        Dc dc0;
        boolean z;
        do {
            do {
                z = false;
            label_1:
                this.G.getClass();
                if(Dc.I.get(this.G) != 0 || this.B == 5) {
                    this.h(5);
                    return;
                }
                VG vG0 = this.a(this.F);
                if(vG0 == null) {
                    goto label_25;
                }
                this.D = 0L;
                int v = vG0.A.a;
                this.C = 0L;
                if(this.B == 3) {
                    this.B = 2;
                }
                dc0 = this.G;
                if(v != 0 && this.h(2) && !dc0.f() && !dc0.e(Dc.H.get(dc0))) {
                    dc0.f();
                }
                dc0.getClass();
                try {
                    vG0.run();
                }
                catch(Throwable throwable0) {
                    Thread thread0 = Thread.currentThread();
                    thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable0);
                }
            }
            while(v == 0);
            Dc.H.addAndGet(dc0, 0xFFFFFFFFFFE00000L);
        }
        while(this.B == 5);
        this.B = 4;
        z = false;
        goto label_1;
    label_25:
        this.F = false;
        if(Long.compare(this.D, 0L) == 0) {
            yg yg0 = Dc.J;
            if(this.nextParkedWorker == yg0) {
                Dc dc1 = this.G;
                dc1.getClass();
                if(this.nextParkedWorker == yg0) {
                    goto label_41;
                }
                else {
                    goto label_1;
                    do {
                    label_41:
                        long v1 = Dc.G.get(dc1);
                        int v2 = this.indexInArray;
                        this.nextParkedWorker = dc1.F.b(((int)(v1 & 0x1FFFFFL)));
                    }
                    while(!Dc.G.compareAndSet(dc1, v1, v1 + 0x200000L & 0xFFFFFFFFFFE00000L | ((long)v2)));
                    goto label_1;
                }
                goto label_46;
            }
            else {
            label_46:
                Cc.H.set(this, -1);
                while(true) {
                    if(this.nextParkedWorker == Dc.J) {
                        goto label_1;
                    }
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = Cc.H;
                    if(atomicIntegerFieldUpdater0.get(this) != -1) {
                        goto label_1;
                    }
                    this.G.getClass();
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater1 = Dc.I;
                    if(atomicIntegerFieldUpdater1.get(this.G) != 0 || this.B == 5) {
                        goto label_1;
                    }
                    this.h(3);
                    Thread.interrupted();
                    if(this.C == 0L) {
                        this.C = System.nanoTime() + this.G.B;
                    }
                    LockSupport.parkNanos(this.G.B);
                    if(System.nanoTime() - this.C >= 0L) {
                        this.C = 0L;
                        Dc dc2 = this.G;
                        synchronized(dc2.F) {
                            if(atomicIntegerFieldUpdater1.get(dc2) == 0) {
                                goto label_67;
                            }
                            else {
                                goto label_65;
                            }
                            goto label_68;
                        }
                    label_65:
                        boolean z1 = true;
                        goto label_68;
                    label_67:
                        z1 = false;
                    label_68:
                        if(z1) {
                        label_93:
                        }
                        else {
                            try {
                                AtomicLongFieldUpdater atomicLongFieldUpdater0 = Dc.H;
                                if(((int)(atomicLongFieldUpdater0.get(dc2) & 0x1FFFFFL)) > dc2.z && atomicIntegerFieldUpdater0.compareAndSet(this, -1, 1)) {
                                    int v3 = this.indexInArray;
                                    this.f(0);
                                    dc2.d(this, v3, 0);
                                    int v4 = (int)(atomicLongFieldUpdater0.getAndDecrement(dc2) & 0x1FFFFFL);
                                    if(v4 != v3) {
                                        Cc cc0 = (Cc)dc2.F.b(v4);
                                        dc2.F.c(v3, cc0);
                                        cc0.f(v3);
                                        dc2.d(cc0, v4, v3);
                                    }
                                    dc2.F.c(v4, null);
                                    goto label_88;
                                }
                                goto label_93;
                            }
                            catch(Throwable throwable1) {
                            }
                            throw throwable1;
                        label_88:
                            this.B = 5;
                        }
                    }
                }
            }
        }
        else {
            if(z) {
                this.h(3);
                Thread.interrupted();
                LockSupport.parkNanos(this.D);
                this.D = 0L;
                z = false;
            }
            else {
                z = true;
            }
            goto label_1;
        }
        this.h(5);
    }
}

