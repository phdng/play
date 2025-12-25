import java.util.Arrays;

public abstract class Ol {
    public static final int[] a;

    static {
        long[] arr_v = jB.a;
        int v = jB.d(0);
        int v1 = v <= 0 ? 0 : Math.max(7, jB.c(v));
        if(v1 != 0) {
            int v2 = (v1 + 15 & -8) >> 3;
            long[] arr_v1 = new long[v2];
            Arrays.fill(arr_v1, 0, v2, 0x8080808080808080L);
            arr_v = arr_v1;
        }
        arr_v[v1 >> 3] |= 0xFFL << ((v1 & 7) << 3);
        new int[v1];
        Ol.a = new int[0];
    }
}

