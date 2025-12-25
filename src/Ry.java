import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public final class Ry extends eb {
    public final i7 a;
    public final Object b;
    public om c;
    public Throwable d;
    public final ArrayList e;
    public Object f;
    public Gk g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public LinkedHashSet n;
    public U7 o;
    public r1 p;
    public boolean q;
    public final bF r;
    public final rm s;
    public final xc t;
    public final Qm u;
    public static final bF v;
    public static final AtomicReference w;

    static {
        Ry.v = Fd.i(Lw.C);
        Ry.w = new AtomicReference(Boolean.FALSE);
    }

    public Ry(xc xc0) {
        i7 i70 = new i7(new K(28, this));
        this.a = i70;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new Gk();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.r = Fd.i(Ly.B);
        rm rm0 = new rm(((om)xc0.c(B1.T)));
        rm0.P(false, true, new H1(21, this));
        this.s = rm0;
        this.t = xc0.q(i70).q(rm0);
        this.u = new Qm(26);
    }

    @Override  // eb
    public final void a(hb hb0, Ca ca0) {
        try {
            boolean z = hb0.O.E;
            H1 h10 = new H1(22, hb0);
            N2 n20 = new N2(hb0, 16, null);
            ZD zD0 = gE.j();
            Vs vs0 = zD0 instanceof Vs ? ((Vs)zD0) : null;
            if(vs0 == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            Vs vs1 = vs0.A(h10, n20);
            if(vs1 == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                ZD zD1 = vs1.j();
                try {
                    hb0.i(ca0);
                }
                finally {
                    ZD.p(zD1);
                }
            }
            finally {
                Ry.q(vs1);
            }
        }
        catch(Exception exception0) {
            this.y(exception0, hb0, true);
            return;
        }
        if(!z) {
            gE.j().m();
        }
        synchronized(this.b) {
            if(((Ly)this.r.getValue()).compareTo(Ly.A) > 0 && !this.v().contains(hb0)) {
                this.e.add(hb0);
                this.f = null;
            }
        }
        try {
            synchronized(this.b) {
                ArrayList arrayList0 = this.j;
                if(arrayList0.size() > 0) {
                    ((Fs)arrayList0.get(0)).getClass();
                    throw null;
                }
            }
        }
        catch(Exception exception1) {
            this.y(exception1, hb0, true);
            return;
        }
        try {
            hb0.d();
            hb0.f();
        }
        catch(Exception exception2) {
            Ry.z(this, exception2, false, 6);
            return;
        }
        if(!z) {
            gE.j().m();
        }
    }

    @Override  // eb
    public final boolean c() {
        return false;
    }

    @Override  // eb
    public final boolean d() {
        return false;
    }

    @Override  // eb
    public final int f() {
        return 1000;
    }

    @Override  // eb
    public final xc g() {
        return this.t;
    }

    @Override  // eb
    public final void h(hb hb0) {
        T7 t70;
        synchronized(this.b) {
            if(this.h.contains(hb0)) {
                t70 = null;
            }
            else {
                this.h.add(hb0);
                t70 = this.s();
            }
        }
        if(t70 != null) {
            ((U7)t70).l(PJ.a);
        }
    }

    @Override  // eb
    public final void i(Set set0) {
    }

    @Override  // eb
    public final void k(hb hb0) {
        synchronized(this.b) {
            LinkedHashSet linkedHashSet0 = this.n;
            if(linkedHashSet0 == null) {
                linkedHashSet0 = new LinkedHashSet();
                this.n = linkedHashSet0;
            }
            linkedHashSet0.add(hb0);
        }
    }

    @Override  // eb
    public final void n(hb hb0) {
        synchronized(this.b) {
            this.e.remove(hb0);
            this.f = null;
            this.h.remove(hb0);
            this.i.remove(hb0);
        }
    }

    public static final hb o(Ry ry0, hb hb0, Gk gk0) {
        boolean z;
        if(!hb0.O.E && !hb0.P && (ry0.n == null || !ry0.n.contains(hb0))) {
            H1 h10 = new H1(22, hb0);
            N2 n20 = new N2(hb0, 16, gk0);
            ZD zD0 = gE.j();
            Vs vs0 = zD0 instanceof Vs ? ((Vs)zD0) : null;
            if(vs0 != null) {
                Vs vs1 = vs0.A(h10, n20);
                if(vs1 != null) {
                    try {
                        ZD zD1 = vs1.j();
                        try {
                            if(gk0 != null && gk0.e()) {
                                cb cb0 = hb0.O;
                                if(cb0.E) {
                                    qJ.x("Preparing a composition while composing is not supported");
                                    throw null;
                                }
                                cb0.E = true;
                                try {
                                    Object[] arr_object = gk0.A;
                                    int v2 = gk0.z;
                                    for(int v3 = 0; v3 < v2; ++v3) {
                                        hb0.x(arr_object[v3]);
                                    }
                                }
                                finally {
                                    cb0.E = false;
                                }
                            }
                            z = hb0.t();
                        }
                        catch(Throwable throwable0) {
                            ZD.p(zD1);
                            throw throwable0;
                        }
                        ZD.p(zD1);
                        return z ? hb0 : null;
                    }
                    finally {
                        Ry.q(vs1);
                    }
                }
            }
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        return null;
    }

    public static final boolean p(Ry ry0) {
        List list0;
        Gk gk0;
        boolean z = true;
        synchronized(ry0.b) {
            if(ry0.g.isEmpty()) {
                if(ry0.h.isEmpty() && !ry0.t()) {
                    z = false;
                }
                return z;
            }
            gk0 = ry0.g;
            ry0.g = new Gk();
        }
        synchronized(ry0.b) {
            list0 = ry0.v();
        }
        try {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                ((hb)list0.get(v3)).v(gk0);
                if(((Ly)ry0.r.getValue()).compareTo(Ly.A) <= 0) {
                    break;
                }
            }
            ry0.g = new Gk();
        }
        catch(Throwable throwable0) {
            synchronized(ry0.b) {
                ry0.g.a(gk0);
            }
            throw throwable0;
        }
        synchronized(ry0.b) {
            if(ry0.s() == null) {
                if(ry0.h.isEmpty() && !ry0.t()) {
                    z = false;
                }
                return z;
            }
        }
        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
    }

    public static void q(Vs vs0) {
        try {
            if(!(vs0.v() instanceof aE)) {
                return;
            }
        }
        finally {
            vs0.c();
        }
        throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
    }

    public final void r() {
        synchronized(this.b) {
            if(((Ly)this.r.getValue()).compareTo(Ly.D) >= 0) {
                this.r.getClass();
                this.r.i(null, Ly.A);
            }
        }
        this.s.a(null);
    }

    public final T7 s() {
        bF bF0 = this.r;
        int v = ((Ly)bF0.getValue()).compareTo(Ly.A);
        ArrayList arrayList0 = this.j;
        ArrayList arrayList1 = this.i;
        ArrayList arrayList2 = this.h;
        if(v <= 0) {
            this.e.clear();
            this.f = Jg.z;
            this.g = new Gk();
            arrayList2.clear();
            arrayList1.clear();
            arrayList0.clear();
            this.m = null;
            U7 u70 = this.o;
            if(u70 != null) {
                u70.u(null);
            }
            this.o = null;
            this.p = null;
            return null;
        }
        Ly ly0 = Ly.E;
        Ly ly1 = Ly.B;
        if(this.p == null) {
            if(this.c == null) {
                this.g = new Gk();
                arrayList2.clear();
                if(this.t()) {
                    ly1 = Ly.C;
                }
            }
            else {
                ly1 = !arrayList2.isEmpty() || this.g.e() || !arrayList1.isEmpty() || !arrayList0.isEmpty() || this.t() ? ly0 : Ly.D;
            }
        }
        bF0.getClass();
        bF0.i(null, ly1);
        if(ly1 == ly0) {
            U7 u71 = this.o;
            this.o = null;
            return u71;
        }
        return null;
    }

    public final boolean t() {
        if(!this.q) {
            synchronized(this.a.A) {
                boolean z = this.a.C.isEmpty();
                return !z;
            }
        }
        return false;
    }

    public final boolean u() {
        synchronized(this.b) {
            return this.g.e() || !this.h.isEmpty() || this.t();
        }
    }

    public final List v() {
        List list0 = this.f;
        if(list0 == null) {
            ArrayList arrayList0 = this.e;
            list0 = arrayList0.isEmpty() ? Jg.z : new ArrayList(arrayList0);
            this.f = list0;
        }
        return list0;
    }

    public static final void w(ArrayList arrayList0, Ry ry0, hb hb0) {
        arrayList0.clear();
        synchronized(ry0.b) {
            Iterator iterator0 = ry0.j.iterator();
            if(!iterator0.hasNext()) {
                return;
            }
            Object object1 = iterator0.next();
            ((Fs)object1).getClass();
        }
        throw null;
    }

    public final List x(List list0, Gk gk0) {
        ArrayList arrayList1;
        Object object4;
        HashMap hashMap0 = new HashMap(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = list0.get(v1);
            ((Fs)object0).getClass();
            ArrayList arrayList0 = hashMap0.get(null);
            if(arrayList0 == null) {
                arrayList0 = new ArrayList();
                hashMap0.put(null, arrayList0);
            }
            arrayList0.add(object0);
        }
        for(Object object1: hashMap0.entrySet()) {
            hb hb0 = (hb)((Map.Entry)object1).getKey();
            List list1 = (List)((Map.Entry)object1).getValue();
            qJ.k0(!hb0.O.E);
            H1 h10 = new H1(22, hb0);
            N2 n20 = new N2(hb0, 16, gk0);
            ZD zD0 = gE.j();
            Vs vs0 = zD0 instanceof Vs ? ((Vs)zD0) : null;
            if(vs0 == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            Vs vs1 = vs0.A(h10, n20);
            if(vs1 == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                ZD zD1 = vs1.j();
                try {
                    synchronized(this.b) {
                        arrayList1 = new ArrayList(list1.size());
                        int v5 = list1.size();
                        for(int v6 = 0; v6 < v5; ++v6) {
                            Fs fs0 = (Fs)list1.get(v6);
                            LinkedHashMap linkedHashMap0 = this.k;
                            fs0.getClass();
                            List list2 = (List)linkedHashMap0.get(null);
                            if(list2 == null) {
                                object4 = null;
                            }
                            else {
                                if(list2.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object object3 = list2.remove(0);
                                if(list2.isEmpty()) {
                                    linkedHashMap0.remove(null);
                                }
                                object4 = object3;
                            }
                            arrayList1.add(new Jv(fs0, object4));
                        }
                    }
                    hb0.o(arrayList1);
                }
                finally {
                    ZD.p(zD1);
                }
            }
            finally {
                Ry.q(vs1);
            }
        }
        return F9.a0(hashMap0.keySet());
    }

    public final void y(Exception exception0, hb hb0, boolean z) {
        r1 r10;
        if(((Boolean)Ry.w.get()).booleanValue() && !(exception0 instanceof Ra)) {
            synchronized(this.b) {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exception0);
                this.i.clear();
                this.h.clear();
                this.g = new Gk();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.p = new r1(25, exception0);
                if(hb0 != null) {
                    ArrayList arrayList0 = this.m;
                    if(arrayList0 == null) {
                        arrayList0 = new ArrayList();
                        this.m = arrayList0;
                    }
                    if(!arrayList0.contains(hb0)) {
                        arrayList0.add(hb0);
                    }
                    this.e.remove(hb0);
                    this.f = null;
                }
                this.s();
            }
            return;
        }
        synchronized(this.b) {
            r10 = this.p;
            if(r10 == null) {
                this.p = new r1(25, exception0);
                throw exception0;
            }
        }
        throw (Exception)r10.A;
    }

    public static void z(Ry ry0, Exception exception0, boolean z, int v) {
        if((v & 4) != 0) {
            z = false;
        }
        ry0.y(exception0, null, z);
    }
}

