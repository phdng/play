public final class H5 implements hs {
    public boolean a;
    public vA b;

    public final Object f(Qb qb0) {
        vA vA2;
        G5 g50;
        if(qb0 instanceof G5) {
            g50 = (G5)qb0;
            int v = g50.F;
            if((v & 0x80000000) == 0) {
                g50 = new G5(this, qb0);
            }
            else {
                g50.F = v ^ 0x80000000;
            }
        }
        else {
            g50 = new G5(this, qb0);
        }
        Object object0 = g50.D;
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(g50.F) {
            case 0: {
                Lk.M0(object0);
                if(!this.a) {
                    vA vA0 = this.b;
                    g50.C = vA0;
                    g50.F = 1;
                    vA vA1 = new vA(Lk.E0(g50), Fc.A);
                    this.b = vA1;
                    if(vA1.a() == fc0) {
                        return fc0;
                    }
                    vA2 = vA0;
                    goto label_27;
                }
                break;
            }
            case 1: {
                vA2 = g50.C;
                Lk.M0(object0);
            label_27:
                if(vA2 != null) {
                    vA2.l(pJ0);
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return pJ0;
    }
}

