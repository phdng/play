import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Co implements Vr {
    public final Do a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final Object g;
    public final int h;
    public final int i;
    public final int j;
    public final Vr k;

    public Co(Do do0, int v, boolean z, float f, Vr vr0, float f1, boolean z1, List list0, int v1, int v2, int v3) {
        this.a = do0;
        this.b = v;
        this.c = z;
        this.d = f;
        this.e = f1;
        this.f = z1;
        this.g = list0;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        this.k = vr0;
    }

    @Override  // Vr
    public final int a() {
        return this.k.a();
    }

    @Override  // Vr
    public final int b() {
        return this.k.b();
    }

    @Override  // Vr
    public final Map c() {
        return this.k.c();
    }

    @Override  // Vr
    public final void d() {
        this.k.d();
    }

    public final boolean e(int v, boolean z) {
        if(!this.f) {
            Object object0 = this.g;
            if(!((List)object0).isEmpty()) {
                Do do0 = this.a;
                if(do0 != null) {
                    int v1 = this.b - v;
                    if(v1 >= 0 && v1 < do0.m) {
                        Do do1 = (Do)F9.O(((List)object0));
                        Do do2 = (Do)F9.U(((List)object0));
                        if(!do1.o && !do2.o) {
                            int v2 = this.i;
                            int v3 = this.h;
                            if(v >= 0) {
                                if(Math.min(v3 - do1.k, v2 - do2.k) > v) {
                                label_16:
                                    this.b -= v;
                                    int v4 = ((List)object0).size();
                                    for(int v5 = 0; v5 < v4; ++v5) {
                                        Do do3 = (Do)((List)object0).get(v5);
                                        if(!do3.o) {
                                            do3.k += v;
                                            int[] arr_v = do3.q;
                                            for(int v6 = 0; v6 < arr_v.length; ++v6) {
                                                if(v6 % 2 == 1) {
                                                    arr_v[v6] += v;
                                                }
                                            }
                                            if(z) {
                                                int v7 = do3.b.size();
                                                for(int v8 = 0; v8 < v7; ++v8) {
                                                    so so0 = (so)((LinkedHashMap)do3.j.a).get(do3.h);
                                                }
                                            }
                                        }
                                    }
                                    this.d = (float)v;
                                    if(!this.c && v > 0) {
                                        this.c = true;
                                    }
                                    return true;
                                }
                            }
                            else if(Math.min(do1.k + do1.m - v3, do2.k + do2.m - v2) > -v) {
                                goto label_16;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}

