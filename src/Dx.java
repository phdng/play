public final class Dx {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public Dx(int v, boolean z) {
        if((v & 16) != 0) {
            z = true;
        }
        super();
        this.a = false;
        this.b = true;
        this.c = true;
        this.d = 1;
        this.e = z;
        this.f = (v & 0x20) != 0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Dx)) {
            return false;
        }
        if(this.a != ((Dx)object0).a) {
            return false;
        }
        if(this.b != ((Dx)object0).b) {
            return false;
        }
        if(this.c != ((Dx)object0).c) {
            return false;
        }
        if(this.d != ((Dx)object0).d) {
            return false;
        }
        return this.e == ((Dx)object0).e ? this.f == ((Dx)object0).f : false;
    }

    @Override
    public final int hashCode() {
        return C4.d(C4.d((C4.v(this.d) + C4.d(C4.d(C4.d(Boolean.hashCode(this.b) * 0x1F, 0x1F, this.a), 0x1F, this.b), 0x1F, this.c)) * 0x1F, 0x1F, this.e), 0x1F, this.f) + 0x4D5;
    }
}

