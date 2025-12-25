import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

public abstract class F9 extends L9 {
    public static boolean M(Iterable iterable0, Object object0) {
        if(iterable0 instanceof Collection) {
            return ((Collection)iterable0).contains(object0);
        }
        if(iterable0 instanceof List) {
            return ((List)iterable0).indexOf(object0) >= 0;
        }
        int v = 0;
        for(Object object1: iterable0) {
            if(v >= 0) {
                if(Jk.j(object0, object1)) {
                    return v >= 0;
                }
                ++v;
                continue;
            }
            G9.I();
            throw null;
        }
        return false;
    }

    public static List N(List list0) {
        List list1 = Jg.z;
        if(list0 != null) {
            int v1 = list0.size();
            if(v1 - 1 <= 0) {
                return list1;
            }
            if(v1 - 1 == 1) {
                return Collections.singletonList(F9.U(list0));
            }
            List list2 = new ArrayList(v1 - 1);
            if(list0 instanceof RandomAccess) {
                int v2 = list0.size();
                for(int v = 1; v < v2; ++v) {
                    ((ArrayList)list2).add(list0.get(v));
                }
                return list2;
            }
            ListIterator listIterator0 = list0.listIterator(1);
            while(listIterator0.hasNext()) {
                Object object0 = listIterator0.next();
                ((ArrayList)list2).add(object0);
            }
            return list2;
        }
        new ArrayList();
        throw new NullPointerException();
    }

    public static Object O(List list0) {
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(0);
    }

    public static Object P(Iterable iterable0) {
        if(iterable0 instanceof List) {
            return ((List)iterable0).isEmpty() ? null : ((List)iterable0).get(0);
        }
        Iterator iterator0 = iterable0.iterator();
        return !iterator0.hasNext() ? null : iterator0.next();
    }

    // Deobfuscation rating: LOW(20)
    public static Object Q(List list0) {
        return list0.isEmpty() ? null : list0.get(0);
    }

    public static final void R(Collection collection0, StringBuilder stringBuilder0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, bj bj0) {
        stringBuilder0.append(charSequence1);
        int v1 = 0;
        for(Object object0: collection0) {
            ++v1;
            boolean z = true;
            if(v1 > 1) {
                stringBuilder0.append(charSequence0);
            }
            if(v >= 0 && v1 > v) {
                break;
            }
            if(bj0 == null) {
                if(object0 != null) {
                    z = object0 instanceof CharSequence;
                }
                if(z) {
                    stringBuilder0.append(((CharSequence)object0));
                }
                else if(object0 instanceof Character) {
                    stringBuilder0.append(((Character)object0).charValue());
                }
                else {
                    stringBuilder0.append(object0.toString());
                }
            }
            else {
                stringBuilder0.append(((CharSequence)bj0.n(object0)));
            }
        }
        if(v >= 0 && v1 > v) {
            stringBuilder0.append(charSequence3);
        }
        stringBuilder0.append(charSequence2);
    }

    public static void S(List list0, StringBuilder stringBuilder0, N2 n20, int v) {
        if((v & 0x40) != 0) {
            n20 = null;
        }
        F9.R(list0, stringBuilder0, "\n", "", "", -1, "...", n20);
    }

    public static String T(Collection collection0, String s, String s1, String s2, bj bj0, int v) [...] // Potential decryptor

    public static Object U(List list0) {
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(G9.F(list0));
    }

    // Deobfuscation rating: LOW(20)
    public static Object V(List list0) {
        return list0.isEmpty() ? null : list0.get(list0.size() - 1);
    }

    public static ArrayList W(Collection collection0, List list0) {
        if(list0 != null) {
            ArrayList arrayList0 = new ArrayList(list0.size() + collection0.size());
            arrayList0.addAll(collection0);
            arrayList0.addAll(list0);
            return arrayList0;
        }
        ArrayList arrayList1 = new ArrayList(collection0);
        L9.L(arrayList1, null);
        return arrayList1;
    }

    public static ArrayList X(List list0, Serializable serializable0) {
        ArrayList arrayList0 = new ArrayList(list0.size() + 1);
        arrayList0.addAll(list0);
        arrayList0.add(serializable0);
        return arrayList0;
    }

    public static List Y(List list0, Comparator comparator0) {
        if(list0 != null) {
            if(list0.size() <= 1) {
                return F9.a0(list0);
            }
            Object[] arr_object = list0.toArray(new Object[0]);
            if(arr_object.length > 1) {
                Arrays.sort(arr_object, comparator0);
            }
            return Arrays.asList(arr_object);
        }
        List list1 = F9.b0(null);
        K9.K(list1, comparator0);
        return list1;
    }

    public static byte[] Z(ArrayList arrayList0) {
        byte[] arr_b = new byte[arrayList0.size()];
        int v = 0;
        for(Object object0: arrayList0) {
            arr_b[v] = ((Number)object0).byteValue();
            ++v;
        }
        return arr_b;
    }

    public static List a0(Iterable iterable0) {
        List list0 = Jg.z;
        if(iterable0 instanceof Collection) {
            switch(((Collection)iterable0).size()) {
                case 0: {
                    return list0;
                }
                case 1: {
                    if(iterable0 instanceof List) {
                        return Collections.singletonList(((List)iterable0).get(0));
                    }
                    Object object0 = ((Collection)iterable0).iterator().next();
                    return Collections.singletonList(object0);
                }
                default: {
                    return new ArrayList(((Collection)iterable0));
                }
            }
        }
        List list1 = F9.b0(iterable0);
        switch(((ArrayList)list1).size()) {
            case 0: {
                return list0;
            }
            case 1: {
                return Collections.singletonList(((ArrayList)list1).get(0));
            }
            default: {
                return list1;
            }
        }
    }

    public static final List b0(Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            return new ArrayList(((Collection)iterable0));
        }
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            list0.add(object0);
        }
        return list0;
    }

    public static Set c0(Collection collection0) {
        Set set0 = Og.z;
        if(collection0 instanceof Collection) {
        alab1:
            switch(collection0.size()) {
                case 0: {
                    break;
                }
                case 1: {
                    if(collection0 instanceof List) {
                        return Collections.singleton(((List)collection0).get(0));
                    }
                    Object object0 = collection0.iterator().next();
                    return Collections.singleton(object0);
                label_8:
                    set0 = new LinkedHashSet(Lr.V(collection0.size()));
                    Iterator iterator0 = collection0.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            break alab1;
                        }
                        Object object1 = iterator0.next();
                        set0.add(object1);
                    }
                }
                default: {
                    goto label_8;
                }
            }
            return set0;
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object2: collection0) {
            linkedHashSet0.add(object2);
        }
        switch(linkedHashSet0.size()) {
            case 0: {
                return set0;
            }
            case 1: {
                Object object3 = linkedHashSet0.iterator().next();
                return Collections.singleton(object3);
            }
            default: {
                return linkedHashSet0;
            }
        }
    }
}

