import java.io.IOException;

public class V5 implements Vk, g {
    public final int A;
    public final A B;
    public final int z;

    public V5(int v, int v1, A a0) {
        this.z = v;
        this.A = v1;
        this.B = a0;
    }

    @Override  // Vk
    public v a() {
        return this.B.h(this.z, this.A);
    }

    @Override  // g
    public final v d() {
        try {
            return this.a();
        }
        catch(IOException iOException0) {
            throw new u(iOException0.getMessage(), 0);
        }
    }
}

