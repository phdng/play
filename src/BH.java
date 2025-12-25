import java.util.Iterator;

public final class Bh implements LC {
    public final int a;
    public final Object b;
    public final Object c;

    public Bh(int v, bj bj0, Object object0) {
        this.a = v;
        this.b = object0;
        this.c = bj0;
        super();
    }

    public Bh(LC lC0, bj bj0) {
        this.a = 2;
        super();
        this.b = lC0;
        this.c = (bn)bj0;
    }

    @Override  // LC
    public final Iterator iterator() {
        switch(this.a) {
            case 0: {
                return new Ah(this);
            }
            case 1: {
                return new sj(this);
            }
            default: {
                return new UI(this);
            }
        }
    }
}

