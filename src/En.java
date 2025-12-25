import java.util.Map;

public final class En implements Vr {
    public final int a;
    public final int b;
    public final Map c;
    public final Fn d;
    public final Kn e;
    public final bj f;

    public En(int v, int v1, Map map0, Fn fn0, Kn kn0, bj bj0) {
        this.a = v;
        this.b = v1;
        this.c = map0;
        this.d = fn0;
        this.e = kn0;
        this.f = bj0;
    }

    @Override  // Vr
    public final int a() {
        return this.a;
    }

    @Override  // Vr
    public final int b() {
        return this.b;
    }

    @Override  // Vr
    public final Map c() {
        return this.c;
    }

    @Override  // Vr
    public final void d() {
        bj bj0 = this.f;
        Kn kn0 = this.e;
        if(this.d.B()) {
            ul ul0 = ((vl)kn0.z.V.c).g0;
            if(ul0 != null) {
                bj0.n(ul0.G);
                return;
            }
        }
        bj0.n(((vl)kn0.z.V.c).G);
    }
}

