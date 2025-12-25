import java.text.BreakIterator;

public final class E0 extends D0 {
    public final int c;
    public Object d;
    public static E0 e;
    public static E0 f;
    public static E0 g;

    public E0(int v) {
        this.c = v;
        super();
    }

    @Override  // D0
    public final int[] a(int v) {
        int v1;
        switch(this.c) {
            case 0: {
                int v3 = (this.a == null ? null : this.a).length();
                if(v3 > 0 && v < v3) {
                    if(v < 0) {
                        v = 0;
                    }
                    while(true) {
                        BreakIterator breakIterator0 = (BreakIterator)this.d;
                        if(breakIterator0 == null) {
                            breakIterator0 = null;
                        }
                        if(breakIterator0.isBoundary(v)) {
                            break;
                        }
                        BreakIterator breakIterator1 = (BreakIterator)this.d;
                        if(breakIterator1 == null) {
                            breakIterator1 = null;
                        }
                        v = breakIterator1.following(v);
                        if(v == -1) {
                            return null;
                        }
                    }
                    BreakIterator breakIterator2 = (BreakIterator)this.d;
                    if(breakIterator2 == null) {
                        breakIterator2 = null;
                    }
                    int v4 = breakIterator2.following(v);
                    return v4 == -1 ? null : this.b(v, v4);
                }
                return null;
            }
            case 1: {
                if((this.a == null ? null : this.a).length() > 0 && v < (this.a == null ? null : this.a).length()) {
                    if(v < 0) {
                        v = 0;
                    }
                    while(!this.g(v) && (!this.g(v) || v != 0 && this.g(v - 1))) {
                        BreakIterator breakIterator3 = (BreakIterator)this.d;
                        if(breakIterator3 == null) {
                            breakIterator3 = null;
                        }
                        v = breakIterator3.following(v);
                        if(v == -1) {
                            return null;
                        }
                        if(false) {
                            break;
                        }
                    }
                    BreakIterator breakIterator4 = (BreakIterator)this.d;
                    if(breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    int v5 = breakIterator4.following(v);
                    return v5 == -1 || !this.f(v5) ? null : this.b(v, v5);
                }
                return null;
            }
            default: {
                if((this.a == null ? null : this.a).length() > 0 && v < (this.a == null ? null : this.a).length()) {
                    Az az0 = Az.A;
                    if(v < 0) {
                        oI oI0 = (oI)this.d;
                        if(oI0 == null) {
                            oI0 = null;
                        }
                        v1 = oI0.f(0);
                    }
                    else {
                        oI oI1 = (oI)this.d;
                        if(oI1 == null) {
                            oI1 = null;
                        }
                        int v2 = oI1.f(v);
                        v1 = this.d(v2, az0) == v ? v2 : v2 + 1;
                    }
                    oI oI2 = (oI)this.d;
                    if(oI2 == null) {
                        oI2 = null;
                    }
                    return v1 >= oI2.b.f ? null : this.b(this.d(v1, az0), this.d(v1, Az.z) + 1);
                }
                return null;
            }
        }
    }

    @Override  // D0
    public final int[] c(int v) {
        int v1;
        switch(this.c) {
            case 0: {
                int v3 = (this.a == null ? null : this.a).length();
                if(v3 > 0 && v > 0) {
                    if(v > v3) {
                        v = v3;
                    }
                    while(true) {
                        BreakIterator breakIterator0 = (BreakIterator)this.d;
                        if(breakIterator0 == null) {
                            breakIterator0 = null;
                        }
                        if(breakIterator0.isBoundary(v)) {
                            break;
                        }
                        BreakIterator breakIterator1 = (BreakIterator)this.d;
                        if(breakIterator1 == null) {
                            breakIterator1 = null;
                        }
                        v = breakIterator1.preceding(v);
                        if(v == -1) {
                            return null;
                        }
                    }
                    BreakIterator breakIterator2 = (BreakIterator)this.d;
                    if(breakIterator2 == null) {
                        breakIterator2 = null;
                    }
                    int v4 = breakIterator2.preceding(v);
                    return v4 == -1 ? null : this.b(v4, v);
                }
                return null;
            }
            case 1: {
                int v5 = (this.a == null ? null : this.a).length();
                if(v5 > 0 && v > 0) {
                    if(v > v5) {
                        v = v5;
                    }
                    while(v > 0 && !this.g(v - 1) && !this.f(v)) {
                        BreakIterator breakIterator3 = (BreakIterator)this.d;
                        if(breakIterator3 == null) {
                            breakIterator3 = null;
                        }
                        v = breakIterator3.preceding(v);
                        if(v == -1) {
                            return null;
                        }
                        if(false) {
                            break;
                        }
                    }
                    BreakIterator breakIterator4 = (BreakIterator)this.d;
                    if(breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    int v6 = breakIterator4.preceding(v);
                    return v6 == -1 || !this.g(v6) || v6 != 0 && this.g(v6 - 1) ? null : this.b(v6, v);
                }
                return null;
            }
            default: {
                if((this.a == null ? null : this.a).length() > 0 && v > 0) {
                    Az az0 = Az.z;
                    if(v > (this.a == null ? null : this.a).length()) {
                        oI oI0 = (oI)this.d;
                        if(oI0 == null) {
                            oI0 = null;
                        }
                        v1 = oI0.f((this.a == null ? null : this.a).length());
                        return v1 < 0 ? null : this.b(this.d(v1, Az.A), this.d(v1, az0) + 1);
                    }
                    oI oI1 = (oI)this.d;
                    if(oI1 == null) {
                        oI1 = null;
                    }
                    int v2 = oI1.f(v);
                    v1 = this.d(v2, az0) + 1 == v ? v2 : v2 - 1;
                    return v1 < 0 ? null : this.b(this.d(v1, Az.A), this.d(v1, az0) + 1);
                }
                return null;
            }
        }
    }

    public int d(int v, Az az0) {
        oI oI0 = (oI)this.d;
        oI oI1 = null;
        if(oI0 == null) {
            oI0 = null;
        }
        int v1 = oI0.j(v);
        oI oI2 = (oI)this.d;
        if(oI2 == null) {
            oI2 = null;
        }
        if(az0 != oI2.m(v1)) {
            oI oI3 = (oI)this.d;
            if(oI3 != null) {
                oI1 = oI3;
            }
            return oI1.j(v);
        }
        oI oI4 = (oI)this.d;
        if(oI4 != null) {
            oI1 = oI4;
        }
        return oI1.e(v, false) - 1;
    }

    public void e(String s) {
        if(this.c != 0) {
            this.a = s;
            BreakIterator breakIterator0 = (BreakIterator)this.d;
            if(breakIterator0 == null) {
                breakIterator0 = null;
            }
            breakIterator0.setText(s);
            return;
        }
        this.a = s;
        BreakIterator breakIterator1 = (BreakIterator)this.d;
        if(breakIterator1 == null) {
            breakIterator1 = null;
        }
        breakIterator1.setText(s);
    }

    // Deobfuscation rating: LOW(40)
    public boolean f(int v) {
        return v <= 0 || !this.g(v - 1) ? false : v == (this.a == null ? null : this.a).length() || !this.g(v);
    }

    public boolean g(int v) {
        if(v >= 0) {
            String s = this.a;
            String s1 = null;
            if(s == null) {
                s = null;
            }
            if(v < s.length()) {
                String s2 = this.a;
                if(s2 != null) {
                    s1 = s2;
                }
                return Character.isLetterOrDigit(s1.codePointAt(v));
            }
        }
        return false;
    }
}

