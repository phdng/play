public final class Lb extends o implements F7 {
    public final o A;
    public final boolean B;
    public final r z;

    public Lb(r r0, o o0) {
        this.z = r0;
        this.A = o0;
        boolean z = true;
        if(o0 != null) {
            v v0 = o0.d();
            if(!(v0 instanceof dd) && !(v0 instanceof ud) && !(v0 instanceof gd)) {
                z = false;
            }
        }
        this.B = z;
    }

    public Lb(y y0) {
        o o0;
        if(y0.size() < 1 || y0.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + y0.size());
        }
        this.z = (r)y0.v(0);
        if(y0.size() > 1) {
            C c0 = (C)y0.v(1);
            if(!c0.w() || c0.B != 0) {
                throw new IllegalArgumentException("Bad tag for \'content\'");
            }
            o0 = c0.u();
        }
        else {
            o0 = null;
        }
        this.A = o0;
        this.B = !(y0 instanceof R5);
    }

    @Override  // g
    public final v d() {
        h h0 = new h(2);
        h0.a(this.z);
        boolean z = this.B;
        o o0 = this.A;
        if(o0 != null) {
            h0.a((z ? new U5(true, 0, o0, 2) : new U5(true, 0, o0, 0)));
        }
        if(z) {
            v v0 = new ud(h0);  // initializer: Ly;-><init>(Lh;)V
            v0.B = -1;
            return v0;
        }
        return new R5(h0);  // initializer: Ly;-><init>(Lh;)V
    }
}

