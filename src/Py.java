import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class Py extends bn implements bj {
    public final Ry A;
    public final Gk B;
    public final Gk C;
    public final List D;
    public final List E;
    public final Set F;
    public final List G;
    public final Set H;

    public Py(Ry ry0, Gk gk0, Gk gk1, List list0, List list1, Set set0, List list2, Set set1) {
        this.A = ry0;
        this.B = gk0;
        this.C = gk1;
        this.D = list0;
        this.E = list1;
        this.F = set0;
        this.G = list2;
        this.H = set1;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        long v = ((Number)object0).longValue();
        synchronized(this.A.b) {
            boolean z = this.A.t();
        }
        if(z) {
            Trace.beginSection("Recomposer:animation");
            try {
                this.A.a.f(v);
                synchronized(gE.b) {
                    Gk gk0 = ((Aj)gE.i.get()).h;
                    boolean z1 = gk0 == null || !gk0.e() ? false : true;
                }
                if(z1) {
                    gE.a();
                }
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
            Trace.endSection();
        }
        Ry ry0 = this.A;
        Gk gk1 = this.B;
        Gk gk2 = this.C;
        List list0 = this.D;
        List list1 = this.E;
        Set set0 = this.F;
        List list2 = this.G;
        Set set1 = this.H;
        Trace.beginSection("Recomposer:recompose");
        try {
            Ry.p(ry0);
            synchronized(ry0.b) {
                ArrayList arrayList0 = ry0.h;
                int v4 = arrayList0.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    list0.add(((hb)arrayList0.get(v5)));
                }
                ry0.h.clear();
            }
            gk1.clear();
            gk2.clear();
            while(true) {
            label_54:
                if(list0.isEmpty() && list1.isEmpty()) {
                    if(!list2.isEmpty()) {
                        break;
                    }
                    goto label_78;
                }
                goto label_120;
            }
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
        try {
            try {
                int v6 = list2.size();
                for(int v7 = 0; v7 < v6; ++v7) {
                    set1.add(((hb)list2.get(v7)));
                }
                int v8 = list2.size();
                int v9 = 0;
                while(true) {
                    if(v9 >= v8) {
                        goto label_77;
                    }
                    ((hb)list2.get(v9)).d();
                    ++v9;
                }
            }
            catch(Exception exception0) {
            }
            Ry.z(ry0, exception0, false, 6);
            Qy.p(list0, list1, list2, set0, set1, gk1, gk2);
        }
        catch(Throwable throwable2) {
            goto label_75;
        }
        try {
            list2.clear();
            goto label_165;
        label_75:
            list2.clear();
            throw throwable2;
        label_77:
            list2.clear();
        label_78:
            if(!set0.isEmpty()) {
                goto label_79;
            }
            goto label_94;
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
        try {
            try {
            label_79:
                L9.L(set1, set0);
                Iterator iterator0 = set0.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_93;
                    }
                    Object object3 = iterator0.next();
                    ((hb)object3).f();
                }
            }
            catch(Exception exception1) {
            }
            Ry.z(ry0, exception1, false, 6);
            Qy.p(list0, list1, list2, set0, set1, gk1, gk2);
        }
        catch(Throwable throwable3) {
            goto label_91;
        }
        try {
            set0.clear();
            goto label_165;
        label_91:
            set0.clear();
            throw throwable3;
        label_93:
            set0.clear();
        label_94:
            if(!set1.isEmpty()) {
                goto label_95;
            }
            goto label_109;
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
        try {
            try {
            label_95:
                Iterator iterator1 = set1.iterator();
                while(true) {
                    if(!iterator1.hasNext()) {
                        goto label_108;
                    }
                    Object object4 = iterator1.next();
                    ((hb)object4).g();
                }
            }
            catch(Exception exception2) {
            }
            Ry.z(ry0, exception2, false, 6);
            Qy.p(list0, list1, list2, set0, set1, gk1, gk2);
        }
        catch(Throwable throwable4) {
            goto label_106;
        }
        try {
            set1.clear();
            goto label_165;
        label_106:
            set1.clear();
            throw throwable4;
        label_108:
            set1.clear();
        label_109:
            synchronized(ry0.b) {
                ry0.s();
            }
            gE.j().m();
            gk2.clear();
            gk1.clear();
            ry0.n = null;
            goto label_165;
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
        try {
            try {
            label_120:
                int v11 = list0.size();
                int v12 = 0;
                while(true) {
                    if(v12 >= v11) {
                        goto label_138;
                    }
                    hb hb0 = (hb)list0.get(v12);
                    gk2.add(hb0);
                    hb hb1 = Ry.o(ry0, hb0, gk1);
                    if(hb1 != null) {
                        list2.add(hb1);
                    }
                    ++v12;
                }
            }
            catch(Exception exception3) {
            }
            Ry.z(ry0, exception3, true, 2);
            Qy.p(list0, list1, list2, set0, set1, gk1, gk2);
        }
        catch(Throwable throwable5) {
            goto label_136;
        }
        try {
            list0.clear();
            goto label_165;
        label_136:
            list0.clear();
            throw throwable5;
        label_138:
            list0.clear();
            if(gk1.e()) {
                synchronized(ry0.b) {
                    List list3 = ry0.v();
                    int v14 = list3.size();
                    for(int v15 = 0; v15 < v14; ++v15) {
                        hb hb2 = (hb)list3.get(v15);
                        if(!gk2.contains(hb2) && hb2.s(gk1)) {
                            list0.add(hb2);
                        }
                    }
                }
            }
            if(list0.isEmpty()) {
                goto label_156;
            }
            else {
                goto label_54;
                try {
                label_156:
                    Qy.q(list1, ry0);
                    while(true) {
                        if(list1.isEmpty()) {
                            goto label_54;
                        }
                        L9.L(set0, ry0.x(list1, gk1));
                        Qy.q(list1, ry0);
                    }
                }
                catch(Exception exception4) {
                    Ry.z(ry0, exception4, true, 2);
                    Qy.p(list0, list1, list2, set0, set1, gk1, gk2);
                    if(true) {
                        goto label_165;
                    }
                    goto label_54;
                }
            }
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
    label_165:
        Trace.endSection();
        return PJ.a;
    }
}

