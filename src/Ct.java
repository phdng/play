public abstract class Ct {
    public Ct a;
    public Ct b;
    public Ct c;
    public Ct d;
    public Ct e;

    public Ct() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public abstract void a(Li arg1);

    public final void b(Ct ct0) {
        ct0.f();
        ct0.d(this);
        Ct ct1 = this.c;
        if(ct1 != null) {
            ct1.e = ct0;
            ct0.d = ct1;
            this.c = ct0;
            return;
        }
        this.b = ct0;
        this.c = ct0;
    }

    public Ct c() {
        return this.a;
    }

    public void d(Ct ct0) {
        this.a = ct0;
    }

    public String e() [...] // Potential decryptor

    public final void f() {
        Ct ct0 = this.d;
        if(ct0 == null) {
            Ct ct1 = this.a;
            if(ct1 != null) {
                ct1.b = this.e;
            }
        }
        else {
            ct0.e = this.e;
        }
        Ct ct2 = this.e;
        if(ct2 == null) {
            Ct ct3 = this.a;
            if(ct3 != null) {
                ct3.c = ct0;
            }
        }
        else {
            ct2.d = ct0;
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + "{" + "" + "}";
    }
}

