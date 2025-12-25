import android.graphics.Matrix;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.node.a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;
import java.util.regex.Matcher;

public final class G7 implements LF, N7, Sh, wg {
    public Object A;
    public Object B;
    public final int z;

    public G7(int v) {
        this.z = v;
        switch(v) {
            case 5: {
                super();
                this.A = new G7(4);
                this.B = new G7(4);
                return;
            }
            case 15: {
                super();
                this.A = ol.G(Boolean.FALSE, B1.j0);
                return;
            }
            case 18: {
                super();
                this.A = new bt(new a[16]);
                return;
            }
            case 20: {
                super();
                this.A = new LinkedHashMap();
                this.B = new LinkedHashMap();
                return;
            }
            case 23: {
                super();
                this.A = new MA(4);
                this.B = new zg();
                return;
            }
            case 25: {
                super();
                this.A = new bt(new Reference[16]);
                this.B = new ReferenceQueue();
                return;
            }
            default: {
                super();
                this.A = Ik.J(lb.I);
                this.B = new hJ(new v2(6));  // initializer: Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V
            }
        }
    }

    public G7(int v, boolean z) {
        this.z = v;
        super();
    }

    public G7(Xn xn0) {
        this.z = 12;
        super();
        this.A = xn0;
        this.B = new LinkedHashMap();
    }

    public G7(Y7 y70) {
        this.z = 2;
        super();
        this.B = y70;
        this.A = new r1(5, this);
    }

    public G7(a a0) {
        this.z = 11;
        super();
        this.A = a0;
        this.B = ol.G(null, B1.j0);
    }

    public G7(in in0) {
        this.z = 9;
        super();
        this.A = in0;
        this.B = new U6(2);
    }

    public G7(Object object0) {
        this.z = 15;
        this(15);
        this.B = ol.G(object0, B1.j0);
        ol.G(object0, B1.j0);
    }

    public G7(Object object0, int v, Object object1) {
        this.z = v;
        this.A = object0;
        this.B = object1;
        super();
    }

    public G7(Matcher matcher0) {
        this.z = 14;
        super();
        this.A = matcher0;
    }

    public G7(mu mu0, nu nu0) {
        this.z = 17;
        super();
        this.B = mu0;
        this.A = nu0;
    }

    public G7(qo qo0, bj bj0, Ca ca0) {
        this.z = 13;
        super();
        this.A = (bn)bj0;
        this.B = ca0;
    }

    public G7(byte[] arr_b) {
        this.z = 0;
        super();
        this.A = F7.b;
        this.B = arr_b;
    }

    public G7(float[] arr_f) {
        this.z = 1;
        super();
        this.A = arr_f;
        this.B = new int[2];
    }

    @Override  // wg
    public boolean a(CharSequence charSequence0, int v, int v1, zJ zJ0) {
        if((zJ0.c & 4) > 0) {
            return true;
        }
        if(((SJ)this.A) == null) {
            Spannable spannable0 = charSequence0 instanceof Spannable ? ((Spannable)charSequence0) : new SpannableString(charSequence0);
            this.A = new SJ(spannable0);
        }
        ((h1)this.B).getClass();
        AJ aJ0 = new AJ(zJ0);
        ((SJ)this.A).setSpan(aJ0, v, v1, 33);
        return true;
    }

    @Override  // Sh
    public Object b(Th th0, Pb pb0) {
        w4 w40 = new w4(new Wy(), th0, ((WE)this.B), 2);  // initializer: Ljava/lang/Object;-><init>()V
        Object object0 = ((I8)this.A).b(w40, pb0);
        return object0 == Fc.z ? object0 : PJ.a;
    }

