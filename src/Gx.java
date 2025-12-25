public final class Gx implements se {
    public boolean A;
    public boolean B;
    public final ot C;
    public final se z;

    public Gx(se se0) {
        this.z = se0;
        this.C = new ot(false);
    }

    @Override  // se
    public final long G(long v) {
        return this.z.G(v);
    }

    @Override  // se
    public final long I(float f) {
        return this.z.I(f);
    }

    @Override  // se
    public final long L(long v) {
        return this.z.L(v);
    }

    @Override  // se
    public final float O(float f) {
        return this.z.O(f);
    }

    @Override  // se
    public final float Q(long v) {
        return this.z.Q(v);
    }

    @Override  // se
    public final float a() {
        return this.z.a();
    }

    public final Object b(Qb qb0) {
        Gx gx0;
        Ex ex0;
        if(qb0 instanceof Ex) {
            ex0 = (Ex)qb0;
            int v = ex0.F;
            if((v & 0x80000000) == 0) {
                ex0 = new Ex(this, qb0);
            }
            else {
                ex0.F = v ^ 0x80000000;
            }
        }
        else {
            ex0 = new Ex(this, qb0);
        }
        Object object0 = ex0.D;
        Fc fc0 = Fc.z;
        switch(ex0.F) {
            case 0: {
                Lk.M0(object0);
                ex0.C = this;
                ex0.F = 1;
                if(this.C.d(null, ex0) == fc0) {
                    return fc0;
                }
                gx0 = this;
                break;
            }
            case 1: {
                gx0 = ex0.C;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        gx0.A = false;
        gx0.B = false;
        return PJ.a;
    }

    public final Object c(Qb qb0) {
        Gx gx0;
        Fx fx0;
        if(qb0 instanceof Fx) {
            fx0 = (Fx)qb0;
            int v = fx0.F;
            if((v & 0x80000000) == 0) {
                fx0 = new Fx(this, qb0);
            }
            else {
                fx0.F = v ^ 0x80000000;
            }
        }
        else {
            fx0 = new Fx(this, qb0);
        }
        Object object0 = fx0.D;
        Fc fc0 = Fc.z;
        switch(fx0.F) {
            case 0: {
                Lk.M0(object0);
                if(!this.A && !this.B) {
                    fx0.C = this;
                    fx0.F = 1;
                    if(this.C.d(null, fx0) == fc0) {
                        return fc0;
                    }
                    gx0 = this;
                    break;
                }
                return Boolean.valueOf(this.A);
            }
            case 1: {
                gx0 = fx0.C;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        gx0.C.e(null);
        return Boolean.valueOf(gx0.A);
    }

    @Override  // se
    public final long e0(float f) {
        return this.z.e0(f);
    }

    @Override  // se
    public final int g(float f) {
        return this.z.g(f);
    }

    @Override  // se
    public final float k0(int v) {
        return this.z.k0(v);
    }

    @Override  // se
    public final float l0(long v) {
        return this.z.l0(v);
    }

    @Override  // se
    public final float n0(float f) {
        return this.z.n0(f);
    }

    @Override  // se
    public final float p() {
        return this.z.p();
    }
}

