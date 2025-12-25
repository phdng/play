public final class D1 extends jj implements dj {
    public static final D1 H;

    static {
        D1.H = new D1(2, Pr.class, "max", "max(II)I", 1);  // initializer: Ljj;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return Math.max(((Number)object0).intValue(), ((Number)object1).intValue());
    }
}

