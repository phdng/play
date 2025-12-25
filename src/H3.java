import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public final class H3 extends E implements dz {
    public final boolean B;
    public final float C;
    public final Ws D;
    public final Ws E;
    public final ViewGroup F;
    public Xz G;
    public final Wv H;
    public final Wv I;
    public long J;
    public int K;
    public final K L;

    public H3(boolean z, float f, Ws ws0, Ws ws1, ViewGroup viewGroup0) {
        super(ws1, z);
        this.B = z;
        this.C = f;
        this.D = ws0;
        this.E = ws1;
        this.F = viewGroup0;
        this.H = ol.G(null, B1.j0);
        this.I = ol.G(Boolean.TRUE, B1.j0);
        this.J = xD.b;
        this.K = -1;
        this.L = new K(3, this);
    }

    @Override  // dz
    public final void a() {
        this.m();
    }

    @Override  // dz
    public final void b() {
    }

    @Override  // dz
    public final void c() {
        this.m();
    }

    @Override  // fl
    public final void d(xn xn0) {
        int v1;
        Y7 y70 = xn0.z;
        this.J = y70.d();
        float f = this.C;
        if(Float.isNaN(f)) {
            long v = y70.d();
            v1 = Pr.z(Wz.a(xn0, this.B, v));
        }
        else {
            v1 = y70.g(f);
        }
        this.K = v1;
        long v2 = ((M9)this.D.getValue()).a;
        float f1 = ((Nz)this.E.getValue()).d;
        xn0.b();
        this.g(xn0, f, v2);
        W7 w70 = y70.A.o();
        ((Boolean)this.I.getValue()).booleanValue();
        Yz yz0 = (Yz)this.H.getValue();
        if(yz0 != null) {
            yz0.c(y70.d(), this.K, v2, f1);
            yz0.draw(((V1)w70).a);
        }
    }

    @Override  // E
    public final void e(Ix ix0, Ec ec0) {
        Xz xz0 = this.G;
        if(xz0 == null) {
            ViewGroup viewGroup0 = this.F;
            int v = viewGroup0.getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view0 = viewGroup0.getChildAt(v1);
                if(view0 instanceof Xz) {
                    this.G = (Xz)view0;
                    break;
                }
            }
            if(this.G == null) {
                Xz xz1 = new Xz(viewGroup0.getContext());
                viewGroup0.addView(xz1);
                this.G = xz1;
            }
            xz0 = this.G;
        }
        G7 g70 = xz0.C;
        Yz yz0 = (Yz)((LinkedHashMap)g70.A).get(this);
        if(yz0 == null) {
            yz0 = (Yz)(xz0.B.isEmpty() ? null : xz0.B.remove(0));
            LinkedHashMap linkedHashMap0 = (LinkedHashMap)g70.B;
            LinkedHashMap linkedHashMap1 = (LinkedHashMap)g70.A;
            if(yz0 == null) {
                ArrayList arrayList0 = xz0.A;
                if(xz0.D > G9.F(arrayList0)) {
                    yz0 = new Yz(xz0.getContext());  // initializer: Landroid/view/View;-><init>(Landroid/content/Context;)V
                    xz0.addView(yz0);
                    arrayList0.add(yz0);
                }
                else {
                    yz0 = (Yz)arrayList0.get(xz0.D);
                    H3 h30 = (H3)linkedHashMap0.get(yz0);
                    if(h30 != null) {
                        h30.H.setValue(null);
                        Yz yz1 = (Yz)linkedHashMap1.get(h30);
                        if(yz1 != null) {
                            H3 h31 = (H3)linkedHashMap0.remove(yz1);
                        }
                        linkedHashMap1.remove(h30);
                        yz0.a();
                    }
                }
                int v2 = xz0.D;
                xz0.D = v2 < xz0.z - 1 ? v2 + 1 : 0;
            }
            linkedHashMap1.put(this, yz0);
            linkedHashMap0.put(yz0, this);
        }
        long v3 = this.J;
        int v4 = this.K;
        long v5 = ((M9)this.D.getValue()).a;
        float f = ((Nz)this.E.getValue()).d;
        boolean z = this.B;
        if(yz0.z == null || !Boolean.valueOf(z).equals(yz0.A)) {
            UJ uJ0 = new UJ(z);
            yz0.setBackground(uJ0);
            yz0.z = uJ0;
            yz0.A = Boolean.valueOf(z);
        }
        UJ uJ1 = yz0.z;
        yz0.D = this.L;
        yz0.c(v3, v4, v5, f);
        if(z) {
            uJ1.setHotspot(Wt.d(ix0.a), Wt.e(ix0.a));
        }
        else {
            uJ1.setHotspot(((float)uJ1.getBounds().centerX()), ((float)uJ1.getBounds().centerY()));
        }
        yz0.b(true);
        this.H.setValue(yz0);
    }

    @Override  // E
    public final void l(Ix ix0) {
        Yz yz0 = (Yz)this.H.getValue();
        if(yz0 != null) {
            yz0.b(false);
        }
    }

    public final void m() {
        Xz xz0 = this.G;
        if(xz0 != null) {
            this.H.setValue(null);
            G7 g70 = xz0.C;
            Yz yz0 = (Yz)((LinkedHashMap)g70.A).get(this);
            if(yz0 != null) {
                yz0.a();
                LinkedHashMap linkedHashMap0 = (LinkedHashMap)g70.A;
                Yz yz1 = (Yz)linkedHashMap0.get(this);
                if(yz1 != null) {
                    H3 h30 = (H3)((LinkedHashMap)g70.B).remove(yz1);
                }
                linkedHashMap0.remove(this);
                xz0.B.add(yz0);
            }
        }
    }
}

