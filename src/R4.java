import java.util.ArrayList;
import java.util.List;

public final class R4 implements CharSequence {
    public final String a;
    public final List b;
    public final List c;
    public final List d;

    public R4(String s, ArrayList arrayList0, int v) {
        Jg jg0 = Jg.z;
        if((v & 2) != 0) {
            arrayList0 = jg0;
        }
        if(arrayList0.isEmpty()) {
            arrayList0 = null;
        }
        this(s, arrayList0, null, null);
    }

    public R4(String s, List list0, List list1, List list2) {
        this.a = s;
        this.b = list0;
        this.c = list1;
        this.d = list2;
        if(list1 != null) {
            List list3 = F9.Y(list1, new v2(5));
            int v = list3.size();
            int v2 = 0;
            for(int v1 = -1; v2 < v; v1 = v3) {
                Q4 q40 = (Q4)list3.get(v2);
                if(q40.b < v1) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int v3 = q40.c;
                if(v3 > this.a.length()) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + q40.b + ", " + v3 + ") is out of boundary").toString());
                }
                ++v2;
            }
        }
    }

    public final R4 a(int v, int v1) {
        if(v > v1) {
            throw new IllegalArgumentException(("start (" + v + ") should be less or equal to end (" + v1 + ')').toString());
        }
        return v != 0 || v1 != this.a.length() ? new R4(this.a.substring(v, v1), S4.a(this.b, v, v1), S4.a(this.c, v, v1), S4.a(this.d, v, v1)) : this;
    }

    @Override
    public final char charAt(int v) {
        return this.a.charAt(v);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof R4)) {
            return false;
        }
        if(!Jk.j(this.a, ((R4)object0).a)) {
            return false;
        }
        if(!Jk.j(this.b, ((R4)object0).b)) {
            return false;
        }
        return Jk.j(this.c, ((R4)object0).c) ? Jk.j(this.d, ((R4)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        List list0 = this.d;
        if(list0 != null) {
            v1 = list0.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public final int length() {
        return this.a.length();
    }

    @Override
    public final CharSequence subSequence(int v, int v1) {
        return this.a(v, v1);
    }

    @Override
    public final String toString() {
        return this.a;
    }
}

