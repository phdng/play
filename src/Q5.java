import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public final class Q5 implements t {
    public Object A;
    public final int z;

    public Q5() {
        this.z = 1;
        super();
    }

    public Q5(A a0) {
        this.z = 0;
        super();
        this.A = a0;
    }

    @Override  // Vk
    public final v a() {
        if(this.z != 0) {
            return new dd(((he)this.A).b());  // initializer: Ls;-><init>([B)V
        }
        zb zb0 = new zb(((A)this.A));
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        byte[] arr_b = new byte[0x1000];
        int v;
        while((v = zb0.read(arr_b, 0, 0x1000)) >= 0) {
            byteArrayOutputStream0.write(arr_b, 0, v);
        }
        return new P5(byteArrayOutputStream0.toByteArray(), null);
    }

    @Override  // t
    public final InputStream c() {
        return this.z != 0 ? ((he)this.A) : new zb(((A)this.A));
    }

    @Override  // g
    public final v d() {
        if(this.z != 0) {
            try {
                return this.a();
            }
            catch(IOException iOException0) {
                throw new u("IOException converting stream to byte array: " + iOException0.getMessage(), iOException0, 0);
            }
        }
        try {
            zb zb0 = new zb(((A)this.A));
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            byte[] arr_b = new byte[0x1000];
            int v;
            while((v = zb0.read(arr_b, 0, 0x1000)) >= 0) {
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            return new P5(byteArrayOutputStream0.toByteArray(), null);
        }
        catch(IOException iOException1) {
            throw new u("IOException converting stream to byte array: " + iOException1.getMessage(), iOException1, 0);
        }
    }
}

