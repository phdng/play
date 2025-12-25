import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

public final class I7 {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final HashMap e;
    public final ArrayList f;

    static {
        F7.b.getClass();
        yv.r.getClass();
        Mc.a.getClass();
        ZG.b.getClass();
        ZG.a.getClass();
        ZG.c.getClass();
        yv.a.getClass();
        yv.g.getClass();
        Mc.b.getClass();
        Mc.c.getClass();
        eA.c.getClass();
        eA.d.getClass();
        HashSet hashSet0 = new HashSet();
        HashMap hashMap0 = new HashMap();
        hashSet0.add("1.2.840.10040.4.3");
        hashSet0.add("1.2.840.10045.4.1");
        hashSet0.add("1.2.840.10045.4.1");
        hashSet0.add("1.2.840.10045.4.3.1");
        hashSet0.add("1.2.840.10045.4.3.2");
        hashSet0.add("1.2.840.10045.4.3.3");
        hashSet0.add("1.2.840.10045.4.3.4");
        hashMap0.put("1.3.14.3.2.26", "1.2.840.10045.4.1");
        hashMap0.put("2.16.840.1.101.3.4.2.4", "1.2.840.10045.4.3.1");
        hashMap0.put("2.16.840.1.101.3.4.2.1", "1.2.840.10045.4.3.2");
        hashMap0.put("2.16.840.1.101.3.4.2.2", "1.2.840.10045.4.3.3");
        hashMap0.put("2.16.840.1.101.3.4.2.3", "1.2.840.10045.4.3.4");
    }

    public I7() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new HashMap();
        this.f = new ArrayList();
    }

    public final void a(jm jm0) {
        ArrayList arrayList0 = this.a;
        ArrayList arrayList1 = new ArrayList();
        try {
            for(Object object0: jm0.a()) {
                arrayList1.add(((qM)object0).z);
            }
        }
        catch(ClassCastException classCastException0) {
            throw new E7("error processing certs", classCastException0);
        }
        arrayList0.addAll(arrayList1);
    }

    public final H7 b(G7 g70) {
        if(!this.f.isEmpty()) {
            throw new IllegalStateException("this method can only be used with SignerInfoGenerator");
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        h h0 = new h();
        this.e.clear();
        Iterator iterator0 = this.c.iterator();
        if(!iterator0.hasNext()) {
            byte[] arr_b = Wl.t(((byte[])g70.B));
            ArrayList arrayList0 = this.d;
            if(arr_b != null) {
                Iterator iterator1 = arrayList0.iterator();
                if(!iterator1.hasNext()) {
                    Ot ot0 = new Ot();  // initializer: Ljava/io/OutputStream;-><init>()V
                    try {
                        ot0.close();
                        goto label_19;
                    }
                    catch(IOException iOException0) {
                        throw new E7("data processing exception: " + iOException0.getMessage(), iOException0);
                    }
                }
                Object object0 = iterator1.next();
                object0.getClass();
                throw new ClassCastException();
            }
        label_19:
            Iterator iterator2 = arrayList0.iterator();
            if(!iterator2.hasNext()) {
                T5 t50 = this.a.size() == 0 ? null : K7.a(this.a);
                T5 t51 = this.b.size() == 0 ? null : K7.a(this.b);
                Lb lb0 = new Lb(((r)g70.A), null);
                vd vd0 = new vd(((A1[])linkedHashSet0.toArray(new A1[linkedHashSet0.size()])), false);  // initializer: Lz;-><init>([Lg;Z)V
                vd0.C = -1;
                hd hd0 = new hd(h0, true);  // initializer: Lz;-><init>(Lh;Z)V
                hd0.C = -1;
                pD pD0 = new pD(vd0, lb0, t50, t51, hd0);
                Lb lb1 = new Lb(F7.c, pD0);
                H7 h70 = new H7();  // initializer: Ljava/lang/Object;-><init>()V
                h70.a = lb1;
                return h70;
            }
            Object object1 = iterator2.next();
            object1.getClass();
            throw new ClassCastException();
        }
        Object object2 = iterator0.next();
        if(object2 != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}

