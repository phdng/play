import android.text.Layout;

public final class Gs extends bn implements bj {
    public final long A;
    public final float[] B;
    public final Yy C;
    public final Xy D;

    public Gs(long v, float[] arr_f, Yy yy0, Xy xy0) {
        this.A = v;
        this.B = arr_f;
        this.C = yy0;
        this.D = xy0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        Xy xy0;
        Layout layout1;
        float f3;
        float f2;
        lI lI1;
        long v = this.A;
        int v1 = ((Mv)object0).b <= sI.e(v) ? sI.e(v) : ((Mv)object0).b;
        int v2 = ((Mv)object0).c;
        if(v2 >= sI.d(v)) {
            v2 = sI.d(v);
        }
        long v3 = Lk.c(((Mv)object0).a(v1), ((Mv)object0).a(v2));
        Yy yy0 = this.C;
        int v4 = yy0.z;
        s3 s30 = ((Mv)object0).a;
        int v5 = sI.e(v3);
        int v6 = sI.d(v3);
        lI lI0 = s30.d;
        Layout layout0 = lI0.d;
        int v7 = layout0.getText().length();
        if(v5 < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if(v5 >= v7) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if(v6 <= v5) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if(v6 > v7) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        float[] arr_f = this.B;
        if(arr_f.length - v4 < (v6 - v5) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int v8 = layout0.getLineForOffset(v5);
        int v9 = layout0.getLineForOffset(v6 - 1);
        fk fk0 = new fk(lI0);
        if(v8 <= v9) {
            while(true) {
                int v10 = Math.max(v5, layout0.getLineStart(v8));
                int v11 = Math.min(v6, lI0.e(v8));
                float f = lI0.f(v8);
                float f1 = lI0.d(v8);
                boolean z = layout0.getParagraphDirection(v8) == 1;
                int v12 = v10;
                int v13 = v4;
                while(v12 < v11) {
                    boolean z1 = layout0.isRtlCharAt(v12);
                    if(!z || z1) {
                        lI1 = lI0;
                        if(!z || !z1) {
                            layout1 = layout0;
                            if(z || !z1) {
                                f2 = fk0.a(v12, false, false, false);
                                f3 = fk0.a(v12 + 1, true, true, false);
                            }
                            else {
                                f3 = fk0.a(v12, false, false, true);
                                f2 = fk0.a(v12 + 1, true, true, true);
                            }
                        }
                        else {
                            float f4 = fk0.a(v12, false, false, false);
                            layout1 = layout0;
                            f2 = fk0.a(v12 + 1, true, true, false);
                            f3 = f4;
                        }
                    }
                    else {
                        lI1 = lI0;
                        f2 = fk0.a(v12, false, false, true);
                        f3 = fk0.a(v12 + 1, true, true, true);
                        layout1 = layout0;
                    }
                    arr_f[v13] = f2;
                    arr_f[v13 + 1] = f;
                    arr_f[v13 + 2] = f3;
                    arr_f[v13 + 3] = f1;
                    v13 += 4;
                    ++v12;
                    lI0 = lI1;
                    layout0 = layout1;
                }
                if(v8 == v9) {
                    break;
                }
                ++v8;
                v4 = v13;
            }
        }
        int v14 = sI.c(v3) * 4 + yy0.z;
        for(int v15 = yy0.z; true; v15 += 4) {
            xy0 = this.D;
            if(v15 >= v14) {
                break;
            }
            float f5 = xy0.z;
            arr_f[v15 + 1] += f5;
            arr_f[v15 + 3] += f5;
        }
        yy0.z = v14;
        float f6 = xy0.z;
        xy0.z = s30.b() + f6;
        return PJ.a;
    }
}

