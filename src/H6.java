public final class H6 {
    public final float a;
    public final GE b;

    public H6(float f, GE gE0) {
        this.a = f;
        this.b = gE0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof H6)) {
            return false;
        }
        return ff.a(this.a, ((H6)object0).a) ? this.b.equals(((H6)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode() + Float.hashCode(this.a) * 0x1F;
    }

    @Override
    public final String toString() {
        return "BorderStroke(width=" + ff.b(this.a) + ", brush=" + this.b + ')';
    }
}

