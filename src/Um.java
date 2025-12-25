public final class Um {
    public final bj a;
    public final bj b;
    public final bj c;
    public final bj d;
    public final bj e;
    public final bj f;
    public static final Um g;

    static {
        Um.g = new Um();
    }

    public Um() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    // Deobfuscation rating: LOW(23)
    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Um ? Jk.j(this.a, ((Um)object0).a) && Jk.j(this.b, ((Um)object0).b) && Jk.j(this.c, ((Um)object0).c) && Jk.j(this.d, ((Um)object0).d) && Jk.j(this.e, ((Um)object0).e) && Jk.j(this.f, ((Um)object0).f) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        int v5 = this.e == null ? 0 : this.e.hashCode();
        bj bj0 = this.f;
        if(bj0 != null) {
            v = bj0.hashCode();
        }
        return ((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v;
    }
}

