import android.graphics.Typeface;
import android.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Li implements qK {
    public final int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;

    public Li(int v, Object object0) {
        this.a = v;
        this.b = object0;
        super();
    }

    public Li(Oh oh0) {
        this.a = 3;
        this(3, new DE(7, oh0));
    }

    public Li(Typeface typeface0, Zr zr0) {
        int v7;
        int v3;
        this.a = 2;
        super();
        this.e = typeface0;
        this.b = zr0;
        this.d = new as(0x400);
        int v = zr0.a(6);
        if(v == 0) {
            v3 = 0;
        }
        else {
            int v1 = v + zr0.a;
            int v2 = zr0.b.getInt(v1);
            v3 = zr0.b.getInt(v2 + v1);
        }
        this.c = new char[v3 * 2];
        int v4 = zr0.a(6);
        if(v4 == 0) {
            v7 = 0;
        }
        else {
            int v5 = v4 + zr0.a;
            int v6 = zr0.b.getInt(v5);
            v7 = zr0.b.getInt(v6 + v5);
        }
        for(int v8 = 0; v8 < v7; ++v8) {
            zJ zJ0 = new zJ(this, v8);
            Yr yr0 = zJ0.c();
            int v9 = yr0.a(4);
            if(v9 != 0) {
                yr0.b.getInt(v9 + yr0.a);
            }
            char[] arr_c = (char[])this.c;
            if(zJ0.b() <= 0) {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
            int v10 = zJ0.b();
            ((as)this.d).a(zJ0, 0, v10 - 1);
        }
    }

    public Li(gb gb0, r1 r10, ME mE0, Map map0, h1 h10) {
        this.a = 1;
        super();
        this.b = gb0;
        this.c = r10;
        this.d = mE0;
        this.e = map0;
    }

    public Li(String s, String s1, String s2, List list0) {
        this.a = 0;
        super();
        s.getClass();
        this.b = s;
        s1.getClass();
        this.c = s1;
        this.d = s2;
        list0.getClass();
        this.e = list0;
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append("-");
        stringBuilder0.append(s1);
        stringBuilder0.append("-");
        stringBuilder0.append(s2);
    }

    @Override  // oK
    public long b(M4 m40, M4 m41, M4 m42) {
        Iterator iterator0 = Lk.O0(0, m40.b()).iterator();
        long v;
        for(v = 0L; ((Kl)iterator0).B; v = Math.max(v, ((N4)this.b).get(v1).d(m40.a(v1), m41.a(v1), m42.a(v1)))) {
            int v1 = ((Kl)iterator0).a();
        }
        return v;
    }

    @Override  // oK
    public M4 c(long v, M4 m40, M4 m41, M4 m42) {
        if(((M4)this.d) == null) {
            this.d = m42.c();
        }
        M4 m43 = (M4)this.d;
        if(m43 == null) {
            m43 = null;
        }
        int v1 = m43.b();
        for(int v2 = 0; v2 < v1; ++v2) {
            M4 m44 = (M4)this.d;
            if(m44 == null) {
                m44 = null;
            }
            m44.e(((N4)this.b).get(v2).c(v, m40.a(v2), m41.a(v2), m42.a(v2)), v2);
        }
        M4 m45 = (M4)this.d;
        return m45 == null ? null : m45;
    }

    @Override  // oK
    public M4 e(long v, M4 m40, M4 m41, M4 m42) {
        if(((M4)this.c) == null) {
            this.c = m40.c();
        }
        M4 m43 = (M4)this.c;
        if(m43 == null) {
            m43 = null;
        }
        int v1 = m43.b();
        for(int v2 = 0; v2 < v1; ++v2) {
            M4 m44 = (M4)this.c;
            if(m44 == null) {
                m44 = null;
            }
            m44.e(((N4)this.b).get(v2).b(v, m40.a(v2), m41.a(v2), m42.a(v2)), v2);
        }
        M4 m45 = (M4)this.c;
        return m45 == null ? null : m45;
    }

    @Override  // oK
    public M4 f(M4 m40, M4 m41, M4 m42) {
        if(((M4)this.e) == null) {
            this.e = m42.c();
        }
        M4 m43 = (M4)this.e;
        if(m43 == null) {
            m43 = null;
        }
        int v = m43.b();
        for(int v1 = 0; v1 < v; ++v1) {
            M4 m44 = (M4)this.e;
            if(m44 == null) {
                m44 = null;
            }
            m44.e(((N4)this.b).get(v1).e(m40.a(v1), m41.a(v1), m42.a(v1)), v1);
        }
        M4 m45 = (M4)this.e;
        return m45 == null ? null : m45;
    }

    public void h(Ct ct0) {
        if(ct0.e != null) {
            this.i();
            ((ME)this.d).a('\n');
        }
    }

    public void i() {
        ME mE0 = (ME)this.d;
        if(mE0.a.length() > 0 && 10 != mE0.a.charAt(mE0.a.length() - 1)) {
            mE0.a('\n');
        }
    }

    public M4 j(long v, M4 m40, M4 m41) {
        if(((M4)this.d) == null) {
            this.d = m40.c();
        }
        M4 m42 = (M4)this.d;
        if(m42 == null) {
            m42 = null;
        }
        int v1 = m42.b();
        for(int v2 = 0; v2 < v1; ++v2) {
            M4 m43 = (M4)this.d;
            if(m43 == null) {
                m43 = null;
            }
            m40.getClass();
            float f = m41.a(v2);
            Kh kh0 = ((Lh)((DE)this.b).b).a(f);
            k3 k30 = l3.a((kh0.c <= 0L ? 1.0f : ((float)(v / 1000000L)) / ((float)kh0.c)));
            m43.e(Math.signum(kh0.a) * k30.b * kh0.b / ((float)kh0.c) * 1000.0f, v2);
        }
        M4 m44 = (M4)this.d;
        return m44 == null ? null : m44;
    }

    public int k() {
        return ((ME)this.d).a.length();
    }

    public void l(Ct ct0, int v) {
        Class class0 = ct0.getClass();
        gb gb0 = (gb)this.b;
        z6 z60 = (z6)((Map)((r1)gb0.e).A).get(class0);
        if(z60 != null) {
            Object object0 = z60.a(gb0, ((r1)this.c));
            ME mE0 = (ME)this.d;
            int v1 = mE0.a.length();
            if(v1 > v && v >= 0 && v1 <= mE0.a.length()) {
                ME.c(mE0, object0, v, v1);
            }
        }
    }

    public void m(Ct ct0) {
        Class class0 = ct0.getClass();
        Nr nr0 = (Nr)((Map)this.e).get(class0);
        if(nr0 != null) {
            nr0.a(this, ct0);
            return;
        }
        this.n(ct0);
    }

    public void n(Ct ct0) {
        for(Ct ct1 = ct0.b; ct1 != null; ct1 = ct2) {
            Ct ct2 = ct1.e;
            ct1.a(this);
        }
    }

    @Override
    public String toString() {
        if(this.a != 0) {
            return super.toString();
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("FontRequest {mProviderAuthority: " + ((String)this.b) + ", mProviderPackage: " + ((String)this.c) + ", mQuery: " + ((String)this.d) + ", mCertificates:");
        for(int v = 0; true; ++v) {
            List list0 = (List)this.e;
            if(v >= list0.size()) {
                break;
            }
            stringBuilder0.append(" [");
            List list1 = (List)list0.get(v);
            for(int v1 = 0; v1 < list1.size(); ++v1) {
                stringBuilder0.append(" \"");
                stringBuilder0.append(Base64.encodeToString(((byte[])list1.get(v1)), 0));
                stringBuilder0.append("\"");
            }
            stringBuilder0.append(" ]");
        }
        stringBuilder0.append("}mCertificatesArray: 0");
        return stringBuilder0.toString();
    }
}

