public final class Nv {
    public final w3 a;
    public final int b;
    public final int c;

    public Nv(w3 w30, int v, int v1) {
        this.a = w30;
        this.b = v;
        this.c = v1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Nv)) {
            return false;
        }
        if(!this.a.equals(((Nv)object0).a)) {
            return false;
        }
        return this.b == ((Nv)object0).b ? this.c == ((Nv)object0).c : false;
    }

    @Override
    public final int hashCode() {
        return this.c + C4.b(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", startIndex=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", endIndex=");
        return C4.m(stringBuilder0, this.c, ')');
    }
}

