public final class Mv {
    public final s3 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public Mv(s3 s30, int v, int v1, int v2, int v3, float f, float f1) {
        this.a = s30;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = f;
        this.g = f1;
    }

    public final int a(int v) {
        return Lk.m0(v, this.b, this.c) - this.b;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Mv)) {
            return false;
        }
        if(!this.a.equals(((Mv)object0).a)) {
            return false;
        }
        if(this.b != ((Mv)object0).b) {
            return false;
        }
        if(this.c != ((Mv)object0).c) {
            return false;
        }
        if(this.d != ((Mv)object0).d) {
            return false;
        }
        if(this.e != ((Mv)object0).e) {
            return false;
        }
        return Float.compare(this.f, ((Mv)object0).f) == 0 ? Float.compare(this.g, ((Mv)object0).g) == 0 : false;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.g) + C4.a(this.f, C4.b(this.e, C4.b(this.d, C4.b(this.c, C4.b(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ParagraphInfo(paragraph=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", startIndex=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", endIndex=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", startLineIndex=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", endLineIndex=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", top=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", bottom=");
        return C4.l(stringBuilder0, this.g, ')');
    }
}

