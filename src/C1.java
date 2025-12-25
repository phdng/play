public final class C1 extends jj implements dj {
    public static final C1 H;

    static {
        C1.H = new C1(2, Pr.class, "min", "min(II)I", 1);  // initializer: Ljj;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return Math.min(((Number)object0).intValue(), ((Number)object1).intValue());
    }
}

