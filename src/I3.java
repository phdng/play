import java.util.List;

public final class I3 extends bn implements bj {
    public final int A;
    public final boolean B;
    public final boolean C;
    public final Object D;

    public I3(QH qH0, boolean z, boolean z1) {
        this.A = 0;
        this.D = qH0;
        this.B = z;
        this.C = z1;
        super(1);
    }

    public I3(boolean z, boolean z1, VH vH0, tC tC0) {
        this.A = 1;
        this.B = z;
        this.C = z1;
        this.D = vH0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        PJ pJ0 = PJ.a;
        Object object1 = this.D;
        boolean z = this.C;
        boolean z1 = this.B;
        int v = 1;
        if(this.A != 0) {
            if(!z1 && z) {
                iI iI0 = ((VH)object1).e;
                fc fc0 = ((VH)object1).t;
                if(iI0 == null) {
                    pJ0 = null;
                }
                else {
                    List list0 = G9.G(new gg[]{new me(), new ga(((R4)object0), 1)});  // initializer: Ljava/lang/Object;-><init>()V
                    ZH zH0 = ((VH)object1).d.k(list0);
                    iI0.a(null, zH0);
                    fc0.n(zH0);
                }
                if(pJ0 == null) {
                    int v1 = ((R4)object0).a.length();
                    long v2 = Lk.c(v1, v1);
                    fc0.n(new ZH(((R4)object0).a, v2, 4));
                }
                return true;
            }
            return false;
        }
        long v3 = ((QH)object1).a();
        DC dC0 = lC.c;
        Jj jj0 = z1 ? Jj.A : Jj.B;
        if(!z) {
            v = 3;
        }
        ((tC)object0).c(dC0, new kC(jj0, v3, v, pl.H(v3)));
        return pJ0;
    }
}

