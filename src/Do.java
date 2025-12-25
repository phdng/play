import java.util.LinkedHashMap;
import java.util.List;

public final class Do {
    public final int a;
    public final List b;
    public final m6 c;
    public final jn d;
    public final boolean e;
    public final int f;
    public final long g;
    public final Object h;
    public final Object i;
    public final vo j;
    public int k;
    public final int l;
    public final int m;
    public final int n;
    public boolean o;
    public int p;
    public final int[] q;

    public Do(int v, List list0, m6 m60, n6 n60, jn jn0, boolean z, int v1, int v2, int v3, long v4, Object object0, Object object1, vo vo0) {
        this.a = v;
        this.b = list0;
        this.c = m60;
        this.d = jn0;
        this.e = z;
        this.f = v3;
        this.g = v4;
        this.h = object0;
        this.i = object1;
        this.j = vo0;
        this.p = 0x80000000;
        int v5 = list0.size();
        int v6 = 0;
        int v8 = 0;
        int v9 = 0;
        for(int v7 = 0; v7 < v5; ++v7) {
            Sw sw0 = (Sw)list0.get(v7);
            v8 += sw0.A;
            v9 = Math.max(v9, sw0.z);
        }
        this.l = v8;
        int v10 = v8 + this.f;
        if(v10 >= 0) {
            v6 = v10;
        }
        this.m = v6;
        this.n = v9;
        this.q = new int[this.b.size() * 2];
    }

    public final long a(int v) {
        return ol.b(this.q[v * 2], this.q[v * 2 + 1]);
    }

    public final void b(Zp zp0) {
        if(this.p == 0x80000000) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list0 = this.b;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Sw sw0 = (Sw)list0.get(v1);
            long v2 = this.a(v1);
            so so0 = (so)((LinkedHashMap)this.j.a).get(this.h);
            ni ni0 = Rn.a;
            if(this.e) {
                v2 = ((long)(this.p - ((int)(v2 & 0xFFFFFFFFL)) - sw0.A)) & 0xFFFFFFFFL | ((long)(((int)(v2 >> 0x20)))) << 0x20;
            }
            zp0.getClass();
            Zp.j(sw0, ((long)(((int)(v2 & 0xFFFFFFFFL)) + ((int)(0xFFFFFFFFL & this.g)))) & 0xFFFFFFFFL | ((long)(((int)(v2 >> 0x20)) + ((int)(this.g >> 0x20)))) << 0x20, 0.0f, ni0);
        }
    }

    public final void c(int v, int v1, int v2) {
        this.k = v;
        this.p = v2;
        List list0 = this.b;
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            Sw sw0 = (Sw)list0.get(v4);
            m6 m60 = this.c;
            if(m60 == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
            }
            this.q[v4 * 2] = m60.a(sw0.z, v1, this.d);
            this.q[v4 * 2 + 1] = v;
            v += sw0.A;
        }
    }
}

