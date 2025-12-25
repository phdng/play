import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public final class O extends bn implements dj {
    public final int A;
    public final Object B;

    public O(int v, Object object0) {
        this.A = v;
        this.B = object0;
        super(2);
    }

    public O(dj dj0) {
        this.A = 3;
        this.B = (bn)dj0;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        Collection collection0;
        T7 t70;
        switch(this.A) {
            case 0: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return PJ.a;
                }
                ((P)this.B).a(8, ((cb)object0));
                return PJ.a;
            }
            case 1: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return PJ.a;
                }
                ((cb)object0).V(0x4C08C7C5);
                W2.b(((js)this.B), ((cb)object0), 0);
                ((cb)object0).r(false);
                return PJ.a;
            }
            case 2: {
                js js0 = (hs)object1;
                if(js0 instanceof Wa) {
                    qJ.o(3, ((Wa)js0).c);
                    js js1 = (js)((ej)((Wa)js0).c).j(gs.a, ((cb)this.B), 0);
                    js0 = Wl.G(((cb)this.B), js1);
                }
                return ((js)object0).d(js0);
            }
            case 3: {
                List list0 = (List)((dj)(((bn)this.B))).k(((CA)object0), object1);
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object2 = list0.get(v1);
                    if(object2 != null) {
                        HA hA0 = ((CA)object0).A;
                        if(hA0 != null && !hA0.d(object2)) {
                            throw new IllegalArgumentException("item can\'t be saved");
                        }
                    }
                }
                return !list0.isEmpty() ? new ArrayList(list0) : null;
            }
            case 4: {
                tx tx0 = (tx)object0;
                ((mH)this.B).e(((Wt)object1).a);
                return PJ.a;
            }
            case 5: {
                ZD zD0 = (ZD)object1;
                Ry ry0 = (Ry)this.B;
                synchronized(ry0.b) {
                    if(((Ly)ry0.r.getValue()).compareTo(Ly.D) >= 0) {
                        if(((Set)object0) instanceof Gk) {
                            Object[] arr_object = ((Gk)(((Set)object0))).A;
                            int v3 = ((Gk)(((Set)object0))).z;
                            for(int v4 = 0; v4 < v3; ++v4) {
                                Object object4 = arr_object[v4];
                                if(!(object4 instanceof iF) || ((iF)object4).d(1)) {
                                    ry0.g.add(object4);
                                }
                            }
                        }
                        else {
                            for(Object object5: ((Set)object0)) {
                                if(!(object5 instanceof iF) || ((iF)object5).d(1)) {
                                    ry0.g.add(object5);
                                }
                            }
                        }
                        t70 = ry0.s();
                    }
                    else {
                        t70 = null;
                    }
                }
                if(t70 != null) {
                    ((U7)t70).l(PJ.a);
                }
                return PJ.a;
            }
            case 6: {
                int v5 = ((Number)object0).intValue();
                wc wc0 = ((vc)object1).getKey();
                vc vc0 = ((sA)this.B).D.c(wc0);
                if(wc0 != B1.T) {
                    return ((vc)object1) == vc0 ? ((int)(v5 + 1)) : 0x80000000;
                }
                om om0;
                for(om0 = (om)(((vc)object1)); true; om0 = om1) {
                    om om1 = null;
                    if(om0 == null) {
                        om0 = null;
                        break;
                    }
                    if(om0 == ((om)vc0) || !(om0 instanceof mB)) {
                        break;
                    }
                    a9 a90 = (a9)xm.A.get(((xm)om0));
                    if(a90 != null) {
                        om1 = a90.getParent();
                    }
                }
                if(om0 != ((om)vc0)) {
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + om0 + ", expected child of " + ((om)vc0) + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'").toString());
                }
                if(((om)vc0) != null) {
                    ++v5;
                }
                return v5;
            }
            case 7: {
                ZD zD1 = (ZD)object1;
                if(!(((Set)object0) instanceof Collection) || !((Set)object0).isEmpty()) {
                    for(Object object6: ((Set)object0)) {
                        if(!(object6 instanceof iF) || ((iF)object6).d(4)) {
                            ((o7)this.B).j(((Set)object0));
                            return PJ.a;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                return PJ.a;
            }
            case 8: {
                ZD zD2 = (ZD)object1;
                while(true) {
                    BE bE0 = (BE)this.B;
                    AtomicReference atomicReference0 = bE0.b;
                    Object object7 = atomicReference0.get();
                    if(object7 == null) {
                        collection0 = (Set)object0;
                    }
                    else if(object7 instanceof Set) {
                        collection0 = G9.G(new Set[]{object7, ((Set)object0)});
                    }
                    else {
                        if(!(object7 instanceof List)) {
                            break;
                        }
                        collection0 = F9.W(((Collection)object7), Collections.singletonList(((Set)object0)));
                    }
                    do {
                        if(atomicReference0.compareAndSet(object7, collection0)) {
                            if(BE.a(bE0)) {
                                OA oA0 = new OA(5, bE0);
                                ((bj)bE0.a).n(oA0);
                            }
                            return PJ.a;
                        }
                    }
                    while(atomicReference0.get() == object7);
                }
                qJ.x("Unexpected notification");
                throw null;
            }
            case 9: {
                jn jn0 = (jn)object1;
                return new Il(ol.b(0, ((n6)this.B).a(0, ((int)(0xFFFFFFFFL & ((Pl)object0).a)))));
            }
            default: {
                return new Il(((o6)this.B).a(0L, ((Pl)object0).a, ((jn)object1)));
            }
        }
    }
}

