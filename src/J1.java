public final class J1 {
    public int a;

    public J1(int v) {
        this.a = v;
    }

    public final boolean a() {
        return this.a != 0x80000000;
    }

    @Override
    public final String toString() {
        return super.toString() + "{ location = " + this.a + " }";
    }
}

