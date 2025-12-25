public final class Tl {
    public final int a;
    public final int b;
    public final G7 c;

    public Tl(int v, int v1, G7 g70) {
        this.a = v;
        this.b = v1;
        this.c = g70;
        if(v < 0) {
            throw new IllegalArgumentException(("startIndex should be >= 0, but was " + v).toString());
        }
        if(v1 <= 0) {
            throw new IllegalArgumentException(("size should be >0, but was " + v1).toString());
        }
    }
}

