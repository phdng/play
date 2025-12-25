public final class F0 extends D0 {
    public oI c;
    public xC d;
    public static F0 e;

    @Override  // D0
    public final int[] a(int v) {
        int v1;
        String s = this.a;
        oI oI0 = null;
        if(s == null) {
            s = null;
        }
        if(s.length() <= 0) {
            return null;
        }
        if(v >= (this.a == null ? null : this.a).length()) {
            return null;
        }
        try {
            v1 = Pr.z((this.d == null ? null : this.d).e().b());
        }
        catch(IllegalStateException unused_ex) {
            return null;
        }
        if(v <= 0) {
            v = 0;
        }
        int v2 = (this.c == null ? null : this.c).f(v);
        float f = (this.c == null ? null : this.c).k(v2) + ((float)v1);
        oI oI1 = this.c;
        oI oI2 = oI1 == null ? null : oI1;
        if(oI1 == null) {
            oI1 = null;
        }
        if(f < oI2.k(oI1.b.f - 1)) {
            oI oI3 = this.c;
            if(oI3 != null) {
                oI0 = oI3;
            }
            return this.b(v, this.d(oI0.g(f) - 1, Az.z) + 1);
        }
        oI oI4 = this.c;
        if(oI4 != null) {
            oI0 = oI4;
        }
        return this.b(v, this.d(oI0.b.f - 1, Az.z) + 1);
    }

    @Override  // D0
    public final int[] c(int v) {
        String s2;
        int v1;
        String s = this.a;
        String s1 = null;
        if(s == null) {
            s = null;
        }
        if(s.length() <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        try {
            v1 = Pr.z((this.d == null ? null : this.d).e().b());
            s2 = this.a;
        }
        catch(IllegalStateException unused_ex) {
            return null;
        }
        if(s2 == null) {
            s2 = null;
        }
        int v2 = s2.length();
        if(v2 <= v) {
            v = v2;
        }
        int v3 = (this.c == null ? null : this.c).f(v);
        float f = (this.c == null ? null : this.c).k(v3) - ((float)v1);
        int v4 = f > 0.0f ? (this.c == null ? null : this.c).g(f) : 0;
        String s3 = this.a;
        if(s3 != null) {
            s1 = s3;
        }
        if(v == s1.length() && v4 < v3) {
            ++v4;
        }
        return this.b(this.d(v4, Az.A), v);
    }

    public final int d(int v, Az az0) {
        oI oI0 = this.c;
        oI oI1 = null;
        if(oI0 == null) {
            oI0 = null;
        }
        int v1 = oI0.j(v);
        if(az0 != (this.c == null ? null : this.c).m(v1)) {
            oI oI2 = this.c;
            if(oI2 != null) {
                oI1 = oI2;
            }
            return oI1.j(v);
        }
        oI oI3 = this.c;
        if(oI3 != null) {
            oI1 = oI3;
        }
        return oI1.e(v, false) - 1;
    }
}

