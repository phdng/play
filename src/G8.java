public final class G8 implements Th {
    public final Ec A;
    public final I8 B;
    public final Th C;
    public final az z;

    public G8(az az0, Ec ec0, I8 i80, Th th0) {
        this.z = az0;
        this.A = ec0;
        this.B = i80;
        this.C = th0;
    }

    @Override  // Th
    public final Object a(Object object0, Pb pb0) {
        G8 g80;
        F8 f80;
        if(pb0 instanceof F8) {
            f80 = (F8)pb0;
            int v = f80.G;
            if((v & 0x80000000) == 0) {
                f80 = new F8(this, pb0);
            }
            else {
                f80.G = v ^ 0x80000000;
            }
        }
        else {
            f80 = new F8(this, pb0);
        }
        Object object1 = f80.E;
        Fc fc0 = Fc.z;
        switch(f80.G) {
            case 0: {
                Lk.M0(object1);
                om om0 = (om)this.z.z;
                if(om0 != null) {
                    om0.a(new Y8("Child of the scoped flow was cancelled", 0));
                    f80.C = this;
                    f80.D = object0;
                    f80.G = 1;
                    if(((xm)om0).R(f80) == fc0) {
                        return fc0;
                    }
                }
                g80 = this;
                break;
            }
            case 1: {
                object0 = f80.D;
                g80 = f80.C;
                Lk.M0(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        E8 e80 = new E8(g80.B, g80.C, object0, null);
        g80.z.z = qJ.O(g80.A, null, 4, e80, 1);
        return PJ.a;
    }
}

