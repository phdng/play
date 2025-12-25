public final class Ok {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final jK f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;
    public static final h1 k;
    public static int l;

    static {
        Ok.k = new h1(29);
    }

    public Ok(String s, float f, float f1, float f2, float f3, jK jK0, long v, int v1, boolean z) {
        int v2;
        synchronized(Ok.k) {
            v2 = Ok.l;
            Ok.l = v2 + 1;
        }
        super();
        this.a = s;
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        this.f = jK0;
        this.g = v;
        this.h = v1;
        this.i = z;
        this.j = v2;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Ok)) {
            return false;
        }
        if(!Jk.j(this.a, ((Ok)object0).a)) {
            return false;
        }
        if(!ff.a(this.b, ((Ok)object0).b)) {
            return false;
        }
        if(!ff.a(this.c, ((Ok)object0).c)) {
            return false;
        }
        if(this.d != ((Ok)object0).d || this.e != ((Ok)object0).e || !this.f.equals(((Ok)object0).f)) {
            return false;
        }
        if(!M9.d(this.g, ((Ok)object0).g)) {
            return false;
        }
        return Lm.D(this.h, ((Ok)object0).h) ? this.i == ((Ok)object0).i : false;
    }

    @Override
    public final int hashCode() {
        return Boolean.hashCode(this.i) + C4.b(this.h, C4.e(this.g, (this.f.hashCode() + C4.a(this.e, C4.a(this.d, C4.a(this.c, C4.a(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F)) * 0x1F, 0x1F), 0x1F);
    }
}

