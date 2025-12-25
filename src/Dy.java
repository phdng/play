import java.io.Serializable;

public final class Dy extends Ey implements Serializable {
    @Override  // Ey
    public final int a(int v) {
        return Ey.A.a(v);
    }

    @Override  // Ey
    public final int b() {
        return Ey.A.b();
    }

    @Override  // Ey
    public final int c(int v, int v1) {
        return Ey.A.c(97, v1);
    }
}

