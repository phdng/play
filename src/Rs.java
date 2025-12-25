public final class Rs extends uy implements Hm, bj {
    public Rs(String s, String s1) {
        super(P7.z, CC.class, s, s1, 1);
    }

    @Override  // Q7
    public final zm a() {
        bz.a.getClass();
        return this;
    }

    public final void f() {
        if(this.F) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        zm zm0 = this.e();
        if(zm0 == this) {
            throw new Hc("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");  // initializer: Ljava/lang/Error;-><init>(Ljava/lang/String;)V
        }
        ((Rs)(((Hm)zm0))).f();
    }

    @Override  // bj
    public final Object n(Object object0) {
        this.f();
        throw null;
    }
}

