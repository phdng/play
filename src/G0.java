public final class G0 extends D0 {
    public static G0 c;

    @Override  // D0
    public final int[] a(int v) {
        int v1 = (this.a == null ? null : this.a).length();
        if(v1 <= 0) {
            return null;
        }
        if(v >= v1) {
            return null;
        }
        if(v < 0) {
            v = 0;
        }
        while(v < v1 && ((this.a == null ? null : this.a).charAt(v) == 10 && !this.e(v))) {
            ++v;
        }
        if(v >= v1) {
            return null;
        }
        int v2;
        for(v2 = v + 1; v2 < v1 && !this.d(v2); ++v2) {
        }
        return this.b(v, v2);
    }

    @Override  // D0
    public final int[] c(int v) {
        int v1 = (this.a == null ? null : this.a).length();
        if(v1 <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        if(v > v1) {
            v = v1;
        }
        while(v > 0 && ((this.a == null ? null : this.a).charAt(v - 1) == 10 && !this.d(v))) {
            --v;
        }
        if(v <= 0) {
            return null;
        }
        int v2;
        for(v2 = v - 1; v2 > 0 && !this.e(v2); --v2) {
        }
        return this.b(v2, v);
    }

    public final boolean d(int v) {
        if(v > 0) {
            String s = this.a;
            String s1 = null;
            if(s == null) {
                s = null;
            }
            if(s.charAt(v - 1) != 10) {
                if(v != (this.a == null ? null : this.a).length()) {
                    String s2 = this.a;
                    if(s2 != null) {
                        s1 = s2;
                    }
                    return s1.charAt(v) == 10;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean e(int v) {
        String s = this.a;
        String s1 = null;
        if(s == null) {
            s = null;
        }
        if(s.charAt(v) != 10) {
            if(v != 0) {
                String s2 = this.a;
                if(s2 != null) {
                    s1 = s2;
                }
                return s1.charAt(v - 1) == 10;
            }
            return true;
        }
        return false;
    }
}

