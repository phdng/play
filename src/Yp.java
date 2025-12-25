import androidx.compose.ui.node.a;
import java.util.Map;

public abstract class Yp extends Sw implements Wr {
    public boolean E;
    public boolean F;
    public final Zp G;

    public Yp() {
        this.G = new Zp(0, this);
    }

    @Override  // Vl
    public boolean B() {
        return false;
    }

    @Override  // Wr
    public final Vr T(int v, int v1, Map map0, bj bj0) {
        if((v & 0xFF000000) != 0 || (0xFF000000 & v1) != 0) {
            throw new IllegalStateException(("Size(" + v + " x " + v1 + ") is out of range. Each dimension must be between 0 and 16777215.").toString());
        }
        return new Xp(v, v1, map0, bj0, this);
    }

    @Override  // Sw
    public final int V(ek ek0) {
        if(!this.o0()) {
            return 0x80000000;
        }
        int v = this.h0(ek0);
        return v == 0x80000000 ? 0x80000000 : v + ((int)(this.D & 0xFFFFFFFFL));
    }

    public abstract int h0(ek arg1);

    public abstract Yp i0();

    public abstract boolean o0();

    public abstract Vr q0();

    public abstract long s0();

    public static void t0(Jt jt0) {
        a a0 = jt0.H;
        if(!Jk.j((jt0.I == null ? null : jt0.I.H), a0)) {
            a0.W.o.S.f();
            return;
        }
        I1 i10 = a0.W.o.i();
        if(i10 != null) {
            wn wn0 = ((An)i10).S;
            if(wn0 != null) {
                wn0.f();
            }
        }
    }

    public abstract void u0();
}

