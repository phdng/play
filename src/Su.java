public abstract class Su {
    public final int a;
    public final int b;

    public Su(int v, int v1) {
        this.a = v;
        this.b = v1;
    }

    public Su(int v, int v1, int v2) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public abstract void a(oj arg1, X4 arg2, ED arg3, gb arg4);

    public String b(int v) {
        return "IntParameter(" + v + ')';
    }

    public String c(int v) {
        return "ObjectParameter(" + v + ')';
    }

    @Override
    public final String toString() {
        String s = bz.a(this.getClass()).b();
        return s == null ? "" : s;
    }
}

