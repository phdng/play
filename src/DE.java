public final class De {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;

    public De(int v, boolean z, boolean z1) {
        this(((v & 1) == 0 ? z : true), ((v & 2) == 0 ? z1 : true), 1, true, true);
    }

    public De(boolean z, boolean z1, int v, boolean z2, boolean z3) {
        this.a = z;
        this.b = z1;
        this.c = v;
        this.d = z2;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof De)) {
            return false;
        }
        if(this.a != ((De)object0).a) {
            return false;
        }
        if(this.b != ((De)object0).b) {
            return false;
        }
        return this.c == ((De)object0).c ? this.d == ((De)object0).d : false;
    }

    @Override
    public final int hashCode() {
        return C4.d((C4.v(this.c) + C4.d(Boolean.hashCode(this.a) * 0x1F, 0x1F, this.b)) * 0x1F, 0x1F, this.d) + 0x4CF;
    }
}

