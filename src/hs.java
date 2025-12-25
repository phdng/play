import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

public final class Hs {
    public final gb a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public Hs(gb gb0, long v, int v1, boolean z) {
        int v7;
        this.a = gb0;
        this.b = v1;
        if(xb.j(v) != 0 || xb.i(v) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        boolean z1 = false;
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = (ArrayList)gb0.b;
        int v2 = arrayList1.size();
        int v3 = 0;
        int v4 = 0;
        float f = 0.0f;
        while(v3 < v2) {
            Nv nv0 = (Nv)arrayList1.get(v3);
            w3 w30 = nv0.a;
            int v5 = xb.h(v);
            if(xb.c(v)) {
                int v6 = xb.g(v) - ((int)(((float)Math.ceil(f))));
                v7 = v6 >= 0 ? v6 : 0;
            }
            else {
                v7 = xb.g(v);
            }
            long v8 = Fd.e(v5, v7, 5);
            s3 s30 = new s3(w30, this.b - v4, z, v8);
            float f1 = s30.b() + f;
            int v9 = v4 + s30.d.e;
            arrayList0.add(new Mv(s30, nv0.b, nv0.c, v4, v9, f, f1));
            if(s30.d.c || v9 == this.b && v3 != G9.F(((ArrayList)this.a.b))) {
                z1 = true;
                f = f1;
                v4 = v9;
                break;
            }
            ++v3;
            f = f1;
            v4 = v9;
        }
        this.e = f;
        this.f = v4;
        this.c = z1;
        this.h = arrayList0;
        this.d = (float)xb.h(v);
        ArrayList arrayList2 = new ArrayList(arrayList0.size());
        int v10 = arrayList0.size();
        for(int v11 = 0; v11 < v10; ++v11) {
            Mv mv0 = (Mv)arrayList0.get(v11);
            Object object0 = mv0.a.f;
            ArrayList arrayList3 = new ArrayList(((List)object0).size());
            int v12 = ((List)object0).size();
            for(int v13 = 0; v13 < v12; ++v13) {
                Vy vy0 = (Vy)((List)object0).get(v13);
                arrayList3.add((vy0 == null ? null : vy0.f(pl.d(0.0f, mv0.f))));
            }
            L9.L(arrayList2, arrayList3);
        }
        if(arrayList2.size() < ((List)this.a.c).size()) {
            int v14 = ((List)this.a.c).size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(v14);
            for(int v15 = 0; v15 < v14; ++v15) {
                arrayList4.add(null);
            }
            arrayList2 = F9.W(arrayList2, arrayList4);
        }
        this.g = arrayList2;
    }

    public static void a(Hs hs0, W7 w70, long v, aD aD0, iH iH0, Nf nf0) {
        w70.f();
        ArrayList arrayList0 = hs0.h;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            Mv mv0 = (Mv)arrayList0.get(v2);
            mv0.a.e(w70, v, aD0, iH0, nf0, 3);
            w70.p(0.0f, mv0.a.b());
        }
        w70.b();
    }

    public static void b(Hs hs0, W7 w70, j7 j70, float f, aD aD0, iH iH0, Nf nf0) {
        w70.f();
        ArrayList arrayList0 = hs0.h;
        if(arrayList0.size() <= 1) {
            CM.o(hs0, w70, j70, f, aD0, iH0, nf0, 3);
        }
        else if(j70 instanceof GE) {
            CM.o(hs0, w70, j70, f, aD0, iH0, nf0, 3);
        }
        else if(j70 instanceof YC) {
            int v = arrayList0.size();
            float f1 = 0.0f;
            float f2 = 0.0f;
            for(int v2 = 0; v2 < v; ++v2) {
                Mv mv0 = (Mv)arrayList0.get(v2);
                f2 += mv0.a.b();
                f1 = Math.max(f1, mv0.a.c());
            }
            Shader shader0 = ((YC)j70).b(Jk.d(f1, f2));
            Matrix matrix0 = new Matrix();
            shader0.getLocalMatrix(matrix0);
            int v3 = arrayList0.size();
            for(int v1 = 0; v1 < v3; ++v1) {
                Object object0 = arrayList0.get(v1);
                k7 k70 = new k7(shader0);
                ((Mv)object0).a.f(w70, k70, f, aD0, iH0, nf0, 3);
                w70.p(0.0f, ((Mv)object0).a.b());
                matrix0.setTranslate(0.0f, -((Mv)object0).a.b());
                shader0.setLocalMatrix(matrix0);
            }
        }
        w70.b();
    }

    public final void c(int v) {
        gb gb0 = this.a;
        if(v < 0 || v >= ((R4)gb0.a).a.length()) {
            throw new IllegalArgumentException(("offset(" + v + ") is out of bounds [0, " + ((R4)gb0.a).a.length() + ')').toString());
        }
    }

    public final void d(int v) {
        gb gb0 = this.a;
        if(v < 0 || v > ((R4)gb0.a).a.length()) {
            throw new IllegalArgumentException(("offset(" + v + ") is out of bounds [0, " + ((R4)gb0.a).a.length() + ']').toString());
        }
    }

    public final void e(int v) {
        int v1 = this.f;
        if(v < 0 || v >= v1) {
            throw new IllegalArgumentException(("lineIndex(" + v + ") is out of bounds [0, " + v1 + ')').toString());
        }
    }
}

