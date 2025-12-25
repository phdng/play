import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class vF extends pl {
    public static String U(String s) {
        Comparable comparable0;
        int v;
        List list0 = uF.e0(s);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(!uF.d0(((String)object0))) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(H9.J(arrayList0));
        Iterator iterator1 = arrayList0.iterator();
        while(true) {
            v = 0;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object1 = iterator1.next();
            String s1 = (String)object1;
            int v1 = s1.length();
            while(true) {
                if(v < v1) {
                    if(Lm.P(s1.charAt(v))) {
                        ++v;
                        continue;
                    }
                    else {
                        break;
                    }
                }
                v = -1;
                break;
            }
            if(v == -1) {
                v = s1.length();
            }
            arrayList1.add(v);
        }
        Iterator iterator2 = arrayList1.iterator();
        if(iterator2.hasNext()) {
            Object object2 = iterator2.next();
            comparable0 = (Comparable)object2;
            while(iterator2.hasNext()) {
                Object object3 = iterator2.next();
                Comparable comparable1 = (Comparable)object3;
                if(comparable0.compareTo(comparable1) > 0) {
                    comparable0 = comparable1;
                }
            }
        }
        else {
            comparable0 = null;
        }
        int v2 = ((Integer)comparable0) == null ? 0 : ((int)(((Integer)comparable0)));
        int v3 = s.length();
        int v4 = G9.F(list0);
        ArrayList arrayList2 = new ArrayList();
        for(Object object4: list0) {
            if(v >= 0) {
                String s2 = (String)object4;
                if(v != 0 && v != v4 || !uF.d0(s2)) {
                    if(v2 < 0) {
                        throw new IllegalArgumentException(("Requested character count " + v2 + " is less than zero.").toString());
                    }
                    int v5 = s2.length();
                    if(v2 <= v5) {
                        v5 = v2;
                    }
                    String s3 = s2.substring(v5);
                    if(s3 != null) {
                        s2 = s3;
                    }
                }
                else {
                    s2 = null;
                }
                if(s2 != null) {
                    arrayList2.add(s2);
                }
                ++v;
                continue;
            }
            G9.I();
            throw null;
        }
        StringBuilder stringBuilder0 = new StringBuilder(v3);
        F9.S(arrayList2, stringBuilder0, null, 0x7C);
        return stringBuilder0.toString();
    }
}

