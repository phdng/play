public final class Hk extends Ct {
    public String f;
    public String g;

    @Override  // Ct
    public final void a(Li li0) {
        li0.m(this);
    }

    @Override  // Ct
    public final String e() {
        return "destination=" + this.f + ", title=" + this.g;
    }
}

