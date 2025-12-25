public final class Ps extends Jr implements Em {
    public final Dw B;
    public Object C;

    public Ps(Dw dw0, Object object0, Object object1) {
        super(object0, object1);
        this.B = dw0;
        this.C = object1;
    }

    @Override  // Jr
    public final Object getValue() {
        return this.C;
    }

    @Override  // Jr
    public final Object setValue(Object object0) {
        Object object1 = this.C;
        this.C = object0;
        Bw bw0 = (Bw)this.B.A;
        Aw aw0 = bw0.C;
        Object object2 = this.z;
        if(aw0.containsKey(object2)) {
            if(bw0.B) {
                kJ kJ0 = bw0.z[bw0.A];
                Object object3 = kJ0.z[kJ0.B];
                aw0.put(object2, object0);
                bw0.e((object3 == null ? 0 : object3.hashCode()), aw0.B, object3, 0);
            }
            else {
                aw0.put(object2, object0);
            }
            bw0.F = aw0.D;
        }
        return object1;
    }
}

