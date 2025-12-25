import java.util.Arrays;

public final class Us {
    public long[] a;
    public Object[] b;
    public int c;
    public int d;
    public int e;

    public Us() {
        this(6);
    }

    public Us(int v) {
        this.a = jB.a;
        this.b = Lm.e;
        if(v < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        this.f(jB.d(v));
    }

    public final void a(Object object0) {
        this.b[this.d(object0)] = object0;
    }

    public final void b() {
        this.d = 0;
        long[] arr_v = this.a;
        if(arr_v != jB.a) {
            p5.e0(arr_v);
            int v = this.c >> 3;
            this.a[v] |= 0xFFL << ((this.c & 7) << 3);
        }
        Arrays.fill(this.b, 0, this.c, null);
        this.e = jB.a(this.c) - this.d;
    }

    public final boolean c(Object object0) {
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this.c;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.a[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.a[v3 >> 3] >>> v5;
            long v7 = ((long)(v1 & 0x7F)) * 0x101010101010101L ^ v6;
            for(long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L; v8 != 0L; v8 &= v8 - 1L) {
                int v9 = (Long.numberOfTrailingZeros(v8) >> 3) + v3 & v2;
                if(Jk.j(this.b[v9], object0)) {
                    return v9 >= 0;
                }
            }
            if((v6 & ~v6 << 6 & 0x8080808080808080L) != 0L) {
                return false;
            }
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final int d(Object object0) {
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this.c;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.a[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.a[v3 >> 3] >>> v5;
            long v7 = v6 ^ ((long)(v1 & 0x7F)) * 0x101010101010101L;
            for(long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L; v8 != 0L; v8 &= v8 - 1L) {
                int v9 = v3 + (Long.numberOfTrailingZeros(v8) >> 3) & v2;
                if(Jk.j(this.b[v9], object0)) {
                    return v9;
                }
            }
            if(Long.compare(~v6 << 6 & v6 & 0x8080808080808080L, 0L) != 0) {
                int v10 = this.e(v1 >>> 7);
                if(this.e == 0 && (this.a[v10 >> 3] >> ((v10 & 7) << 3) & 0xFFL) != 0xFEL) {
                    if(this.c > 8 && Long.compare(((long)this.d) * 0x20L ^ 0x8000000000000000L, ((long)this.c) * 25L ^ 0x8000000000000000L) <= 0) {
                    }
                    this.i(jB.b(this.c));
                    v10 = this.e(v1 >>> 7);
                }
                ++this.d;
                int v11 = this.e;
                long[] arr_v = this.a;
                long v12 = arr_v[v10 >> 3];
                int v13 = (v10 & 7) << 3;
                this.e = v11 - ((v12 >> v13 & 0xFFL) == 0x80L ? 1 : 0);
                arr_v[v10 >> 3] = v12 & ~(0xFFL << v13) | ((long)(v1 & 0x7F)) << v13;
                int v14 = (v10 - 7 & this.c) + (this.c & 7);
                int v15 = (v14 & 7) << 3;
                arr_v[v14 >> 3] = ~(0xFFL << v15) & arr_v[v14 >> 3] | ((long)(v1 & 0x7F)) << v15;
                return v10;
            }
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final int e(int v) {
        long v6;
        int v1 = this.c;
        int v2 = v & v1;
        int v3 = 0;
        while(true) {
            int v4 = (v2 & 7) << 3;
            long v5 = this.a[(v2 >> 3) + 1] << 0x40 - v4 & -((long)v4) >> 0x3F | this.a[v2 >> 3] >>> v4;
            v6 = v5 & ~v5 << 7 & 0x8080808080808080L;
            if(v6 != 0L) {
                break;
            }
            v3 += 8;
            v2 = v2 + v3 & v1;
        }
        return v2 + (Long.numberOfTrailingZeros(v6) >> 3) & v1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Us)) {
            return false;
        }
        if(((Us)object0).d != this.d) {
            return false;
        }
        Object[] arr_object = this.b;
        long[] arr_v = this.a;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L && !((Us)object0).c(arr_object[(v1 << 3) + v4])) {
                            return false;
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_22;
                    }
                    break;
                }
            label_22:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        return true;
    }

    public final void f(int v) {
        long[] arr_v;
        int v1 = v <= 0 ? 0 : Math.max(7, jB.c(v));
        this.c = v1;
        if(v1 == 0) {
            arr_v = jB.a;
        }
        else {
            int v2 = (v1 + 15 & -8) >> 3;
            long[] arr_v1 = new long[v2];
            Arrays.fill(arr_v1, 0, v2, 0x8080808080808080L);
            arr_v = arr_v1;
        }
        this.a = arr_v;
        arr_v[v1 >> 3] |= 0xFFL << ((v1 & 7) << 3);
        this.e = jB.a(this.c) - this.d;
        this.b = new Object[v1];
    }

    public final boolean g() {
        return this.d == 0;
    }

    public final void h(int v) {
        --this.d;
        long[] arr_v = this.a;
        int v1 = (v & 7) << 3;
        arr_v[v >> 3] = arr_v[v >> 3] & ~(0xFFL << v1) | 0xFEL << v1;
        int v2 = (v - 7 & this.c) + (this.c & 7);
        int v3 = (v2 & 7) << 3;
        arr_v[v2 >> 3] = arr_v[v2 >> 3] & ~(0xFFL << v3) | 0xFEL << v3;
        this.b[v] = null;
    }

    @Override
    public final int hashCode() {
        Object[] arr_object = this.b;
        long[] arr_v = this.a;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v2 = 0;
            for(int v1 = 0; true; ++v1) {
                long v3 = arr_v[v1];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            Object object0 = arr_object[(v1 << 3) + v5];
                            v2 += (object0 == null ? 0 : object0.hashCode());
                        }
                        v3 >>= 8;
                    }
                    if(v4 != 8) {
                        return v2;
                    }
                }
                if(v1 == v) {
                    break;
                }
            }
            return v2;
        }
        return 0;
    }

    public final void i(int v) {
        int v7;
        long[] arr_v = this.a;
        Object[] arr_object = this.b;
        int v1 = this.c;
        this.f(v);
        Object[] arr_object1 = this.b;
        for(int v2 = 0; v2 < v1; v2 = v7 + 1) {
            if((arr_v[v2 >> 3] >> ((v2 & 7) << 3) & 0xFFL) < 0x80L) {
                Object object0 = arr_object[v2];
                int v3 = object0 == null ? 0 : object0.hashCode();
                int v4 = v3 * 0xCC9E2D51 ^ v3 * 0xCC9E2D51 << 16;
                int v5 = this.e(v4 >>> 7);
                long[] arr_v1 = this.a;
                int v6 = (v5 & 7) << 3;
                v7 = v2;
                arr_v1[v5 >> 3] = arr_v1[v5 >> 3] & ~(0xFFL << v6) | ((long)(v4 & 0x7F)) << v6;
                int v8 = (v5 - 7 & this.c) + (this.c & 7);
                int v9 = (v8 & 7) << 3;
                arr_v1[v8 >> 3] = ~(0xFFL << v9) & arr_v1[v8 >> 3] | ((long)(v4 & 0x7F)) << v9;
                arr_object1[v5] = object0;
            }
            else {
                v7 = v2;
            }
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("[");
        Object[] arr_object = this.b;
        long[] arr_v = this.a;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v1];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            Object object0 = arr_object[(v1 << 3) + v5];
                            if(v2 == -1) {
                                stringBuilder0.append("...");
                                return stringBuilder0.toString();
                            }
                            if(v2 != 0) {
                                stringBuilder0.append(", ");
                            }
                            stringBuilder0.append((object0 == this ? "(this)" : String.valueOf(object0)));
                            ++v2;
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_26;
                    }
                    break;
                }
            label_26:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

