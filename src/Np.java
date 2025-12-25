import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class Np {
    private volatile Object _next;
    private volatile long _state;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;
    public static final AtomicReferenceFieldUpdater e;
    public static final AtomicLongFieldUpdater f;
    public static final yg g;

    static {
        Np.e = AtomicReferenceFieldUpdater.newUpdater(Np.class, Object.class, "_next");
        Np.f = AtomicLongFieldUpdater.newUpdater(Np.class, "_state");
        Np.g = new yg("REMOVE_FROZEN", 1);
    }

    public Np(int v, boolean z) {
        this.a = v;
        this.b = z;
        this.c = v - 1;
        this.d = new AtomicReferenceArray(v);
        if(v - 1 > 0x3FFFFFFF || (v & v - 1) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable0) {
        AtomicReferenceArray atomicReferenceArray0;
        int v2;
        int v1;
        do {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = Np.f;
                long v = atomicLongFieldUpdater0.get(this);
                if(Long.compare(0x3000000000000000L & v, 0L) != 0) {
                    return (v & 0x2000000000000000L) == 0L ? 1 : 2;
                }
                v1 = (int)((0xFFFFFFFC0000000L & v) >> 30);
                v2 = this.c;
                if((v1 + 2 & v2) == (((int)(0x3FFFFFFFL & v)) & v2)) {
                    return 1;
                }
                atomicReferenceArray0 = this.d;
                if(this.b || atomicReferenceArray0.get(v1 & v2) == null) {
                    break;
                }
                if(this.a < 0x400 || (v1 - ((int)(0x3FFFFFFFL & v)) & 0x3FFFFFFF) > this.a >> 1) {
                    return 1;
                }
            }
        }
        while(!atomicLongFieldUpdater0.compareAndSet(this, v, 0xF00000003FFFFFFFL & v | ((long)(v1 + 1 & 0x3FFFFFFF)) << 30));
        atomicReferenceArray0.set(v1 & v2, runnable0);
        Np np0 = this;
        while((atomicLongFieldUpdater0.get(np0) & 0x1000000000000000L) != 0L) {
            np0 = np0.c();
            AtomicReferenceArray atomicReferenceArray1 = np0.d;
            int v3 = np0.c & v1;
            Object object0 = atomicReferenceArray1.get(v3);
            if(!(object0 instanceof Mp) || ((Mp)object0).a != v1) {
                np0 = null;
            }
            else {
                atomicReferenceArray1.set(v3, runnable0);
            }
            if(np0 == null) {
                break;
            }
        }
        return 0;
    }

    public final boolean b() {
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = Np.f;
            long v = atomicLongFieldUpdater0.get(this);
            if(Long.compare(v & 0x2000000000000000L, 0L) != 0) {
                return true;
            }
            if((0x1000000000000000L & v) != 0L) {
                return false;
            }
        }
        while(!atomicLongFieldUpdater0.compareAndSet(this, v, 0x2000000000000000L | v));
        return true;
    }

    public final Np c() {
        Np np0;
        long v;
        AtomicLongFieldUpdater atomicLongFieldUpdater0;
        while(true) {
            atomicLongFieldUpdater0 = Np.f;
            v = atomicLongFieldUpdater0.get(this);
            if((v & 0x1000000000000000L) != 0L) {
                break;
            }
            if(atomicLongFieldUpdater0.compareAndSet(this, v, v | 0x1000000000000000L)) {
                v |= 0x1000000000000000L;
                break;
            }
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Np.e;
            np0 = (Np)atomicReferenceFieldUpdater0.get(this);
            if(np0 != null) {
                break;
            }
            Np np1 = new Np(this.a * 2, this.b);
            int v1 = (int)(0x3FFFFFFFL & v);
            int v2;
            while((v2 = v1 & this.c) != (this.c & ((int)((0xFFFFFFFC0000000L & v) >> 30)))) {
                Mp mp0 = this.d.get(v2);
                if(mp0 == null) {
                    mp0 = new Mp(v1);
                }
                np1.d.set(np1.c & v1, mp0);
                ++v1;
            }
            atomicLongFieldUpdater0.set(np1, 0xEFFFFFFFFFFFFFFFL & v);
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, null, np1) && atomicReferenceFieldUpdater0.get(this) == null) {
            }
        }
        return np0;
    }

    public final Object d() {
        Object object0;
        AtomicReferenceArray atomicReferenceArray0;
        int v1;
        long v;
        do {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = Np.f;
                v = atomicLongFieldUpdater0.get(this);
                if((v & 0x1000000000000000L) != 0L) {
                    return Np.g;
                }
                v1 = ((int)(v & 0x3FFFFFFFL)) & this.c;
                if((((int)((0xFFFFFFFC0000000L & v) >> 30)) & this.c) == v1) {
                    return null;
                }
                atomicReferenceArray0 = this.d;
                object0 = atomicReferenceArray0.get(v1);
                boolean z = this.b;
                if(object0 != null) {
                    break;
                }
                if(z) {
                    return null;
                }
            }
            if(object0 instanceof Mp) {
                return null;
            }
            long v2 = (long)(((int)(v & 0x3FFFFFFFL)) + 1 & 0x3FFFFFFF);
            if(atomicLongFieldUpdater0.compareAndSet(this, v, v & 0xFFFFFFFFC0000000L | v2)) {
                atomicReferenceArray0.set(v1, null);
                return object0;
            }
        }
        while(!z);
        Np np0 = this;
        do {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater1 = Np.f;
                long v3 = atomicLongFieldUpdater1.get(np0);
                int v4 = (int)(v3 & 0x3FFFFFFFL);
                if((v3 & 0x1000000000000000L) != 0L) {
                    np0 = np0.c();
                    break;
                }
                if(atomicLongFieldUpdater1.compareAndSet(np0, v3, v3 & 0xFFFFFFFFC0000000L | v2)) {
                    np0.d.set(np0.c & v4, null);
                    np0 = null;
                    break;
                }
            }
        }
        while(np0 != null);
        return object0;
    }
}

