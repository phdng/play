public abstract class iF implements hF {
    public final r5 z;

    public iF() {
        this.z = new r5(0);  // initializer: Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V
    }

    public final boolean d(int v) {
        return (v & this.z.get()) != 0;
    }

    public final void f(int v) {
        do {
            r5 r50 = this.z;
            int v1 = r50.get();
            if((v1 & v) != 0) {
                return;
            }
        }
        while(!r50.compareAndSet(v1, v1 | v));
    }
}

