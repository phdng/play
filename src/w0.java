import java.util.Arrays;

public abstract class w0 {
    public int A;
    public int B;
    public NF C;
    public x0[] z;

    public final x0 c() {
        NF nF0;
        x0 x00;
        synchronized(this) {
            x0[] arr_x0 = this.z;
            if(arr_x0 == null) {
                arr_x0 = this.f();
                this.z = arr_x0;
            }
            else if(this.A >= arr_x0.length) {
                Object[] arr_object = Arrays.copyOf(arr_x0, arr_x0.length * 2);
                this.z = (x0[])arr_object;
                arr_x0 = (x0[])arr_object;
            }
            int v1 = this.B;
            do {
                x00 = arr_x0[v1];
                if(x00 == null) {
                    x00 = this.e();
                    arr_x0[v1] = x00;
                }
                ++v1;
                v1 = v1 < arr_x0.length ? v1 + 1 : 0;
            }
            while(!x00.a(this));
            this.B = v1;
            ++this.A;
            nF0 = this.C;
        }
        if(nF0 != null) {
            nF0.w(1);
        }
        return x00;
    }

    public abstract x0 e();

    public abstract x0[] f();

    public final void g(x0 x00) {
        Pb[] arr_pb;
        NF nF0;
        synchronized(this) {
            int v1 = this.A - 1;
            this.A = v1;
            nF0 = this.C;
            if(v1 == 0) {
                this.B = 0;
            }
            arr_pb = x00.b(this);
        }
        for(int v2 = 0; v2 < arr_pb.length; ++v2) {
            Pb pb0 = arr_pb[v2];
            if(pb0 != null) {
                pb0.l(PJ.a);
            }
        }
        if(nF0 != null) {
            nF0.w(-1);
        }
    }

    public final NF h() {
        synchronized(this) {
            NF nF0 = this.C;
            if(nF0 == null) {
                int v1 = this.A;
                nF0 = new NF(1, 0x7FFFFFFF, 2);  // initializer: LjD;-><init>(III)V
                nF0.q(v1);
                this.C = nF0;
            }
            return nF0;
        }
    }
}

