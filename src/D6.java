public final class D6 {
    public n3 a;
    public W7 b;
    public Y7 c;
    public x3 d;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof D6)) {
            return false;
        }
        if(!Jk.j(this.a, ((D6)object0).a)) {
            return false;
        }
        if(!Jk.j(this.b, ((D6)object0).b)) {
            return false;
        }
        return Jk.j(this.c, ((D6)object0).c) ? Jk.j(this.d, ((D6)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        x3 x30 = this.d;
        if(x30 != null) {
            v = x30.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}

