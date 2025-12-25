public final class Cv implements Bv {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public Cv(float f, float f1, float f2, float f3) {
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    @Override  // Bv
    public final float a(jn jn0) {
        return jn0 == jn.z ? this.a : this.c;
    }

    @Override  // Bv
    public final float b(jn jn0) {
        return jn0 == jn.z ? this.c : this.a;
    }

    @Override  // Bv
    public final float c() {
        return this.d;
    }

    @Override  // Bv
    public final float d() {
        return this.b;
    }

    // Deobfuscation rating: MEDIUM(50)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Cv ? ff.a(this.a, ((Cv)object0).a) && ff.a(this.b, ((Cv)object0).b) && ff.a(this.c, ((Cv)object0).c) && ff.a(this.d, ((Cv)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.d) + C4.a(this.c, C4.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        return "PaddingValues(start=" + ff.b(this.a) + ", top=" + ff.b(this.b) + ", end=" + ff.b(this.c) + ", bottom=" + ff.b(this.d) + ')';
    }
}

