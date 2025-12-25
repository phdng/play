public final class Fg implements r7 {
    public static final long A;
    public static final jn B;
    public static final te C;
    public static final Fg z;

    static {
        Fg.z = new Fg();  // initializer: Ljava/lang/Object;-><init>()V
        Fg.A = xD.c;
        Fg.B = jn.z;
        Fg.C = new te(1.0f, 1.0f);
    }

    @Override  // r7
    public final se a() {
        return Fg.C;
    }

    @Override  // r7
    public final long d() {
        return Fg.A;
    }

    @Override  // r7
    public final jn getLayoutDirection() {
        return Fg.B;
    }
}

