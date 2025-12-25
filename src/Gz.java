public final class Gz {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public Gz(String s, String s1, int v) {
        if((v & 4) != 0) {
            s1 = null;
        }
        this(s, null, s1, null);
    }

    public Gz(String s, String s1, String s2, String s3) {
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Gz)) {
            return false;
        }
        if(!Jk.j(this.a, ((Gz)object0).a)) {
            return false;
        }
        if(!Jk.j(this.b, ((Gz)object0).b)) {
            return false;
        }
        return Jk.j(this.c, ((Gz)object0).c) ? Jk.j(this.d, ((Gz)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        String s = this.d;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public final String toString() {
        return "RevocationStatus(status=" + this.a + ", reason=" + this.b + ", comment=" + this.c + ", expires=" + this.d + ')';
    }
}

