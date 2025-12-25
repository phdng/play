import android.graphics.Path;
import java.util.List;

public final class O6 extends bn implements bj {
    public final int A;
    public final Object B;
    public final Object C;
    public final Object D;
    public final Object E;
    public final Object F;
    public final Object G;

    public O6(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, int v) {
        this.A = v;
        this.B = object0;
        this.C = object1;
        this.D = object2;
        this.E = object3;
        this.F = object4;
        this.G = object5;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        Path path0;
        if(this.A != 0) {
            float f = (float)Math.floor(((Mf)object0).O(W8.c));
            long v = ((M9)((YE)this.B).getValue()).a;
            long v1 = ((M9)((YE)this.C).getValue()).a;
            float f1 = ((Mf)object0).O(W8.d);
            CF cF0 = new CF(f, 0.0f, 0, 0, 30);
            float f2 = xD.d(((Mf)object0).d());
            uh uh0 = uh.a;
            if(M9.d(v, v1)) {
                Mf.y(((Mf)object0), v, 0L, Jk.d(f2, f2), Lm.b(f1, f1), uh0, 0xE2);
            }
            else {
                float f3 = f2 - 2.0f * f;
                float f4 = Math.max(0.0f, f1 - f);
                Mf.y(((Mf)object0), v, pl.d(f, f), Jk.d(f3, f3), Lm.b(f4, f4), uh0, 0xE0);
                float f5 = f1 - f / 2.0f;
                Mf.y(((Mf)object0), v1, pl.d(f / 2.0f, f / 2.0f), Jk.d(f2 - f, f2 - f), Lm.b(f5, f5), cF0, 0xE0);
            }
            long v2 = ((M9)((YE)this.D).getValue()).a;
            float f6 = ((Number)((YI)this.E).G.getValue()).floatValue();
            float f7 = ((Number)((YI)this.F).G.getValue()).floatValue();
            CF cF1 = new CF(f, 0.0f, 2, 0, 26);
            float f8 = xD.d(((Mf)object0).d());
            R8 r80 = (R8)this.G;
            r80.a.c();
            x3 x30 = r80.a;
            x30.a.moveTo(0.2f * f8, (f7 * 0.5f + (1.0f - f7) * 0.5f) * f8);
            x30.a.lineTo((f7 * 0.5f + (1.0f - f7) * 0.4f) * f8, (f7 * 0.5f + (1.0f - f7) * 0.7f) * f8);
            x30.a.lineTo(0.8f * f8, f8 * (f7 * 0.5f + (1.0f - f7) * 0.3f));
            y3 y30 = r80.b;
            if(x30 == null) {
                path0 = null;
            }
            else {
                y30.getClass();
                if(!(x30 instanceof x3)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                path0 = x30.a;
            }
            y30.a.setPath(path0, false);
            r80.c.c();
            y30.a(0.0f, y30.a.getLength() * f6, r80.c);
            ((Mf)object0).d0(r80.c, v2, 1.0f, cF1, null, 3);
            return PJ.a;
        }
        Sw[] arr_sw = (Sw[])this.B;
        int v4 = 0;
        for(int v3 = 0; v4 < arr_sw.length; ++v3) {
            M6.b(((Zp)object0), arr_sw[v4], ((Rr)((List)this.C).get(v3)), ((Wr)this.D).getLayoutDirection(), ((Yy)this.E).z, ((Yy)this.F).z, ((P6)this.G).a);
            ++v4;
        }
        return PJ.a;
    }
}

