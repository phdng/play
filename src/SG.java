public final class Sg extends bn implements bj {
    public final int A;
    public final Yg B;
    public final hh C;

    public Sg(Yg yg0, hh hh0, int v) {
        this.A = v;
        this.B = yg0;
        this.C = hh0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        Dh dh0;
        if(this.A != 0) {
            float f = 1.0f;
            switch(((Qg)object0).ordinal()) {
                case 0: {
                    mh mh1 = this.B.a.a;
                    if(mh1 != null) {
                        f = mh1.a;
                    }
                    break;
                }
                case 1: {
                    break;
                }
                case 2: {
                    mh mh0 = this.C.a.a;
                    return mh0 == null ? 1.0f : mh0.a;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            return f;
        }
        Qg qg0 = Qg.A;
        if(((XI)object0).a(Qg.z, qg0)) {
            mh mh2 = this.B.a.a;
            if(mh2 != null) {
                dh0 = mh2.b;
                return dh0 == null ? Ug.a : dh0;
            }
            return Ug.a;
        }
        if(((XI)object0).a(qg0, Qg.B)) {
            mh mh3 = this.C.a.a;
            if(mh3 != null) {
                dh0 = mh3.b;
                if(dh0 != null) {
                    return dh0;
                }
            }
            return Ug.a;
        }
        return Ug.a;
    }
}

