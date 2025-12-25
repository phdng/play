import java.lang.reflect.Method;

public abstract class C4 {
    public static final int[] a;

    static {
        C4.a = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 0x1F, 0x20, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 0x2F, 0x30};
    }

    public static int a(float f, int v, int v1) {
        return (Float.hashCode(f) + v) * v1;
    }

    public static int b(int v, int v1, int v2) {
        return (v + v1) * v2;
    }

    public static int c(int v, int v1, String s) {
        return (s.hashCode() + v) * v1;
    }

    public static int d(int v, int v1, boolean z) {
        return (Boolean.hashCode(z) + v) * v1;
    }

    public static int e(long v, int v1, int v2) {
        return (Long.hashCode(v) + v1) * v2;
    }

    public static int f(Method method0) {
        return method0.getParameterTypes().length;
    }

    public static r g(r r0, String s, r r1, String s1) {
        new r(r0, s);
        return new r(r1, s1);
    }

    public static r h(String s) {
        return new r(s).v();
    }

    public static Object i(cb cb0, boolean z, int v) {
        cb0.r(z);
        cb0.V(v);
        return cb0.L();
    }

    public static String j(String s, int v) [...] // Inlined contents

    public static String k(String s, int v, String s1, int v1) [...] // Inlined contents

    public static String l(StringBuilder stringBuilder0, float f, char c) {
        stringBuilder0.append(f);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static String m(StringBuilder stringBuilder0, int v, char c) {
        stringBuilder0.append(v);
        stringBuilder0.append(c);
        return stringBuilder0.toString();
    }

    public static String n(StringBuilder stringBuilder0, String s, String s1) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        return stringBuilder0.toString();
    }

    public static void o(int v, int v1, int v2, int v3, int v4) {
    }

    public static void p(int v, Ca ca0, zD zD0, cb cb0, int v1) {
        ca0.j(zD0, cb0, v);
        cb0.V(v1);
    }

    public static void q(int v, cb cb0, int v1, D2 d20) {
        cb0.h0(v);
        cb0.b(v1, d20);
    }

    public static void r(long v, StringBuilder stringBuilder0, String s) {
        stringBuilder0.append(M9.j(v));
        stringBuilder0.append(s);
    }

    public static void s(cb cb0, boolean z, boolean z1, boolean z2, boolean z3) {
        cb0.r(z);
        cb0.r(z1);
        cb0.r(z2);
        cb0.r(z3);
    }

    public static void t(Object object0) {
        if(object0 != null) {
            throw new ClassCastException();
        }
    }

    public static void u(StringBuilder stringBuilder0, String s, String s1, int v, String s2) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(v);
        stringBuilder0.append(s2);
    }

    public static int v(int v) {
        if(v == 0) {
            throw null;
        }
        return v - 1;
    }

    public static String w(int v) {
        switch(v) {
            case 1: {
                return "Measuring";
            }
            case 2: {
                return "LookaheadMeasuring";
            }
            case 3: {
                return "LayingOut";
            }
            case 4: {
                return "LookaheadLayingOut";
            }
            case 5: {
                return "Idle";
            }
            default: {
                return "null";
            }
        }
    }
}

