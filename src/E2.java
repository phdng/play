import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.node.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class E2 extends C0 implements Wd {
    public final n2 C;
    public int D;
    public final B2 E;
    public final AccessibilityManager F;
    public final o2 G;
    public final p2 H;
    public List I;
    public final Handler J;
    public final r1 K;
    public int L;
    public AccessibilityNodeInfo M;
    public boolean N;
    public final HashMap O;
    public final HashMap P;
    public final NE Q;
    public final NE R;
    public int S;
    public Integer T;
    public final n5 U;
    public final o7 V;
    public boolean W;
    public G7 X;
    public final m5 Y;
    public final n5 Z;
    public w2 a0;
    public Object b0;
    public final n5 c0;
    public final HashMap d0;
    public final HashMap e0;
    public final String f0;
    public final String g0;
    public final DE h0;
    public final LinkedHashMap i0;
    public x2 j0;
    public boolean k0;
    public final c2 l0;
    public final ArrayList m0;
    public final B2 n0;
    public int o0;
    public static final int[] p0;

    static {
        E2.p0 = new int[]{0x7F070001, 0x7F070002, 0x7F07000D, 0x7F070018, 0x7F07001B, 0x7F07001C, 0x7F07001D, 0x7F07001E, 0x7F07001F, 0x7F070020, 0x7F070003, 0x7F070004, 0x7F070005, 0x7F070006, 0x7F070007, 0x7F070008, 0x7F070009, 0x7F07000A, 0x7F07000B, 0x7F07000C, 0x7F07000E, 0x7F07000F, 0x7F070010, 0x7F070011, 0x7F070012, 0x7F070013, 0x7F070014, 0x7F070015, 0x7F070016, 0x7F070017, 0x7F070019, 0x7F07001A};  // id:accessibility_custom_action_0
    }

    public E2(n2 n20) {
        this.C = n20;
        this.D = 0x80000000;
        this.E = new B2(this, 0);
        AccessibilityManager accessibilityManager0 = (AccessibilityManager)n20.getContext().getSystemService("accessibility");
        this.F = accessibilityManager0;
        this.G = new o2(this);
        this.H = new p2(this);
        this.I = accessibilityManager0.getEnabledAccessibilityServiceList(-1);
        this.o0 = 1;
        this.J = new Handler(Looper.getMainLooper());
        this.K = new r1(2, new u2(this));
        this.L = 0x80000000;
        this.O = new HashMap();
        this.P = new HashMap();
        this.Q = new NE();
        this.R = new NE();
        this.S = -1;
        this.U = new n5();
        this.V = Wl.a(1, 0, 6);
        this.W = true;
        this.Y = new m5();  // initializer: LtD;-><init>()V
        this.Z = new n5();
        this.b0 = Kg.z;
        this.c0 = new n5();
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.g0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.h0 = new DE();
        this.i0 = new LinkedHashMap();
        this.j0 = new x2(n20.J.s(), Kg.z);
        n20.addOnAttachStateChangeListener(new r2(0, this));
        this.l0 = new c2(1, this);
        this.m0 = new ArrayList();
        this.n0 = new B2(this, 1);
    }

    // Deobfuscation rating: LOW(30)
    public static final boolean A(nB nB0) {
        return Float.compare(((Number)((Zi)nB0.a).c()).floatValue(), 0.0f) > 0 && !nB0.c || ((Number)((Zi)nB0.a).c()).floatValue() < ((Number)((Zi)nB0.b).c()).floatValue() && nB0.c;
    }

    // Deobfuscation rating: LOW(30)
    public static final boolean B(nB nB0) {
        return Float.compare(((Number)((Zi)nB0.a).c()).floatValue(), ((Number)((Zi)nB0.b).c()).floatValue()) < 0 && !nB0.c || ((Number)((Zi)nB0.a).c()).floatValue() > 0.0f && nB0.c;
    }

    public final int C(int v) {
        return v == this.C.J.s().g ? -1 : v;
    }

    public final void D(xC xC0, x2 x20) {
        a a0;
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        List list0 = xC0.g(false, true);
        int v1 = list0.size();
        for(int v2 = 0; true; ++v2) {
            a0 = xC0.c;
            if(v2 >= v1) {
                break;
            }
            xC xC1 = (xC)list0.get(v2);
            if(this.p().containsKey(xC1.g)) {
                int v3 = xC1.g;
                if(!x20.c.contains(v3)) {
                    this.y(a0);
                    return;
                }
                linkedHashSet0.add(v3);
            }
        }
        for(Object object0: x20.c) {
            if(!linkedHashSet0.contains(((Number)object0).intValue())) {
                this.y(a0);
                return;
            }
            if(false) {
                break;
            }
        }
        List list1 = xC0.g(false, true);
        int v4 = list1.size();
        for(int v = 0; v < v4; ++v) {
            xC xC2 = (xC)list1.get(v);
            if(this.p().containsKey(xC2.g)) {
                this.D(xC2, ((x2)this.i0.get(xC2.g)));
            }
        }
    }

    public final void E(xC xC0, x2 x20) {
        List list0 = xC0.g(false, true);
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            xC xC1 = (xC)list0.get(v2);
            if(this.p().containsKey(xC1.g) && !x20.c.contains(xC1.g)) {
                this.Q(xC1);
            }
        }
        LinkedHashMap linkedHashMap0 = this.i0;
        for(Object object0: linkedHashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(!this.p().containsKey(map$Entry0.getKey())) {
                int v3 = ((Number)map$Entry0.getKey()).intValue();
                m5 m50 = this.Y;
                if(m50.containsKey(v3)) {
                    m50.remove(v3);
                }
                else {
                    this.Z.add(v3);
                }
            }
        }
        List list1 = xC0.g(false, true);
        int v4 = list1.size();
        for(int v = 0; v < v4; ++v) {
            xC xC2 = (xC)list1.get(v);
            if(this.p().containsKey(xC2.g)) {
                int v5 = xC2.g;
                if(linkedHashMap0.containsKey(v5)) {
                    this.E(xC2, ((x2)linkedHashMap0.get(v5)));
                }
            }
        }
    }

    public final void F(String s, int v) {
        G7 g70 = this.X;
        if(g70 == null) {
            return;
        }
        if(Build.VERSION.SDK_INT < 29) {
            return;
        }
        Object object0 = g70.A;
        AutofillId autofillId0 = Eb.a(((ContentCaptureSession)object0), N0.h(cl.z(((View)g70.B)).a), ((long)v));
        if(autofillId0 == null) {
            throw new IllegalStateException("Invalid content capture ID");
        }
        Eb.e(((ContentCaptureSession)object0), autofillId0, s);
    }

    public final boolean G(AccessibilityEvent accessibilityEvent0) {
        if(!this.v()) {
            return false;
        }
        switch(accessibilityEvent0.getEventType()) {
            case 0x800: 
            case 0x8000: {
                this.N = true;
            }
        }
        try {
            boolean z = ((Boolean)this.E.n(accessibilityEvent0)).booleanValue();
            this.N = false;
            return z;
        }
        catch(Throwable throwable0) {
            this.N = false;
            throw throwable0;
        }
    }

    public final boolean H(int v, int v1, Integer integer0, List list0) {
        if(v != 0x80000000 && (this.v() || this.X != null)) {
            AccessibilityEvent accessibilityEvent0 = this.k(v, v1);
            if(integer0 != null) {
                accessibilityEvent0.setContentChangeTypes(((int)integer0));
            }
            if(list0 != null) {
                accessibilityEvent0.setContentDescription(cl.w(list0, ","));
            }
            return this.G(accessibilityEvent0);
        }
        return false;
    }

    public static void I(E2 e20, int v, int v1, Integer integer0, int v2) {
        if((v2 & 4) != 0) {
            integer0 = null;
        }
        e20.H(v, v1, integer0, null);
    }

    public final void J(int v, int v1, String s) {
        AccessibilityEvent accessibilityEvent0 = this.k(this.C(v), 0x20);
        accessibilityEvent0.setContentChangeTypes(v1);
        if(s != null) {
            accessibilityEvent0.getText().add(s);
        }
        this.G(accessibilityEvent0);
    }

    public final void K(int v) {
        w2 w20 = this.a0;
        if(w20 != null) {
            xC xC0 = w20.a;
            if(v != xC0.g) {
                return;
            }
            if(SystemClock.uptimeMillis() - w20.f <= 1000L) {
                AccessibilityEvent accessibilityEvent0 = this.k(this.C(xC0.g), 0x20000);
                accessibilityEvent0.setFromIndex(w20.d);
                accessibilityEvent0.setToIndex(w20.e);
                accessibilityEvent0.setAction(w20.b);
                accessibilityEvent0.setMovementGranularity(w20.c);
                accessibilityEvent0.getText().add(E2.t(xC0));
                this.G(accessibilityEvent0);
            }
        }
        this.a0 = null;
    }

    public final void L(a a0, n5 n50) {
        a a1;
        if(!a0.B()) {
            return;
        }
        if(this.C.k().A.containsKey(a0)) {
            return;
        }
        n5 n51 = this.U;
        int v = n51.B;
        for(int v1 = 0; true; ++v1) {
            a1 = null;
            if(v1 >= v) {
                break;
            }
            if(Lm.N(((a)n51.A[v1]), a0)) {
                return;
            }
        }
        if(!a0.V.d(8)) {
            for(a0 = a0.q(); true; a0 = a0.q()) {
                if(a0 == null) {
                    a0 = null;
                    break;
                }
                if(a0.V.d(8)) {
                    break;
                }
            }
        }
        if(a0 != null) {
            tC tC0 = a0.n();
            if(tC0 != null) {
                if(!tC0.A) {
                    for(a a2 = a0.q(); a2 != null; a2 = a2.q()) {
                        tC tC1 = a2.n();
                        if(tC1 != null && tC1.A) {
                            a1 = a2;
                            break;
                        }
                    }
                    if(a1 != null) {
                        a0 = a1;
                    }
                }
                int v2 = a0.A;
                if(!n50.add(v2)) {
                    return;
                }
                E2.I(this, this.C(v2), 0x800, 1, 8);
            }
        }
    }

    public final void M(a a0) {
        if(!a0.B()) {
            return;
        }
        if(this.C.k().A.containsKey(a0)) {
            return;
        }
        int v = a0.A;
        nB nB0 = (nB)this.O.get(v);
        nB nB1 = (nB)this.P.get(v);
        if(nB0 == null && nB1 == null) {
            return;
        }
        AccessibilityEvent accessibilityEvent0 = this.k(v, 0x1000);
        if(nB0 != null) {
            accessibilityEvent0.setScrollX(((int)((Number)((Zi)nB0.a).c()).floatValue()));
            accessibilityEvent0.setMaxScrollX(((int)((Number)((Zi)nB0.b).c()).floatValue()));
        }
        if(nB1 != null) {
            accessibilityEvent0.setScrollY(((int)((Number)((Zi)nB1.a).c()).floatValue()));
            accessibilityEvent0.setMaxScrollY(((int)((Number)((Zi)nB1.b).c()).floatValue()));
        }
        this.G(accessibilityEvent0);
    }

    public final boolean N(xC xC0, int v, int v1, boolean z) {
        DC dC0 = sC.g;
        boolean z1 = false;
        if(xC0.d.z.containsKey(dC0) && Lm.l(xC0)) {
            ej ej0 = (ej)((y0)xC0.d.a(dC0)).b;
            return ej0 == null ? false : ((Boolean)ej0.j(v, v1, Boolean.valueOf(z))).booleanValue();
        }
        if(v == v1 && v1 == this.S) {
            return false;
        }
        String s = E2.t(xC0);
        if(s == null) {
            return false;
        }
        if(v < 0 || v != v1 || v1 > s.length()) {
            v = -1;
        }
        this.S = v;
        if(s.length() > 0) {
            z1 = true;
        }
        int v2 = xC0.g;
        int v3 = this.C(v2);
        Integer integer0 = null;
        Integer integer1 = z1 ? this.S : null;
        Integer integer2 = z1 ? this.S : null;
        if(z1) {
            integer0 = s.length();
        }
        this.G(this.l(v3, integer1, integer2, integer0, s));
        this.K(v2);
        return true;
    }

    public final ArrayList O(boolean z, ArrayList arrayList0) {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        ArrayList arrayList1 = new ArrayList();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.m(((xC)arrayList0.get(v1)), arrayList1, linkedHashMap0);
        }
        ArrayList arrayList2 = new ArrayList();
        int v2 = G9.F(arrayList1);
        if(v2 >= 0) {
            int v3 = 0;
            while(true) {
                xC xC0 = (xC)arrayList1.get(v3);
                if(v3 != 0) {
                    Vy vy0 = xC0.f();
                    Vy vy1 = xC0.f();
                    float f = vy0.b;
                    float f1 = vy1.d;
                    boolean z1 = Float.compare(f, f1) >= 0;
                    int v4 = G9.F(arrayList2);
                    if(v4 >= 0) {
                        int v5 = 0;
                        while(true) {
                            Vy vy2 = (Vy)((Jv)arrayList2.get(v5)).z;
                            float f2 = vy2.d;
                            if(!z1 && vy2.b < f2 && Math.max(f, vy2.b) < Math.min(f1, f2)) {
                                arrayList2.set(v5, new Jv(new Vy(Math.max(vy2.a, 0.0f), Math.max(vy2.b, f), Math.min(vy2.c, Infinityf), Math.min(f2, f1)), ((Jv)arrayList2.get(v5)).A));
                                ((List)((Jv)arrayList2.get(v5)).A).add(xC0);
                                goto label_32;
                            }
                            if(v5 == v4) {
                                break;
                            }
                            ++v5;
                        }
                    }
                }
                arrayList2.add(new Jv(xC0.f(), G9.H(new xC[]{xC0})));
            label_32:
                if(v3 == v2) {
                    break;
                }
                ++v3;
            }
        }
        K9.K(arrayList2, v2.d);
        ArrayList arrayList3 = new ArrayList();
        int v6 = arrayList2.size();
        for(int v7 = 0; v7 < v6; ++v7) {
            Jv jv0 = (Jv)arrayList2.get(v7);
            K9.K(((List)jv0.A), new C2(1, new C2((z ? v2.c : v2.b))));
            arrayList3.addAll(((Collection)jv0.A));
        }
        K9.K(arrayList3, new q2(0));
        int v8 = 0;
        while(v8 <= G9.F(arrayList3)) {
            List list0 = (List)linkedHashMap0.get(((xC)arrayList3.get(v8)).g);
            if(list0 == null) {
                ++v8;
            }
            else {
                if(this.w(((xC)arrayList3.get(v8)))) {
                    ++v8;
                }
                else {
                    arrayList3.remove(v8);
                }
                arrayList3.addAll(v8, list0);
                v8 += list0.size();
            }
        }
        return arrayList3;
    }

    public static CharSequence P(CharSequence charSequence0) {
        int v = 100000;
        if(charSequence0 != null && charSequence0.length() != 0 && charSequence0.length() > 100000) {
            if(Character.isHighSurrogate(charSequence0.charAt(0x1869F)) && Character.isLowSurrogate(charSequence0.charAt(100000))) {
                v = 0x1869F;
            }
            return charSequence0.subSequence(0, v);
        }
        return charSequence0;
    }

    public final void Q(xC xC0) {
        AutofillId autofillId0;
        if(this.X == null) {
            return;
        }
        Boolean boolean0 = (Boolean)Ik.x(xC0.d, AC.w);
        Object object0 = null;
        LinkedHashMap linkedHashMap0 = xC0.d.z;
        if(this.o0 == 1 && Jk.j(boolean0, Boolean.TRUE)) {
            Object object1 = linkedHashMap0.get(sC.j);
            if(object1 == null) {
                object1 = null;
            }
            if(((y0)object1) != null) {
                bj bj0 = (bj)((y0)object1).b;
                if(bj0 != null) {
                    Boolean boolean1 = (Boolean)bj0.n(Boolean.FALSE);
                }
            }
        }
        else if(this.o0 == 2 && Jk.j(boolean0, Boolean.FALSE)) {
            Object object2 = linkedHashMap0.get(sC.j);
            if(object2 == null) {
                object2 = null;
            }
            if(((y0)object2) != null) {
                bj bj1 = (bj)((y0)object2).b;
                if(bj1 != null) {
                    Boolean boolean2 = (Boolean)bj1.n(Boolean.TRUE);
                }
            }
        }
        G7 g70 = this.X;
        int v1 = xC0.g;
        if(g70 != null && Build.VERSION.SDK_INT >= 29) {
            E5 e50 = cl.z(this.C);
            if(e50 != null) {
                xC xC1 = xC0.i();
                Object object3 = g70.A;
                if(xC1 == null) {
                    autofillId0 = (AutofillId)e50.a;
                label_35:
                    gL gL0 = new gL(Eb.c(((ContentCaptureSession)object3), autofillId0, ((long)v1)));
                    tC tC0 = xC0.d;
                    if(!tC0.z.containsKey(AC.C)) {
                        LinkedHashMap linkedHashMap1 = tC0.z;
                        Object object4 = linkedHashMap1.get(AC.u);
                        if(object4 == null) {
                            object4 = null;
                        }
                        ViewStructure viewStructure0 = gL0.a;
                        if(((List)object4) != null) {
                            fL.a(viewStructure0, "android.widget.TextView");
                            fL.d(viewStructure0, cl.w(((List)object4), "\n"));
                        }
                        Object object5 = linkedHashMap1.get(AC.x);
                        if(object5 == null) {
                            object5 = null;
                        }
                        if(((R4)object5) != null) {
                            fL.a(viewStructure0, "android.widget.EditText");
                            fL.d(viewStructure0, ((R4)object5));
                        }
                        Object object6 = linkedHashMap1.get(AC.a);
                        if(object6 == null) {
                            object6 = null;
                        }
                        ViewStructure viewStructure1 = gL0.a;
                        if(((List)object6) != null) {
                            fL.b(viewStructure1, cl.w(((List)object6), "\n"));
                        }
                        Object object7 = linkedHashMap1.get(AC.s);
                        if(object7 == null) {
                            object7 = null;
                        }
                        if(((cA)object7) != null) {
                            String s = Lm.q(((cA)object7).a);
                            if(s != null) {
                                fL.a(viewStructure0, s);
                            }
                        }
                        oI oI0 = E2.u(tC0);
                        if(oI0 != null) {
                            float f = oI0.a.g.a();
                            fL.e(viewStructure1, oI0.a.g.p() * (f * AI.c(oI0.a.b.a.b)), 0, 0, 0);
                        }
                        xC xC2 = xC0.i();
                        Vy vy0 = Vy.e;
                        if(xC2 != null) {
                            Jt jt0 = xC0.c();
                            if(jt0 != null) {
                                if(jt0.H0().L) {
                                    object0 = jt0;
                                }
                                if(object0 != null) {
                                    vy0 = Lm.U(xC2.a, 8).v(((in)object0), true);
                                }
                            }
                        }
                        fL.c(viewStructure1, ((int)vy0.a), ((int)vy0.b), 0, 0, ((int)vy0.c()), ((int)vy0.b()));
                        object0 = gL0;
                    }
                }
                else {
                    autofillId0 = Eb.a(((ContentCaptureSession)object3), N0.h(cl.z(((View)g70.B)).a), ((long)xC1.g));
                    if(autofillId0 != null) {
                        goto label_35;
                    }
                }
            }
        }
        if(object0 != null) {
            n5 n50 = this.Z;
            if(n50.contains(v1)) {
                n50.remove(v1);
            }
            else {
                this.Y.put(v1, object0);
            }
        }
        List list0 = xC0.g(false, true);
        int v2 = list0.size();
        for(int v = 0; v < v2; ++v) {
            this.Q(((xC)list0.get(v)));
        }
    }

    public final void R(xC xC0) {
        if(this.X == null) {
            return;
        }
        int v = xC0.g;
        m5 m50 = this.Y;
        if(m50.containsKey(v)) {
            m50.remove(v);
        }
        else {
            this.Z.add(v);
        }
        List list0 = xC0.g(false, true);
        int v2 = list0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            this.R(((xC)list0.get(v1)));
        }
    }

    @Override  // Wd
    public final void a() {
        this.R(this.C.J.s());
        this.x();
    }

    @Override  // Wd
    public final void d() {
        this.Q(this.C.J.s());
        this.x();
    }

    @Override  // C0
    public final r1 e(View view0) {
        return this.K;
    }

    public final void g(int v, AccessibilityNodeInfo accessibilityNodeInfo0, String s, Bundle bundle0) {
        RectF rectF0;
        long v5;
        yC yC0 = (yC)this.p().get(v);
        if(yC0 != null) {
            xC xC0 = yC0.a;
            if(xC0 != null) {
                String s1 = E2.t(xC0);
                if(Jk.j(s, this.f0)) {
                    Integer integer0 = (Integer)this.d0.get(v);
                    if(integer0 != null) {
                        accessibilityNodeInfo0.getExtras().putInt(s, ((int)integer0));
                    }
                }
                else if(Jk.j(s, this.g0)) {
                    Integer integer1 = (Integer)this.e0.get(v);
                    if(integer1 != null) {
                        accessibilityNodeInfo0.getExtras().putInt(s, ((int)integer1));
                    }
                }
                else {
                    tC tC0 = xC0.d;
                    Object object0 = null;
                    if(tC0.z.containsKey(sC.a) && bundle0 != null && Jk.j(s, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                        int v1 = bundle0.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                        int v2 = bundle0.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                        if(v2 > 0 && v1 >= 0 && v1 < (s1 == null ? 0x7FFFFFFF : s1.length())) {
                            oI oI0 = E2.u(tC0);
                            if(oI0 == null) {
                                return;
                            }
                            ArrayList arrayList0 = new ArrayList();
                            for(int v3 = 0; v3 < v2; ++v3) {
                                int v4 = v1 + v3;
                                if(v4 >= oI0.a.a.a.length()) {
                                    arrayList0.add(null);
                                }
                                else {
                                    Vy vy0 = oI0.b(v4);
                                    Jt jt0 = xC0.c();
                                    if(jt0 == null) {
                                        v5 = Wt.b;
                                    }
                                    else {
                                        if(!jt0.H0().L) {
                                            jt0 = null;
                                        }
                                        if(jt0 != null) {
                                            v5 = pl.K(jt0);
                                        }
                                    }
                                    Vy vy1 = vy0.f(v5);
                                    Vy vy2 = xC0.e();
                                    Vy vy3 = vy1.c <= vy2.a || vy2.c <= vy1.a || vy1.d <= vy2.b || vy2.d <= vy1.b ? null : vy1.d(vy2);
                                    if(vy3 == null) {
                                        rectF0 = null;
                                    }
                                    else {
                                        long v6 = this.C.s(pl.d(vy3.a, vy3.b));
                                        long v7 = this.C.s(pl.d(vy3.c, vy3.d));
                                        rectF0 = new RectF(Wt.d(v6), Wt.e(v6), Wt.d(v7), Wt.e(v7));
                                    }
                                    arrayList0.add(rectF0);
                                }
                            }
                            accessibilityNodeInfo0.getExtras().putParcelableArray(s, ((Parcelable[])arrayList0.toArray(new RectF[0])));
                            return;
                        }
                        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                        return;
                    }
                    DC dC0 = AC.t;
                    LinkedHashMap linkedHashMap0 = tC0.z;
                    if(linkedHashMap0.containsKey(dC0) && bundle0 != null && Jk.j(s, "androidx.compose.ui.semantics.testTag")) {
                        Object object1 = linkedHashMap0.get(dC0);
                        if(object1 != null) {
                            object0 = object1;
                        }
                        if(((String)object0) != null) {
                            accessibilityNodeInfo0.getExtras().putCharSequence(s, ((String)object0));
                        }
                    }
                    else if(Jk.j(s, "androidx.compose.ui.semantics.id")) {
                        accessibilityNodeInfo0.getExtras().putInt(s, xC0.g);
                    }
                }
            }
        }
    }

    public final Rect h(yC yC0) {
        long v = this.C.s(pl.d(yC0.b.left, yC0.b.top));
        long v1 = this.C.s(pl.d(yC0.b.right, yC0.b.bottom));
        return new Rect(((int)(((float)Math.floor(Wt.d(v))))), ((int)(((float)Math.floor(Wt.e(v))))), ((int)(((float)Math.ceil(Wt.d(v1))))), ((int)(((float)Math.ceil(Wt.e(v1))))));
    }

    public final Object i(Qb qb0) {
        E2 e20;
        Fc fc0;
        Object object0;
        A2 a20;
        if(qb0 instanceof A2) {
            a20 = (A2)qb0;
            int v = a20.H;
            if((v & 0x80000000) == 0) {
                a20 = new A2(this, qb0);
            }
            else {
                a20.H = v ^ 0x80000000;
            }
        }
        else {
            a20 = new A2(this, qb0);
        }
        try {
            object0 = a20.F;
            fc0 = Fc.z;
            switch(a20.H) {
                case 0: {
                    goto label_13;
                }
                case 1: {
                    goto label_20;
                }
                case 2: {
                    goto label_25;
                }
            }
        }
        catch(Throwable throwable0) {
            e20.U.clear();
            throw throwable0;
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_13:
        Lk.M0(object0);
        try {
            n5 n50 = new n5();
            this.V.getClass();
            e20 = this;
            n7 n70 = new n7(this.V);
            e20 = this;
            goto label_31;
        label_20:
            n7 n71 = a20.E;
            n5 n51 = a20.D;
            e20 = a20.C;
            Lk.M0(object0);
            goto label_41;
        label_25:
            n71 = a20.E;
            n51 = a20.D;
            e20 = a20.C;
            Lk.M0(object0);
            while(true) {
                n50 = n51;
                n70 = n71;
            label_31:
                a20.C = e20;
                a20.D = n50;
                a20.E = n70;
                a20.H = 1;
                Object object1 = n70.b(a20);
                if(object1 == fc0) {
                    return fc0;
                }
                n51 = n50;
                object0 = object1;
                n71 = n70;
            label_41:
                if(!((Boolean)object0).booleanValue()) {
                    goto label_73;
                }
                n71.c();
                if(e20.X != null) {
                    e20.x();
                }
                boolean z = e20.v();
                n5 n52 = e20.U;
                if(z) {
                    int v2 = n52.B;
                    for(int v1 = 0; v1 < v2; ++v1) {
                        a a0 = (a)n52.A[v1];
                        e20.L(a0, n51);
                        e20.M(a0);
                    }
                    n51.clear();
                    if(!e20.k0) {
                        e20.k0 = true;
                        e20.J.post(e20.l0);
                    }
                }
                n52.clear();
                e20.O.clear();
                e20.P.clear();
                a20.C = e20;
                a20.D = n51;
                a20.E = n71;
                a20.H = 2;
                if(Wl.y(100L, a20) == fc0) {
                    break;
                }
            }
            return fc0;
        }
        catch(Throwable throwable0) {
            e20.U.clear();
            throw throwable0;
        }
    label_73:
        e20.U.clear();
        return PJ.a;
    }

    public final boolean j(boolean z, int v, long v1) {
        DC dC0;
        if(!Jk.j(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        Collection collection0 = this.p().values();
        if(!Wt.b(v1, Wt.d)) {
            if(Float.isNaN(Wt.d(v1)) || Float.isNaN(Wt.e(v1))) {
                throw new IllegalStateException("Offset argument contained a NaN value.");
            }
            switch(z) {
                case 0: {
                    dC0 = AC.o;
                    break;
                }
                case 1: {
                    dC0 = AC.p;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
                for(Object object0: collection0) {
                    yC yC0 = (yC)object0;
                    float f = (float)yC0.b.left;
                    float f1 = (float)yC0.b.top;
                    float f2 = (float)yC0.b.right;
                    float f3 = (float)yC0.b.bottom;
                    if(Wt.d(v1) < f || Wt.d(v1) >= f2 || Wt.e(v1) < f1 || Wt.e(v1) >= f3) {
                        continue;
                    }
                    nB nB0 = (nB)Ik.x(yC0.a.h(), dC0);
                    if(nB0 == null) {
                        continue;
                    }
                    int v2 = nB0.c ? -v : v;
                    if(v == 0 && nB0.c) {
                        v2 = -1;
                    }
                    bn bn0 = nB0.a;
                    if(v2 < 0) {
                        if(((Number)((Zi)bn0).c()).floatValue() <= 0.0f) {
                            continue;
                        }
                        return true;
                    }
                    if(((Number)((Zi)bn0).c()).floatValue() >= ((Number)((Zi)nB0.b).c()).floatValue()) {
                        continue;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final AccessibilityEvent k(int v, int v1) {
        AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain(v1);
        accessibilityEvent0.setEnabled(true);
        accessibilityEvent0.setClassName("android.view.View");
        accessibilityEvent0.setPackageName("io.github.mhmrdd.libxposed.ps.passit");
        accessibilityEvent0.setSource(this.C, v);
        if(this.v()) {
            yC yC0 = (yC)this.p().get(v);
            if(yC0 != null) {
                accessibilityEvent0.setPassword(yC0.a.h().z.containsKey(AC.C));
            }
        }
        return accessibilityEvent0;
    }

    public final AccessibilityEvent l(int v, Integer integer0, Integer integer1, Integer integer2, CharSequence charSequence0) {
        AccessibilityEvent accessibilityEvent0 = this.k(v, 0x2000);
        if(integer0 != null) {
            accessibilityEvent0.setFromIndex(integer0.intValue());
        }
        if(integer1 != null) {
            accessibilityEvent0.setToIndex(integer1.intValue());
        }
        if(integer2 != null) {
            accessibilityEvent0.setItemCount(integer2.intValue());
        }
        if(charSequence0 != null) {
            accessibilityEvent0.getText().add(charSequence0);
        }
        return accessibilityEvent0;
    }

    public final void m(xC xC0, ArrayList arrayList0, LinkedHashMap linkedHashMap0) {
        boolean z = xC0.c.R == jn.A;
        Boolean boolean0 = xC0.h().z.get(AC.l);
        if(boolean0 == null) {
            boolean0 = Boolean.FALSE;
        }
        boolean z1 = boolean0.booleanValue();
        int v1 = xC0.g;
        if((z1 || this.w(xC0)) && this.p().keySet().contains(v1)) {
            arrayList0.add(xC0);
        }
        boolean z2 = xC0.b;
        if(z1) {
            linkedHashMap0.put(v1, this.O(z, new ArrayList(xC0.g(!z2, false))));
            return;
        }
        List list0 = xC0.g(!z2, false);
        int v2 = list0.size();
        for(int v = 0; v < v2; ++v) {
            this.m(((xC)list0.get(v)), arrayList0, linkedHashMap0);
        }
    }

    public final int n(xC xC0) {
        if(!xC0.d.z.containsKey(AC.a)) {
            return xC0.d.z.containsKey(AC.y) ? ((int)(0xFFFFFFFFL & ((sI)xC0.d.a(AC.y)).a)) : this.S;
        }
        return this.S;
    }

    public final int o(xC xC0) {
        if(!xC0.d.z.containsKey(AC.a)) {
            return xC0.d.z.containsKey(AC.y) ? ((int)(((sI)xC0.d.a(AC.y)).a >> 0x20)) : this.S;
        }
        return this.S;
    }

    public final Map p() {
        if(this.W) {
            boolean z = false;
            this.W = false;
            xC xC0 = this.C.J.s();
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            if(xC0.c.C() && xC0.c.B()) {
                Vy vy0 = xC0.e();
                Lm.G(new Region(Pr.z(vy0.a), Pr.z(vy0.b), Pr.z(vy0.c), Pr.z(vy0.d)), xC0, linkedHashMap0, xC0, new Region());
            }
            this.b0 = linkedHashMap0;
            if(this.v()) {
                HashMap hashMap0 = this.d0;
                hashMap0.clear();
                HashMap hashMap1 = this.e0;
                hashMap1.clear();
                yC yC0 = (yC)this.p().get(-1);
                xC xC1 = yC0 == null ? null : yC0.a;
                if(xC1.c.R == jn.A) {
                    z = true;
                }
                ArrayList arrayList0 = this.O(z, G9.H(new xC[]{xC1}));
                int v1 = G9.F(arrayList0);
                if(1 <= v1) {
                    for(int v = 1; true; ++v) {
                        int v2 = ((xC)arrayList0.get(v - 1)).g;
                        int v3 = ((xC)arrayList0.get(v)).g;
                        hashMap0.put(v2, v3);
                        hashMap1.put(v3, v2);
                        if(v == v1) {
                            break;
                        }
                    }
                }
            }
        }
        return this.b0;
    }

    public static boolean q(xC xC0) {
        OI oI0 = (OI)Ik.x(xC0.d, AC.B);
        cA cA0 = (cA)Ik.x(xC0.d, AC.s);
        boolean z = false;
        Object object0 = xC0.d.z.get(AC.A);
        if(object0 == null) {
            object0 = null;
        }
        if(((Boolean)object0) != null) {
            if(cA0 != null) {
                z = cA.a(cA0.a, 4);
            }
            return z ? oI0 != null : true;
        }
        return oI0 != null;
    }

    public final String r(xC xC0) {
        String s = Ik.x(xC0.d, AC.b);
        OI oI0 = (OI)Ik.x(xC0.d, AC.B);
        LinkedHashMap linkedHashMap0 = xC0.d.z;
        Object object0 = linkedHashMap0.get(AC.s);
        Object object1 = null;
        if(object0 == null) {
            object0 = null;
        }
        int v = 0;
        n2 n20 = this.C;
        if(oI0 != null) {
            switch(oI0.ordinal()) {
                case 0: {
                    if((((cA)object0) == null ? false : cA.a(((cA)object0).a, 2)) && s == null) {
                        s = "On";
                    }
                    break;
                }
                case 1: {
                    if((((cA)object0) == null ? false : cA.a(((cA)object0).a, 2)) && s == null) {
                        s = "Off";
                    }
                    break;
                }
                case 2: {
                    if(s == null) {
                        s = "Partially checked";
                    }
                }
            }
        }
        Object object2 = linkedHashMap0.get(AC.A);
        if(object2 == null) {
            object2 = null;
        }
        if(((Boolean)object2) != null) {
            boolean z = ((Boolean)object2).booleanValue();
            if(!(((cA)object0) == null ? false : cA.a(((cA)object0).a, 4)) && s == null) {
                s = z ? "Selected" : "Not selected";
            }
        }
        Object object3 = linkedHashMap0.get(AC.c);
        if(object3 != null) {
            object1 = object3;
        }
        if(((fy)object1) != null) {
            if(((fy)object1) == fy.d) {
                return s == null ? "In progress" : s;
            }
            else if(s == null) {
                float f = ((fy)object1).b.a;
                float f1 = Lk.l0((((fy)object1).b.b - f == 0.0f ? 0.0f : (((fy)object1).a - f) / (((fy)object1).b.b - f)), 0.0f, 1.0f);
                if(f1 != 0.0f) {
                    if(f1 == 1.0f) {
                        return n20.getContext().getResources().getString(0x7F0B0053, new Object[]{100});  // string:template_percent "%1$d percent."
                    }
                    v = Lk.m0(Pr.z(f1 * 100.0f), 1, 99);
                }
                return n20.getContext().getResources().getString(0x7F0B0053, new Object[]{v});  // string:template_percent "%1$d percent."
            }
        }
        return s;
    }

    public final SpannableString s(xC xC0) {
        n2 n20 = this.C;
        Gi gi0 = (Gi)n20.B0.getValue();
        R4 r40 = (R4)Ik.x(xC0.d, AC.x);
        CharSequence charSequence0 = null;
        DE dE0 = this.h0;
        SpannableString spannableString0 = (SpannableString)E2.P((r40 == null ? null : Pr.B(r40, n20.D, dE0)));
        List list0 = (List)Ik.x(xC0.d, AC.u);
        if(list0 != null) {
            R4 r41 = (R4)F9.Q(list0);
            if(r41 != null) {
                charSequence0 = Pr.B(r41, n20.D, dE0);
            }
        }
        return spannableString0 == null ? ((SpannableString)E2.P(charSequence0)) : spannableString0;
    }

    public static String t(xC xC0) {
        if(xC0 == null) {
            return null;
        }
        DC dC0 = AC.a;
        tC tC0 = xC0.d;
        if(tC0.z.containsKey(dC0)) {
            return cl.w(((List)tC0.a(dC0)), ",");
        }
        LinkedHashMap linkedHashMap0 = tC0.z;
        if(linkedHashMap0.containsKey(sC.h)) {
            R4 r40 = (R4)Ik.x(tC0, AC.x);
            return r40 == null ? null : r40.a;
        }
        Object object0 = linkedHashMap0.get(AC.u);
        if(object0 == null) {
            object0 = null;
        }
        if(((List)object0) != null) {
            R4 r41 = (R4)F9.Q(((List)object0));
            return r41 == null ? null : r41.a;
        }
        return null;
    }

    public static oI u(tC tC0) {
        ArrayList arrayList0 = new ArrayList();
        y0 y00 = (y0)Ik.x(tC0, sC.a);
        if(y00 != null) {
            bj bj0 = (bj)y00.b;
            return bj0 == null || !((Boolean)bj0.n(arrayList0)).booleanValue() ? null : ((oI)arrayList0.get(0));
        }
        return null;
    }

    // Deobfuscation rating: LOW(20)
    public final boolean v() {
        return this.F.isEnabled() && !this.I.isEmpty();
    }

    public final boolean w(xC xC0) {
        List list0 = (List)Ik.x(xC0.d, AC.a);
        boolean z = (list0 == null ? null : ((String)F9.Q(list0))) != null || this.s(xC0) != null || this.r(xC0) != null || E2.q(xC0);
        return xC0.d.A || xC0.k() && z;
    }

    public final void x() {
        G7 g70 = this.X;
        if(g70 == null) {
            return;
        }
        if(Build.VERSION.SDK_INT < 29) {
            return;
        }
        m5 m50 = this.Y;
        Object object0 = g70.A;
        int v = 0;
        View view0 = (View)g70.B;
        if(!m50.isEmpty()) {
            List list0 = F9.a0(m50.values());
            ArrayList arrayList0 = new ArrayList(list0.size());
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                arrayList0.add(((gL)list0.get(v2)).a);
            }
            int v3 = Build.VERSION.SDK_INT;
            if(v3 >= 34) {
                Fb.a(((ContentCaptureSession)object0), arrayList0);
            }
            else if(v3 >= 29) {
                ViewStructure viewStructure0 = Eb.b(((ContentCaptureSession)object0), view0);
                Db.a(viewStructure0).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                Eb.d(((ContentCaptureSession)object0), viewStructure0);
                for(int v4 = 0; v4 < arrayList0.size(); ++v4) {
                    Eb.d(((ContentCaptureSession)object0), ((ViewStructure)arrayList0.get(v4)));
                }
                ViewStructure viewStructure1 = Eb.b(((ContentCaptureSession)object0), view0);
                Db.a(viewStructure1).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                Eb.d(((ContentCaptureSession)object0), viewStructure1);
            }
            m50.clear();
        }
        n5 n50 = this.Z;
        if(!n50.isEmpty()) {
            List list1 = F9.a0(n50);
            ArrayList arrayList1 = new ArrayList(list1.size());
            int v5 = list1.size();
            for(int v6 = 0; v6 < v5; ++v6) {
                arrayList1.add(((long)((Number)list1.get(v6)).intValue()));
            }
            long[] arr_v = new long[arrayList1.size()];
            for(Object object1: arrayList1) {
                arr_v[v] = ((Number)object1).longValue();
                ++v;
            }
            int v7 = Build.VERSION.SDK_INT;
            if(v7 >= 34) {
                Eb.f(((ContentCaptureSession)object0), N0.h(cl.z(view0).a), arr_v);
            }
            else if(v7 >= 29) {
                ViewStructure viewStructure2 = Eb.b(((ContentCaptureSession)object0), view0);
                Db.a(viewStructure2).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                Eb.d(((ContentCaptureSession)object0), viewStructure2);
                Eb.f(((ContentCaptureSession)object0), N0.h(cl.z(view0).a), arr_v);
                ViewStructure viewStructure3 = Eb.b(((ContentCaptureSession)object0), view0);
                Db.a(viewStructure3).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                Eb.d(((ContentCaptureSession)object0), viewStructure3);
            }
            n50.clear();
        }
    }

    public final void y(a a0) {
        if(this.U.add(a0)) {
            this.V.j(PJ.a);
        }
    }

    public static final boolean z(nB nB0, float f) {
        return Float.compare(f, 0.0f) < 0 && ((Number)((Zi)nB0.a).c()).floatValue() > 0.0f || f > 0.0f && ((Number)((Zi)nB0.a).c()).floatValue() < ((Number)((Zi)nB0.b).c()).floatValue();
    }
}

