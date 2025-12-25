public final class S8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;

    public S8(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11) {
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
        this.h = v7;
        this.i = v8;
        this.j = v9;
        this.k = v10;
        this.l = v11;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof S8) || !M9.d(this.a, ((S8)object0).a)) {
            return false;
        }
        if(!M9.d(this.b, ((S8)object0).b)) {
            return false;
        }
        if(!M9.d(this.c, ((S8)object0).c)) {
            return false;
        }
        if(!M9.d(this.d, ((S8)object0).d)) {
            return false;
        }
        if(!M9.d(this.e, ((S8)object0).e)) {
            return false;
        }
        if(!M9.d(this.f, ((S8)object0).f)) {
            return false;
        }
        if(!M9.d(this.g, ((S8)object0).g)) {
            return false;
        }
        if(!M9.d(this.h, ((S8)object0).h)) {
            return false;
        }
        if(!M9.d(this.i, ((S8)object0).i)) {
            return false;
        }
        if(!M9.d(this.j, ((S8)object0).j)) {
            return false;
        }
        return M9.d(this.k, ((S8)object0).k) ? M9.d(this.l, ((S8)object0).l) : false;
    }

    @Override
    public final int hashCode() {
        return Long.hashCode(this.l) + C4.e(this.k, C4.e(this.j, C4.e(this.i, C4.e(this.h, C4.e(this.g, C4.e(this.f, C4.e(this.e, C4.e(this.d, C4.e(this.c, C4.e(this.b, Long.hashCode(this.a) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F);
    }
}

