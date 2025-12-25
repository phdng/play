public final class T8 extends bn implements Zi {
    public final int A;
    public final Object B;
    public final boolean C;

    public T8(bj bj0, boolean z, int v) {
        this.A = v;
        this.B = bj0;
        this.C = z;
        super(0);
    }

    public T8(boolean z, n2 n20) {
        this.A = 2;
        this.C = z;
        this.B = n20;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        switch(this.A) {
            case 0: {
                ((bj)this.B).n(Boolean.valueOf(!this.C));
                return PJ.a;
            }
            case 1: {
                ((bj)this.B).n(Boolean.valueOf(!this.C));
                return PJ.a;
            }
            default: {
                n2 n20 = (n2)this.B;
                if(this.C) {
                    n20.clearFocus();
                    return PJ.a;
                }
                n20.requestFocus();
                return PJ.a;
            }
        }
    }
}

