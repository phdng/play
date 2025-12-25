public final class B7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public B7(float f, float f1, float f2, float f3, float f4) {
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof B7) || !ff.a(this.a, ((B7)object0).a)) {
            return false;
        }
        if(!ff.a(this.b, ((B7)object0).b)) {
            return false;
        }
        if(!ff.a(this.c, ((B7)object0).c)) {
            return false;
        }
        return ff.a(this.d, ((B7)object0).d) ? ff.a(this.e, ((B7)object0).e) : false;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.e) + C4.a(this.d, C4.a(this.c, C4.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F), 0x1F);
    }
}

