import java.util.Arrays;

public final class Ms {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public Ms(int v) {
        this.a = jB.a;
        this.b = Ol.a;
        this.c = Lm.e;
        if(v < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        this.c(jB.d(v));
    }

    public final int a(int v) {
        long v6;
        int v1 = this.d;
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

    public final Object b(int v) {
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this.d;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.a[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.a[v3 >> 3] >>> v5;
            long v7 = ((long)(v1 & 0x7F)) * 0x101010101010101L ^ v6;
            for(long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L; v8 != 0L; v8 &= v8 - 1L) {
                int v9 = (Long.numberOfTrailingZeros(v8) >> 3) + v3 & v2;
                if(this.b[v9] == v) {
                    return v9 < 0 ? null : this.c[v9];
                }
            }
            if((v6 & ~v6 << 6 & 0x8080808080808080L) != 0L) {
                throw new ArrayIndexOutOfBoundsException(-1);
            }
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final void c(int v) {
        long[] arr_v;
        int v1 = v <= 0 ? 0 : Math.max(7, jB.c(v));
        this.d = v1;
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
        this.f = jB.a(this.d) - this.e;
        this.b = new int[v1];
        this.c = new Object[v1];
    }

    public final void d(int v) {
        long[] arr_v = this.a;
        int[] arr_v1 = this.b;
        Object[] arr_object = this.c;
        int v1 = this.d;
        this.c(v);
        int[] arr_v2 = this.b;
        Object[] arr_object1 = this.c;
        for(int v2 = 0; v2 < v1; ++v2) {
            if((arr_v[v2 >> 3] >> ((v2 & 7) << 3) & 0xFFL) < 0x80L) {
                int v3 = arr_v1[v2];
                int v4 = v3 * 0xCC9E2D51 ^ v3 * 0xCC9E2D51 << 16;
                int v5 = this.a(v4 >>> 7);
                long[] arr_v3 = this.a;
                int v6 = (v5 & 7) << 3;
                arr_v3[v5 >> 3] = arr_v3[v5 >> 3] & ~(0xFFL << v6) | ((long)(v4 & 0x7F)) << v6;
                int v7 = (v5 - 7 & this.d) + (this.d & 7);
                int v8 = (v7 & 7) << 3;
                arr_v3[v7 >> 3] = ~(0xFFL << v8) & arr_v3[v7 >> 3] | ((long)(v4 & 0x7F)) << v8;
                arr_v2[v5] = v3;
                arr_object1[v5] = arr_object[v2];
            }
        }
    }

    @Override
    public final boolean equals(Object object0) {
        int v19;
        int v18;
        long[] arr_v6;
        Object[] arr_object2;
        int[] arr_v5;
        int[] arr_v4;
        int v17;
        int v14;
        int v13;
        long[] arr_v3;
        Object[] arr_object1;
        int v = 0;
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Ms)) {
            return false;
        }
        if(((Ms)object0).e != this.e) {
            return false;
        }
        int[] arr_v = this.b;
        Object[] arr_object = this.c;
        long[] arr_v1 = this.a;
        int v1 = arr_v1.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v1[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                    arr_v5 = arr_v;
                    arr_object2 = arr_object;
                    arr_v6 = arr_v1;
                    v18 = v1;
                }
                else {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    while(v < v4) {
                        if((v3 & 0xFFL) < 0x80L) {
                            int v5 = (v2 << 3) + v;
                            int v6 = arr_v[v5];
                            Object object1 = arr_object[v5];
                            if(object1 == null) {
                                if(((Ms)object0).b(v6) == null) {
                                    ((Ms)object0).getClass();
                                    int v7 = v6 * 0xCC9E2D51 ^ v6 * 0xCC9E2D51 << 16;
                                    int v8 = ((Ms)object0).d;
                                    int v9 = v7 >>> 7 & v8;
                                    int v10 = 0;
                                    while(true) {
                                        long[] arr_v2 = ((Ms)object0).a;
                                        int v11 = (v9 & 7) << 3;
                                        arr_object1 = arr_object;
                                        arr_v3 = arr_v1;
                                        long v12 = arr_v2[v9 >> 3] >>> v11 | arr_v2[(v9 >> 3) + 1] << 0x40 - v11 & -((long)v11) >> 0x3F;
                                        v13 = v1;
                                        v14 = v2;
                                        long v15 = ((long)(v7 & 0x7F)) * 0x101010101010101L ^ v12;
                                        long v16 = v15 - 0x101010101010101L & ~v15 & 0x8080808080808080L;
                                        while(v16 != 0L) {
                                            v17 = v9 + (Long.numberOfTrailingZeros(v16) >> 3) & v8;
                                            arr_v4 = arr_v;
                                            if(((Ms)object0).b[v17] == v6) {
                                                goto label_47;
                                            }
                                            v16 &= v16 - 1L;
                                            arr_v = arr_v4;
                                        }
                                        arr_v4 = arr_v;
                                        if((v12 & ~v12 << 6 & 0x8080808080808080L) == 0L) {
                                            goto label_49;
                                        }
                                        else {
                                            v17 = -1;
                                        }
                                    label_47:
                                        if(v17 < 0) {
                                            return false;
                                        label_49:
                                            v10 += 8;
                                            v9 = v9 + v10 & v8;
                                            v1 = v13;
                                            arr_object = arr_object1;
                                            arr_v1 = arr_v3;
                                            v2 = v14;
                                            arr_v = arr_v4;
                                            continue;
                                        }
                                        goto label_70;
                                    }
                                }
                                return false;
                            }
                            else {
                                arr_v4 = arr_v;
                                arr_object1 = arr_object;
                                arr_v3 = arr_v1;
                                v13 = v1;
                                v14 = v2;
                                if(!object1.equals(((Ms)object0).b(v6))) {
                                    return false;
                                }
                            }
                        }
                        else {
                            arr_v4 = arr_v;
                            arr_object1 = arr_object;
                            arr_v3 = arr_v1;
                            v13 = v1;
                            v14 = v2;
                        }
                    label_70:
                        v3 >>= 8;
                        ++v;
                        arr_object = arr_object1;
                        arr_v1 = arr_v3;
                        v2 = v14;
                        arr_v = arr_v4;
                        v1 = v13;
                    }
                    arr_v5 = arr_v;
                    arr_object2 = arr_object;
                    arr_v6 = arr_v1;
                    v18 = v1;
                    if(v4 != 8) {
                        break;
                    }
                }
                v19 = v2;
                if(v19 == v18) {
                    break;
                }
                v2 = v19 + 1;
                v1 = v18;
                v = 0;
                arr_object = arr_object2;
                arr_v1 = arr_v6;
                arr_v = arr_v5;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int[] arr_v = this.b;
        Object[] arr_object = this.c;
        long[] arr_v1 = this.a;
        int v = arr_v1.length - 2;
        if(v >= 0) {
            int v2 = 0;
            for(int v1 = 0; true; ++v1) {
                long v3 = arr_v1[v1];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            int v6 = (v1 << 3) + v5;
                            int v7 = arr_v[v6];
                            Object object0 = arr_object[v6];
                            v2 += (object0 == null ? 0 : object0.hashCode()) ^ v7;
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

    @Override
    public final String toString() {
        if(this.e == 0) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder("{");
        int[] arr_v = this.b;
        Object[] arr_object = this.c;
        long[] arr_v1 = this.a;
        int v = arr_v1.length - 2;
        if(v >= 0) {
            int v1 = 0;
            int v2 = 0;
            while(true) {
                long v3 = arr_v1[v1];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            int v6 = (v1 << 3) + v5;
                            int v7 = arr_v[v6];
                            String s = arr_object[v6];
                            stringBuilder0.append(v7);
                            stringBuilder0.append("=");
                            if(s == this) {
                                s = "(this)";
                            }
                            stringBuilder0.append(s);
                            ++v2;
                            if(v2 < this.e) {
                                stringBuilder0.append(", ");
                            }
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_31;
                    }
                    break;
                }
            label_31:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

