import java.util.regex.Matcher;

public final class Or extends h0 {
    public final G7 z;

    public Or(G7 g70) {
        this.z = g70;
        super();
    }

    @Override  // N
    public final int a() {
        return ((Matcher)this.z.A).groupCount() + 1;
    }

    @Override  // N
    public final boolean contains(Object object0) {
        return object0 instanceof String ? super.contains(((String)object0)) : false;
    }

    @Override
    public final Object get(int v) {
        String s = ((Matcher)this.z.A).group(v);
        return s == null ? "" : s;
    }

    @Override  // h0
    public final int indexOf(Object object0) {
        return object0 instanceof String ? super.indexOf(((String)object0)) : -1;
    }

    @Override  // h0
    public final int lastIndexOf(Object object0) {
        return object0 instanceof String ? super.lastIndexOf(((String)object0)) : -1;
    }
}

