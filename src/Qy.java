import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class Qy extends XF implements ej {
    public List D;
    public List E;
    public List F;
    public Set G;
    public Set H;
    public Gk I;
    public Gk J;
    public int K;
    public ts L;
    public final Ry M;

    public Qy(Ry ry0, Pb pb0) {
        this.M = ry0;
        super(3, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        PJ pJ1;
        U7 u71;
        List list13;
        ts ts3;
        Jg jg0;
        List list12;
        List list8;
        List list7;
        List list6;
        Set set5;
        Set set4;
        Gk gk4;
        Gk gk1;
        Gk gk0;
        Set set1;
        Set set0;
        List list2;
        List list1;
        List list0;
        ts ts0;
        Fc fc0 = Fc.z;
        switch(this.K) {
            case 0: {
                Lk.M0(object0);
                ts0 = this.L;
                list0 = new ArrayList();
                list1 = new ArrayList();
                list2 = new ArrayList();
                set0 = new LinkedHashSet();
                set1 = new LinkedHashSet();
                gk0 = new Gk();
                gk1 = new Gk();
                goto label_90;
            }
            case 1: {
                Gk gk2 = this.J;
                Gk gk3 = this.I;
                Set set2 = this.H;
                Set set3 = this.G;
                List list3 = this.F;
                List list4 = this.E;
                List list5 = this.D;
                ts ts1 = this.L;
                Lk.M0(object0);
                gk4 = gk3;
                set4 = set2;
                set5 = set3;
                list6 = list3;
                list7 = list4;
                list8 = list5;
                gk1 = gk2;
                ts0 = ts1;
                goto label_131;
            }
            case 2: {
                Gk gk5 = this.J;
                Gk gk6 = this.I;
                Set set6 = this.H;
                Set set7 = this.G;
                List list9 = this.F;
                List list10 = this.E;
                List list11 = this.D;
                ts ts2 = this.L;
                Lk.M0(object0);
                list12 = list9;
                list8 = list11;
                gk0 = gk6;
                set0 = set7;
                gk1 = gk5;
                ts0 = ts2;
                set1 = set6;
                list1 = list10;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Ry ry0 = this.M;
            synchronized(ry0.b) {
                if(ry0.k.isEmpty()) {
                    ts3 = ts0;
                    list13 = list12;
                    jg0 = Jg.z;
                }
                else {
                    Iterable iterable0 = ry0.k.values();
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object2: iterable0) {
                        L9.L(arrayList0, ((Iterable)object2));
                    }
                    ry0.k.clear();
                    jg0 = new ArrayList(arrayList0.size());
                    int v1 = arrayList0.size();
                    for(int v2 = 0; v2 < v1; ++v2) {
                        Object object3 = arrayList0.get(v2);
                        ((ArrayList)jg0).add(new Jv(((Fs)object3), ry0.l.get(((Fs)object3))));
                    }
                    ts3 = ts0;
                    list13 = list12;
                    ry0.l.clear();
                }
            }
            int v3 = jg0.size();
            for(int v4 = 0; v4 < v3; ++v4) {
                Jv jv0 = (Jv)jg0.get(v4);
                Fs fs0 = (Fs)jv0.z;
                Es es0 = (Es)jv0.A;
            }
            list0 = list8;
            ts0 = ts3;
            for(list2 = list13; true; list2 = list6) {
            label_90:
                Ry ry1 = this.M;
                this.L = ts0;
                this.D = list0;
                this.E = list1;
                this.F = list2;
                this.G = set0;
                this.H = set1;
                this.I = gk0;
                this.J = gk1;
                this.K = 1;
                if(ry1.u()) {
                    pJ1 = PJ.a;
                }
                else {
                    U7 u70 = new U7(1, Lk.E0(this));
                    u70.r();
                    synchronized(ry1.b) {
                        if(ry1.u()) {
                            u71 = u70;
                        }
                        else {
                            ry1.o = u70;
                            u71 = null;
                        }
                    }
                    if(u71 != null) {
                        u71.l(PJ.a);
                    }
                    PJ pJ0 = u70.q();
                    pJ1 = pJ0 == Fc.z ? pJ0 : PJ.a;
                }
                if(pJ1 == fc0) {
                    return fc0;
                }
                list8 = list0;
                list7 = list1;
                list6 = list2;
                set5 = set0;
                set4 = set1;
                gk4 = gk0;
            label_131:
                if(Ry.p(this.M)) {
                    break;
                }
                gk0 = gk4;
                list0 = list8;
                list1 = list7;
                set0 = set5;
                set1 = set4;
            }
            list12 = list6;
            Py py0 = new Py(this.M, gk4, gk1, list8, list7, set5, list6, set4);
            this.L = ts0;
            this.D = list8;
            this.E = list7;
            this.F = list12;
            this.G = set5;
            this.H = set4;
            this.I = gk4;
            this.J = gk1;
            this.K = 2;
            if(ts0.d(py0, this) == fc0) {
                return fc0;
            }
            gk0 = gk4;
            list1 = list7;
            set0 = set5;
            set1 = set4;
        }
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        Ec ec0 = (Ec)object0;
        Qy qy0 = new Qy(this.M, ((Pb)object2));
        qy0.L = (ts)object1;
        qy0.f(PJ.a);
        return Fc.z;
    }

    public static final void p(List list0, List list1, List list2, Set set0, Set set1, Gk gk0, Gk gk1) {
        list0.clear();
        list1.clear();
        list2.clear();
        set0.clear();
        set1.clear();
        gk0.clear();
        gk1.clear();
    }

    public static final void q(List list0, Ry ry0) {
        list0.clear();
        synchronized(ry0.b) {
            ArrayList arrayList0 = ry0.j;
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                list0.add(((Fs)arrayList0.get(v2)));
            }
            ry0.j.clear();
        }
    }
}

