public final class Ml {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public Ml(int v, int v1, int v2, int v3) {
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Ml)) {
            return false;
        }
        if(this.a != ((Ml)object0).a) {
            return false;
        }
        if(this.b != ((Ml)object0).b) {
            return false;
        }
        return this.c == ((Ml)object0).c ? this.d == ((Ml)object0).d : false;
    }

    @Override
    public final int hashCode() {
        return this.d + C4.b(this.c, C4.b(this.b, this.a * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("IntRect.fromLTRB(");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", ");
        return C4.m(stringBuilder0, this.d, ')');
    }
}