    @Override  // LF
    public void c(KF kF0) {
        LinkedHashMap linkedHashMap0 = (LinkedHashMap)this.B;
        linkedHashMap0.clear();
        Iterator iterator0 = kF0.z.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = ((Xn)this.A).b(object0);
            Integer integer0 = (Integer)linkedHashMap0.get(object1);
            int v = integer0 == null ? 0 : ((int)integer0);
            if(v == 7) {
                iterator0.remove();
            }
            else {
                linkedHashMap0.put(object1, ((int)(v + 1)));
            }
        }
    }

    @Override  // N7
    public void e(View view0, float[] arr_f) {
        Qr.d(arr_f);
        this.v(view0, arr_f);
    }

    @Override  // LF
    public boolean f(Object object0, Object object1) {
        Xn xn0 = (Xn)this.A;
        return Jk.j(xn0.b(object0), xn0.b(object1));
    }

    public void g(a a0) {
        if(!a0.B()) {
            throw new IllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        ((hJ)this.B).add(a0);
    }

    @Override  // wg
    public Object getResult() {
        return (SJ)this.A;
    }

    public void h(a a0, boolean z) {
        G7 g70 = (G7)this.A;
        if(z) {
            g70.g(a0);
            return;
        }
        if(!((hJ)g70.B).contains(a0)) {
            ((G7)this.B).g(a0);
        }
    }

    public void i(long v, List list0) {
        Object object1;
        U6 u60 = (U6)this.B;
        int v1 = list0.size();
        boolean z = true;
        int v2 = 0;
        while(v2 < v1) {
            is is0 = (is)list0.get(v2);
            if(z) {
                bt bt0 = u60.a;
                int v3 = bt0.B;
                if(v3 > 0) {
                    Object[] arr_object = bt0.z;
                    int v4 = 0;
                    while(true) {
                        Object object0 = arr_object[v4];
                        if(Jk.j(((Dt)object0).b, is0)) {
                            object1 = object0;
                            goto label_20;
                        }
                        if(v4 + 1 >= v3) {
                            break;
                        }
                        ++v4;
                    }
                }
                object1 = null;
            label_20:
                if(((Dt)object1) == null) {
                    z = false;
                }
                else {
                    ((Dt)object1).h = true;
                    ((Dt)object1).c.a(v);
                    u60 = (Dt)object1;
                    goto label_30;
                }
            }
            Dt dt0 = new Dt(is0);
            dt0.c.a(v);
            u60.a.b(dt0);
            u60 = dt0;
        label_30:
            ++v2;
        }
    }

    public void j(r r0, String s) {
        ((J5)this.A).getClass();
        v v0 = Wl.T(r0, s);
        Vector vector0 = (Vector)this.B;
        zy zy0 = new zy();  // initializer: Ljava/lang/Object;-><init>()V
        h h0 = new h(2);
        h0.a(r0);
        h0.a(v0);
        gd gd0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        gd0.B = -1;
        hd hd0 = new hd(gd0);  // initializer: Lz;-><init>(Lgd;)V
        hd0.C = -1;
        zy0.z = hd0;
        vector0.addElement(zy0);
    }

    public ZH k(List list0) {
        Exception exception1;
        int v1;
        gg gg0;
        sI sI0 = null;
        try {
            gg0 = null;
            int v = list0.size();
            v1 = 0;
        }
        catch(Exception exception0) {
            exception1 = exception0;
            goto label_16;
        }
        while(v1 < v) {
            try {
                gg gg1 = (gg)list0.get(v1);
                gg0 = gg1;
                gg1.a(((hg)this.B));
                ++v1;
                gg0 = gg1;
                continue;
            }
            catch(Exception exception1) {
            }
        label_16:
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Error while applying EditCommand batch to buffer (length=" + ((hg)this.B).a.b() + ", composition=" + ((hg)this.B).c() + ", selection=" + sI.g(Lk.c(((hg)this.B).b, ((hg)this.B).c)) + "):");
            stringBuilder0.append('\n');
            F9.S(list0, stringBuilder0, new N2(gg0, 10, this), 60);
            throw new RuntimeException(stringBuilder0.toString(), exception1);
        }
        R4 r40 = new R4(((hg)this.B).a.toString(), null, 6);
        long v2 = Lk.c(((hg)this.B).b, ((hg)this.B).c);
        sI sI1 = new sI(v2);
        if(!sI.f(((ZH)this.A).b)) {
            sI0 = sI1;
        }
        ZH zH0 = new ZH(r40, (sI0 == null ? Lk.c(sI.d(v2), sI.e(v2)) : sI0.a), ((hg)this.B).c());
        this.A = zH0;
        return zH0;
    }

    public void l() {
        mu mu0 = (mu)this.B;
        nu nu0 = (nu)this.A;
        mu0.b.remove(nu0);
        if(Jk.j(mu0.c, nu0)) {
            mu0.c = null;
        }
        nu0.b.remove(this);
        jj jj0 = nu0.c;
        if(jj0 != null) {
            ((Zi)jj0).c();
        }
        nu0.c = null;
    }

    public boolean m(vi vi0, boolean z) {
        boolean z2;
        boolean z1;
        U6 u60 = (U6)this.B;
        if(!u60.a(((Wp)vi0.c), ((in)this.A), vi0, z)) {
            return false;
        }
        bt bt0 = u60.a;
        int v = bt0.B;
        if(v > 0) {
            Object[] arr_object = bt0.z;
            int v1 = 0;
            z1 = false;
            do {
                z1 = ((Dt)arr_object[v1]).h(vi0, z) || z1;
                ++v1;
            }
            while(v1 < v);
        }
        else {
            z1 = false;
        }
        int v2 = bt0.B;
        if(v2 > 0) {
            Object[] arr_object1 = bt0.z;
            int v3 = 0;
            z2 = false;
            do {
                z2 = ((Dt)arr_object1[v3]).g(vi0) || z2;
                ++v3;
            }
            while(v3 < v2);
        }
        else {
            z2 = false;
        }
        u60.c(vi0);
        return z2 || z1;
    }

    public static void n(a a0) {
        int v = 0;
        if(a0.W.c != 5 || a0.W.e || a0.W.d || a0.e0 || !a0.C()) {
        label_35:
            a0.d0 = false;
            bt bt1 = a0.t();
            int v2 = bt1.B;
            if(v2 > 0) {
                Object[] arr_object = bt1.z;
                while(true) {
                    G7.n(((a)arr_object[v]));
                    ++v;
                    if(v >= v2) {
                        break;
                    }
                }
            }
        }
        else {
            is is0 = (is)a0.V.f;
            if((is0.C & 0x100) == 0) {
                goto label_35;
            }
            else {
                while(true) {
                    if(is0 == null) {
                        goto label_35;
                    }
                    if((is0.B & 0x100) != 0) {
                        is is1 = is0;
                        bt bt0 = null;
                        while(is1 != null) {
                            if(is1 instanceof vj) {
                                ((vj)is1).E(Lm.U(((vj)is1), 0x100));
                            }
                            else if((is1.B & 0x100) != 0 && is1 instanceof ke) {
                                is is2 = ((ke)is1).N;
                                int v1 = 0;
                                while(is2 != null) {
                                    if((is2.B & 0x100) != 0) {
                                        ++v1;
                                        if(v1 == 1) {
                                            is1 = is2;
                                        }
                                        else {
                                            if(bt0 == null) {
                                                bt0 = new bt(new is[16]);
                                            }
                                            if(is1 != null) {
                                                bt0.b(is1);
                                                is1 = null;
                                            }
                                            bt0.b(is2);
                                        }
                                    }
                                    is2 = is2.E;
                                }
                                if(v1 != 1) {
                                    goto label_30;
                                }
                                continue;
                            }
                        label_30:
                            is1 = Lm.o(bt0);
                        }
                    }
                    if((is0.C & 0x100) != 0) {
                        is0 = is0.E;
                        continue;
                    }
                    goto label_35;
                }
            }
        }
    }

    public W7 o() {
        return ((Y7)this.B).z.c;
    }

    public List p() {
        if(((Or)this.B) == null) {
            this.B = new Or(this);
        }
        return (Or)this.B;
    }

    public long q() {
        return ((Y7)this.B).z.d;
    }

    // Deobfuscation rating: LOW(20)
    public boolean r() {
        return !((hJ)((G7)this.B).B).isEmpty() || !((hJ)((G7)this.A).B).isEmpty() ? 1 : 0;
    }

    public Ur s() {
        Ur ur0 = (Ur)((Wv)this.B).getValue();
        if(ur0 == null) {
            throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.");
        }
        return ur0;
    }

    public boolean t(a a0) {
        if(!a0.B()) {
            throw new IllegalStateException("DepthSortedSet.remove called on an unattached node");
        }
        return ((hJ)this.B).remove(a0);
    }

    @Override
    public String toString() {
        switch(this.z) {
            case 4: {
                return ((hJ)this.B).toString();
            }
            case 26: {
                return "Bounds{lower=" + ((Al)this.A) + " upper=" + ((Al)this.B) + "}";
            }
            default: {
                return super.toString();
            }
        }
    }

    public void u(long v) {
        ((Y7)this.B).z.d = v;
    }

    public void v(View view0, float[] arr_f) {
        ViewParent viewParent0 = view0.getParent();
        float[] arr_f1 = (float[])this.A;
        if(viewParent0 instanceof View) {
            this.v(((View)viewParent0), arr_f);
            float f = -((float)view0.getScrollX());
            float f1 = -((float)view0.getScrollY());
            Qr.d(arr_f1);
            Qr.f(arr_f1, f, f1);
            CM.z(arr_f, arr_f1);
            float f2 = (float)view0.getLeft();
            float f3 = (float)view0.getTop();
            Qr.d(arr_f1);
            Qr.f(arr_f1, f2, f3);
        }
        else {
            int[] arr_v = (int[])this.B;
            view0.getLocationInWindow(arr_v);
            float f4 = -((float)view0.getScrollX());
            float f5 = -((float)view0.getScrollY());
            Qr.d(arr_f1);
            Qr.f(arr_f1, f4, f5);
            CM.z(arr_f, arr_f1);
            float f6 = (float)arr_v[0];
            float f7 = (float)arr_v[1];
            Qr.d(arr_f1);
            Qr.f(arr_f1, f6, f7);
        }
        CM.z(arr_f, arr_f1);
        Matrix matrix0 = view0.getMatrix();
        if(!matrix0.isIdentity()) {
            qJ.m0(matrix0, arr_f1);
            CM.z(arr_f, arr_f1);
        }
    }
}

