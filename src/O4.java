public final class O4 {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public O4(int v, int v1, Object object0) {
        this(object0, v, v1, "");
    }

    public O4(Object object0, int v, int v1, String s) {
        this.a = object0;
        this.b = v;
        this.c = v1;
        this.d = s;
    }

    public final Q4 a(int v) {
        int v1 = this.c;
        if(v1 != 0x80000000) {
            v = v1;
        }
        if(v == 0x80000000) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new Q4(this.a, this.b, v, this.d);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof O4)) {
            return false;
        }
        if(!Jk.j(this.a, ((O4)object0).a)) {
            return false;
        }
        if(this.b != ((O4)object0).b) {
            return false;
        }
        return this.c == ((O4)object0).c ? Jk.j(this.d, ((O4)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        return this.a == null ? this.d.hashCode() + C4.b(this.c, C4.b(this.b, 0, 0x1F), 0x1F) : this.d.hashCode() + C4.b(this.c, C4.b(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        return "MutableRange(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
    }
}

