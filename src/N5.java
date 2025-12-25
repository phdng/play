import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public final class N5 implements d {
    public yb A;
    public final A z;

    public N5(A a0) {
        this.z = a0;
    }

    @Override  // Vk
    public final v a() {
        return N5.e(this.z);
    }

    @Override  // d
    public final InputStream b() {
        yb yb0 = new yb(this.z);
        this.A = yb0;
        return yb0;
    }

    @Override  // g
    public final v d() {
        try {
            return N5.e(this.z);
        }
        catch(IOException iOException0) {
            throw new u("IOException converting stream to byte array: " + iOException0.getMessage(), iOException0, 0);
        }
    }

    public static M5 e(A a0) {
        yb yb0 = new yb(a0);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        byte[] arr_b = new byte[0x1000];
        int v;
        while((v = yb0.read(arr_b, 0, 0x1000)) >= 0) {
            byteArrayOutputStream0.write(arr_b, 0, v);
        }
        return new M5(byteArrayOutputStream0.toByteArray(), yb0.B);
    }

    @Override  // d
    public final int f() {
        return this.A.B;
    }
}

