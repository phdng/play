public final class Rk {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public static final Rk f;

    static {
        Rk.f = new Rk(false, 0, true, 1, 1);
    }

    public Rk(boolean z, int v, boolean z1, int v1, int v2) {
        this.a = z;
        this.b = v;
        this.c = z1;
        this.d = v1;
        this.e = v2;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Rk)) {
            return false;
        }
        if(this.a != ((Rk)object0).a) {
            return false;
        }
        if(!Jk.s(this.b, ((Rk)object0).b)) {
            return false;
        }
        if(this.c != ((Rk)object0).c) {
            return false;
        }
        if(!Lk.t0(this.d, ((Rk)object0).d)) {
            return false;
        }
        return Qk.a(this.e, ((Rk)object0).e) ? Jk.j(null, null) : false;
    }

    @Override
    public final int hashCode() {
        return C4.b(this.e, C4.b(this.d, C4.d(C4.b(this.b, Boolean.hashCode(this.a) * 0x1F, 0x1F), 0x1F, this.c), 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + Jk.Q(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + Lk.N0(this.d) + ", imeAction=" + Qk.b(this.e) + ", platformImeOptions=null)";
    }
}

