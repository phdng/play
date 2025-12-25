public final class Op implements Cloneable {
    public static final short[] A;
    public static final byte[] B;
    public long[] z;

    static {
        Op.A = new short[]{0, 1, 4, 5, 16, 17, 20, 21, 0x40, 65, 68, 69, 80, 81, 84, 85, 0x100, 0x101, 260, 0x105, 0x110, 273, 276, 277, 320, 321, 324, 325, 0x150, 337, 340, 341, 0x400, 0x401, 0x404, 0x405, 1040, 1041, 1044, 1045, 0x440, 1089, 1092, 1093, 0x450, 1105, 1108, 1109, 0x500, 0x501, 0x504, 0x505, 0x510, 0x511, 1300, 1301, 0x540, 0x541, 0x544, 0x545, 0x550, 0x551, 0x554, 0x555, 0x1000, 0x1001, 4100, 0x1005, 0x1010, 0x1011, 0x1014, 0x1015, 0x1040, 0x1041, 0x1044, 0x1045, 0x1050, 0x1051, 4180, 0x1055, 0x1100, 0x1101, 0x1104, 0x1105, 0x1110, 4369, 4372, 4373, 0x1140, 4417, 4420, 4421, 0x1150, 4433, 4436, 4437, 0x1400, 0x1401, 0x1404, 0x1405, 0x1410, 5137, 5140, 5141, 0x1440, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 0x1500, 0x1501, 5380, 0x1505, 0x1510, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 0x1550, 5457, 5460, 5461, 0x4000, 0x4001, 0x4004, 0x4005, 0x4010, 0x4011, 0x4014, 0x4015, 0x4040, 0x4041, 0x4044, 0x4045, 0x4050, 0x4051, 0x4054, 0x4055, 0x4100, 0x4101, 0x4104, 0x4105, 0x4110, 0x4111, 16660, 0x4115, 0x4140, 16705, 16708, 16709, 0x4150, 0x4151, 0x4154, 0x4155, 0x4400, 0x4401, 0x4404, 0x4405, 0x4410, 0x4411, 0x4414, 0x4415, 0x4440, 0x4441, 0x4444, 0x4445, 0x4450, 0x4451, 0x4454, 0x4455, 0x4500, 0x4501, 0x4504, 0x4505, 0x4510, 0x4511, 0x4514, 0x4515, 0x4540, 0x4541, 0x4544, 0x4545, 0x4550, 0x4551, 0x4554, 0x4555, 0x5000, 0x5001, 0x5004, 0x5005, 0x5010, 0x5011, 20500, 20501, 0x5040, 0x5041, 0x5044, 0x5045, 0x5050, 0x5051, 0x5054, 0x5055, 0x5100, 0x5101, 20740, 0x5105, 0x5110, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 0x5150, 20817, 20820, 20821, 0x5400, 0x5401, 0x5404, 0x5405, 0x5410, 0x5411, 0x5414, 0x5415, 0x5440, 0x5441, 0x5444, 0x5445, 0x5450, 0x5451, 0x5454, 0x5455, 0x5500, 0x5501, 0x5504, 0x5505, 0x5510, 0x5511, 21780, 0x5515, 0x5540, 0x5541, 0x5544, 0x5545, 0x5550, 0x5551, 0x5554, 0x5555};
        Op.B = new byte[]{0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
    }

    public Op(int v) {
        this.z = new long[v];
    }

    public Op(long[] arr_v, int v) {
        if(v == arr_v.length) {
            this.z = arr_v;
            return;
        }
        long[] arr_v1 = new long[v];
        this.z = arr_v1;
        System.arraycopy(arr_v, 0, arr_v1, 0, v);
    }

    public static void a(int v, int v1, int v2, long[] arr_v, long[] arr_v1) {
        for(int v3 = 0; v3 < v2; ++v3) {
            arr_v[v + v3] ^= arr_v1[v1 + v3];
        }
    }

    public final void b(Op op0, int v, int v1) {
        int v2 = v + 0x3F >>> 6;
        if((v1 & 0x3F) == 0) {
            Op.a(v1 >>> 6, 0, v2, this.z, op0.z);
            return;
        }
        long v3 = Op.c(this.z, v1 >>> 6, op0.z, 0, v2, v1 & 0x3F);
        if(v3 != 0L) {
            int v4 = v2 + (v1 >>> 6);
            this.z[v4] ^= v3;
        }
    }

    public static long c(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
        long v4 = 0L;
        for(int v5 = 0; v5 < v2; ++v5) {
            long v6 = arr_v1[v1 + v5];
            arr_v[v + v5] ^= v4 | v6 << v3;
            v4 = v6 >>> 0x40 - v3;
        }
        return v4;
    }

    @Override
    public final Object clone() {
        long[] arr_v = this.z == null ? null : ((long[])this.z.clone());
        Op op0 = new Op();  // initializer: Ljava/lang/Object;-><init>()V
        op0.z = arr_v;
        return op0;
    }

    public static int d(long v) {
        int v1 = 0x20;
        int v2 = (int)(v >>> 0x20);
        if(v2 == 0) {
            v2 = (int)v;
            v1 = 0;
        }
        byte[] arr_b = Op.B;
        if(v2 >>> 16 == 0) {
            return v2 >>> 8 == 0 ? v1 + arr_b[v2] : v1 + (arr_b[v2 >>> 8] + 8);
        }
        return v2 >>> 24 == 0 ? v1 + (arr_b[v2 >>> 16] + 16) : v1 + (arr_b[v2 >>> 24] + 24);
    }

    public final int e() {
        long v1;
        int v = this.z.length;
        do {
            if(v == 0) {
                return 0;
            }
            --v;
            v1 = this.z[v];
        }
        while(v1 == 0L);
        return Op.d(v1) + (v << 6);
    }

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof Op)) {
            return false;
        }
        int v = this.j();
        if(((Op)object0).j() != v) {
            return false;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.z[v1] != ((Op)object0).z[v1]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int v) {
        long v2;
        int v1 = v + 62 >>> 6;
        do {
            if(v1 == 0) {
                return 0;
            }
            --v1;
            v2 = this.z[v1];
        }
        while(v2 == 0L);
        return Op.d(v2) + (v1 << 6);
    }

    public static void g(long[] arr_v, int v) {
        arr_v[v >>> 6] ^= 1L << (v & 0x3F);
    }

    public static void h(int v, int v1, int v2, long[] arr_v, long[] arr_v1) {
        if((v2 & 0x3F) == 0) {
            Op.a(v2 >>> 6, v, v1, arr_v, arr_v1);
            return;
        }
        int v3 = 0x40 - (v2 & 0x3F);
        long v4;
        for(v4 = 0L; true; v4 = v5 << 0x40 - v3) {
            --v1;
            if(v1 < 0) {
                break;
            }
            long v5 = arr_v1[v + v1];
            int v6 = (v2 >>> 6) + 1 + v1;
            arr_v[v6] ^= v4 | v5 >>> v3;
        }
        arr_v[v2 >>> 6] ^= v4;
    }

    @Override
    public final int hashCode() {
        int v = this.j();
        int v1 = 1;
        for(int v2 = 0; v2 < v; ++v2) {
            long v3 = this.z[v2];
            v1 = (v1 * 0x1F ^ ((int)v3)) * 0x1F ^ ((int)(v3 >>> 0x20));
        }
        return v1;
    }

    public static void i(long[] arr_v, int v, long v1) {
        if((v & 0x3F) == 0) {
            arr_v[v >>> 6] ^= v1;
            return;
        }
        arr_v[v >>> 6] ^= v1 << (v & 0x3F);
        long v2 = v1 >>> 0x40 - (v & 0x3F);
        if(v2 != 0L) {
            int v3 = (v >>> 6) + 1;
            arr_v[v3] ^= v2;
        }
    }

    public final int j() {
        long[] arr_v = this.z;
        int v = Math.min(arr_v.length, arr_v.length);
        if(v >= 1) {
            if(arr_v[0] != 0L) {
                while(arr_v[v - 1] == 0L) {
                    --v;
                }
                return v;
            }
            while(arr_v[v - 1] == 0L) {
                if(v - 1 <= 0) {
                    return 0;
                }
                --v;
            }
            return v;
        }
        return 0;
    }

    public static long k(int v) {
        return ((long)(Op.A[v & 0xFF] | Op.A[v >>> 8 & 0xFF] << 16)) & 0xFFFFFFFFL | (((long)(Op.A[v >>> 24] << 16 | Op.A[v >>> 16 & 0xFF])) & 0xFFFFFFFFL) << 0x20;
    }

    public static int l(long[] arr_v, int v, int v1, int[] arr_v1) {
        int v2 = v1 + 0x3F >>> 6;
        if(v < v2) {
            return v;
        }
        int v3 = Math.min(v << 6, (v1 << 1) - 1);
        int v4;
        for(v4 = (v << 6) - v3; v4 >= 0x40; v4 -= 0x40) {
            --v;
        }
        int v5 = Math.max(v1, arr_v1[arr_v1.length - 1] + 0x40);
        int v6 = Math.min(v3 - v5, v1 - (arr_v1.length <= 1 ? 0 : arr_v1[arr_v1.length - 2])) + v4 >> 6;
        if(v6 > 1) {
            int v7 = v - v6;
            v3 = v7 << 6;
            int v8 = v3 - v1;
            int v9 = arr_v1.length;
            while(true) {
                --v9;
                if(v9 < 0) {
                    break;
                }
                Op.h(v7, v - v7, arr_v1[v9] + v8, arr_v, arr_v);
            }
            Op.h(v7, v - v7, v8, arr_v, arr_v);
            while(v > v7) {
                --v;
                arr_v[v] = 0L;
            }
        }
        if(v3 > v5) {
            int v10 = v5 >>> 6;
            while(true) {
                --v;
                if(v <= v10) {
                    break;
                }
                long v11 = arr_v[v];
                if(v11 != 0L) {
                    arr_v[v] = 0L;
                    int v12 = (v << 6) - v1;
                    int v13 = arr_v1.length;
                    while(true) {
                        --v13;
                        if(v13 < 0) {
                            break;
                        }
                        Op.i(arr_v, arr_v1[v13] + v12, v11);
                    }
                    Op.i(arr_v, v12, v11);
                }
            }
            long v14 = arr_v[v10];
            long v15 = v14 >>> (v5 & 0x3F);
            if(v15 != 0L) {
                arr_v[v10] = v14 ^ v15 << (v5 & 0x3F);
                int v16 = v5 - v1;
                int v17 = arr_v1.length;
                while(true) {
                    --v17;
                    if(v17 < 0) {
                        break;
                    }
                    Op.i(arr_v, arr_v1[v17] + v16, v15);
                }
                Op.i(arr_v, v16, v15);
            }
        }
        else {
            v5 = v3;
        }
        if(v5 > v1) {
            while(true) {
                --v5;
                if(v5 < v1) {
                    break;
                }
                if((1L << (v5 & 0x3F) & arr_v[v5 >>> 6]) != 0L) {
                    Op.g(arr_v, v5);
                    int v18 = v5 - v1;
                    int v19 = arr_v1.length;
                    while(true) {
                        --v19;
                        if(v19 < 0) {
                            break;
                        }
                        Op.g(arr_v, arr_v1[v19] + v18);
                    }
                    Op.g(arr_v, v18);
                }
            }
        }
        return v2;
    }

    public static void m(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
        long v4 = 0L;
        for(int v5 = 0; v5 < v2; ++v5) {
            long v6 = arr_v[v + v5];
            arr_v1[v1 + v5] = v4 | v6 << v3;
            v4 = v6 >>> 0x40 - v3;
        }
    }

    @Override
    public final String toString() {
        int v = this.j();
        if(v == 0) {
            return "0";
        }
        int v1 = v - 1;
        StringBuffer stringBuffer0 = new StringBuffer(Long.toBinaryString(this.z[v1]));
        while(true) {
            --v1;
            if(v1 < 0) {
                break;
            }
            String s = Long.toBinaryString(this.z[v1]);
            int v2 = s.length();
            if(v2 < 0x40) {
                stringBuffer0.append("0000000000000000000000000000000000000000000000000000000000000000".substring(v2));
            }
            stringBuffer0.append(s);
        }
        return stringBuffer0.toString();
    }
}

