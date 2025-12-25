public final class Q4 {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public Q4(int v, int v1, Object object0) {
        this(object0, v, v1, "");
    }

    public Q4(Object object0, int v, int v1, String s) {
        this.a = object0;
        this.b = v;
        this.c = v1;
        this.d = s;
        if(v > v1) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Q4)) {
            return false;
        }
        if(!Jk.j(this.a, ((Q4)object0).a)) {
            return false;
        }
        if(this.b != ((Q4)object0).b) {
            return false;
        }
        return this.c == ((Q4)object0).c ? Jk.j(this.d, ((Q4)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        return this.a == null ? this.d.hashCode() + C4.b(this.c, C4.b(this.b, 0, 0x1F), 0x1F) : this.d.hashCode() + C4.b(this.c, C4.b(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
    }
}

