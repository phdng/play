public final class R7 implements mi {
    public static final R7 a;
    public static Boolean b;

    static {
        R7.a = new R7();  // initializer: Ljava/lang/Object;-><init>()V
    }

    @Override  // mi
    public final boolean a() {
        Boolean boolean0 = R7.b;
        if(boolean0 == null) {
            throw new IllegalStateException("canFocus is read before it is written");
        }
        return boolean0.booleanValue();
    }

    @Override  // mi
    public final void b(boolean z) {
        R7.b = Boolean.valueOf(z);
    }
}

