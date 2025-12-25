public final class Rv {
    public final int a;
    public final int b;
    public final long c;
    public final dI d;
    public final ex e;
    public final mp f;
    public final int g;
    public final int h;
    public final qI i;

    public Rv(int v, int v1, long v2, dI dI0, ex ex0, mp mp0, int v3, int v4, qI qI0) {
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = dI0;
        this.e = ex0;
        this.f = mp0;
        this.g = v3;
        this.h = v4;
        this.i = qI0;
        if(!AI.a(v2, AI.c) && AI.c(v2) < 0.0f) {
            throw new IllegalStateException(("lineHeight can\'t be negative (" + AI.c(v2) + ')').toString());
        }
    }

    public final Rv a(Rv rv0) {
        return rv0 == null ? this : Sv.a(this, rv0.a, rv0.b, rv0.c, rv0.d, rv0.e, rv0.f, rv0.g, rv0.h, rv0.i);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Rv)) {
            return false;
        }
        if(!cH.a(this.a, ((Rv)object0).a)) {
            return false;
        }
        if(!lH.a(this.b, ((Rv)object0).b)) {
            return false;
        }
        if(!AI.a(this.c, ((Rv)object0).c)) {
            return false;
        }
        if(!Jk.j(this.d, ((Rv)object0).d)) {
            return false;
        }
        if(!Jk.j(this.e, ((Rv)object0).e)) {
            return false;
        }
        if(!Jk.j(this.f, ((Rv)object0).f)) {
            return false;
        }
        return this.g == ((Rv)object0).g && tk.a(this.h, ((Rv)object0).h) ? Jk.j(this.i, ((Rv)object0).i) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = C4.b(this.h, C4.b(this.g, (((C4.e(this.c, C4.b(this.b, this.a * 0x1F, 0x1F), 0x1F) + (this.d == null ? 0 : this.d.hashCode())) * 0x1F + (this.e == null ? 0 : this.e.hashCode())) * 0x1F + (this.f == null ? 0 : this.f.hashCode())) * 0x1F, 0x1F), 0x1F);
        qI qI0 = this.i;
        if(qI0 != null) {
            v = qI0.hashCode();
        }
        return v1 + v;
    }

    @Override
    public final String toString() {
        return "ParagraphStyle(textAlign=" + cH.b(this.a) + ", textDirection=" + lH.b(this.b) + ", lineHeight=" + AI.d(this.c) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + jp.a(this.g) + ", hyphens=" + tk.b(this.h) + ", textMotion=" + this.i + ')';
    }
}

