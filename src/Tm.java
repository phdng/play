public final class Tm extends o {
    public Vc z;

    @Override  // g
    public final v d() {
        return this.z;
    }

    @Override
    public final String toString() {
        int v;
        StringBuilder stringBuilder0;
        byte[] arr_b = this.z.s();
        if(arr_b.length == 1) {
            stringBuilder0 = new StringBuilder("KeyUsage: 0x");
            v = arr_b[0] & 0xFF;
        }
        else {
            stringBuilder0 = new StringBuilder("KeyUsage: 0x");
            v = arr_b[0] & 0xFF | (arr_b[1] & 0xFF) << 8;
        }
        stringBuilder0.append(Integer.toHexString(v));
        return stringBuilder0.toString();
    }
}

