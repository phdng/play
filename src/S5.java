import java.io.IOException;

public final class S5 implements Vk, g {
    public A A;
    public final int z;

    public S5(int v) {
        this.z = v;
        super();
    }

    public S5(A a0) {
        this.z = 2;
        super();
        this.A = a0;
    }

    @Override  // Vk
    public final v a() {
        switch(this.z) {
            case 0: {
                return new R5(this.A.i());  // initializer: Ly;-><init>(Lh;)V
            }
            case 1: {
                return new T5(this.A.i(), false);  // initializer: Lz;-><init>(Lh;Z)V
            }
            case 2: {
                return S5.e(this.A);
            }
            case 3: {
                return sd.a(this.A.i());
            }
            default: {
                h h0 = this.A.i();
                if(h0.b < 1) {
                    return sd.b;
                }
                vd vd0 = new vd(h0, false);  // initializer: Lz;-><init>(Lh;Z)V
                vd0.C = -1;
                return vd0;
            }
        }
    }

    @Override  // g
    public final v d() {
        switch(this.z) {
            case 0: {
                try {
                    return new R5(this.A.i());  // initializer: Ly;-><init>(Lh;)V
                }
                catch(IOException iOException1) {
                    throw new IllegalStateException(iOException1.getMessage());
                }
            }
            case 1: {
                try {
                    return new T5(this.A.i(), false);  // initializer: Lz;-><init>(Lh;Z)V
                }
                catch(IOException iOException2) {
                    throw new u(iOException2.getMessage(), iOException2, 0);
                }
            }
            case 2: {
                try {
                    return S5.e(this.A);
                }
                catch(IOException iOException3) {
                    throw new u("unable to get DER object", iOException3, 0);
                }
                catch(IllegalArgumentException illegalArgumentException0) {
                    throw new u("unable to get DER object", illegalArgumentException0, 0);
                }
            }
            case 3: {
                try {
                    return this.a();
                }
                catch(IOException iOException4) {
                    throw new IllegalStateException(iOException4.getMessage());
                }
            }
            default: {
                try {
                    return this.a();
                }
                catch(IOException iOException0) {
                    throw new u(iOException0.getMessage(), iOException0, 0);
                }
            }
        }
    }

    public static Wc e(A a0) {
        try {
            return new Wc(sd.a(a0.i()), 1);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new j(illegalArgumentException0.getMessage(), illegalArgumentException0, 0);
        }
    }
}

