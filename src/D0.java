public abstract class D0 {
    public String a;
    public final int[] b;

    public D0() {
        this.b = new int[2];
    }

    public abstract int[] a(int arg1);

    public final int[] b(int v, int v1) {
        if(v >= 0 && v1 >= 0 && v != v1) {
            this.b[0] = v;
            this.b[1] = v1;
            return this.b;
        }
        return null;
    }

    public abstract int[] c(int arg1);
}

