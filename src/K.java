import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.gestures.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;

public final class K extends bn implements Zi {
    public final int A;
    public final Object B;

    public K(int v, Object object0) {
        this.A = v;
        this.B = object0;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        CancellationException cancellationException0;
        ni ni0;
        ti ti1;
        bt bt9;
        bt bt8;
        bt bt5;
        int v3;
        bt bt2;
        LinkedHashSet linkedHashSet0;
        PJ pJ0;
        int v = 0;
        switch(this.A) {
            case 0: {
                u9 u90 = (u9)this.B;
                if(!((Boolean)u90.n(a.c)).booleanValue()) {
                    for(ViewParent viewParent0 = ((View)Pr.o(u90, P2.f)).getParent(); viewParent0 != null && viewParent0 instanceof ViewGroup; viewParent0 = ((ViewGroup)viewParent0).getParent()) {
                        if(((ViewGroup)viewParent0).shouldDelayChildPressedState()) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
            case 1: {
                return (Boolean)((Ff)this.B).R.c();
            }
            case 2: {
                return new aM(((s3)this.B).a.g.getTextLocale(), ((s3)this.B).d.d.getText());
            }
            case 3: {
                Boolean boolean0 = Boolean.valueOf(!((Boolean)((H3)this.B).I.getValue()).booleanValue());
                ((H3)this.B).I.setValue(boolean0);
                return PJ.a;
            }
            case 4: {
                return Boolean.valueOf(pl.H(((QH)this.B).a()));
            }
            case 5: {
                ((R3)this.B).b = null;
                return PJ.a;
            }
            case 6: {
                return ((k4)this.B).c();
            }
            case 7: {
                ((v9)this.B).P.c();
                return true;
            }
            case 8: {
                Kb kb0 = (Kb)this.B;
                U6 u60 = kb0.Q;
                while(true) {
                    pJ0 = PJ.a;
                    if(!u60.a.k()) {
                        break;
                    }
                    bt bt0 = u60.a;
                    if(bt0.j()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Vy vy0 = (Vy)((Hb)bt0.z[bt0.B - 1]).a.c();
                    if(!(vy0 == null ? true : kb0.F0(vy0, kb0.V))) {
                        break;
                    }
                    ((Hb)bt0.m(bt0.B - 1)).b.l(pJ0);
                }
                if(kb0.U) {
                    Vy vy1 = kb0.E0();
                    if(vy1 != null && kb0.F0(vy1, kb0.V)) {
                        kb0.U = false;
                    }
                }
                kb0.X.e = Kb.D0(kb0);
                return pJ0;
            }
            case 9: {
                return ((VH)this.B).d();
            }
            case 10: {
                return new MH(((Xu)this.B), 0.0f);
            }
            case 11: {
                gb gb0 = (gb)this.B;
                Iterator iterator0 = ((LinkedHashSet)gb0.d).iterator();
            alab1:
                while(true) {
                    while(true) {
                        boolean z = iterator0.hasNext();
                        linkedHashSet0 = (LinkedHashSet)gb0.b;
                        if(!z) {
                            break alab1;
                        }
                        Object object1 = iterator0.next();
                        is is0 = (is)(((pi)object1));
                        is is1 = is0.z;
                        if(!is1.L) {
                            continue alab1;
                        }
                        bt bt1 = null;
                        while(is1 != null) {
                            if(is1 instanceof ui) {
                                linkedHashSet0.add(((ui)is1));
                            }
                            else if((is1.B & 0x400) != 0 && is1 instanceof ke) {
                                is is2 = ((ke)is1).N;
                                int v1 = 0;
                                while(is2 != null) {
                                    if((is2.B & 0x400) != 0) {
                                        ++v1;
                                        if(v1 == 1) {
                                            is1 = is2;
                                        }
                                        else {
                                            if(bt1 == null) {
                                                bt1 = new bt(new is[16]);
                                            }
                                            if(is1 != null) {
                                                bt1.b(is1);
                                                is1 = null;
                                            }
                                            bt1.b(is2);
                                        }
                                    }
                                    is2 = is2.E;
                                }
                                if(v1 != 1) {
                                    goto label_79;
                                }
                                continue;
                            }
                        label_79:
                            is1 = Lm.o(bt1);
                        }
                        is is3 = is0.z;
                        if(!is3.L) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        bt2 = new bt(new is[16]);
                        is is4 = is3.E;
                        if(is4 == null) {
                            Lm.i(bt2, is3);
                        }
                        else {
                            bt2.b(is4);
                        }
                    label_89:
                        if(bt2.k()) {
                            break;
                        }
                    }
                    is is5 = (is)bt2.m(bt2.B - 1);
                    if((is5.C & 0x400) == 0) {
                        Lm.i(bt2, is5);
                        goto label_89;
                    }
                    else {
                        while(true) {
                            if(is5 == null) {
                                goto label_89;
                            }
                            if((is5.B & 0x400) != 0) {
                                bt bt3 = null;
                                while(is5 != null) {
                                    if(is5 instanceof ui) {
                                        linkedHashSet0.add(((ui)is5));
                                    }
                                    else if((is5.B & 0x400) != 0 && is5 instanceof ke) {
                                        is is6 = ((ke)is5).N;
                                        int v2 = 0;
                                        while(is6 != null) {
                                            if((is6.B & 0x400) != 0) {
                                                ++v2;
                                                if(v2 == 1) {
                                                    is5 = is6;
                                                }
                                                else {
                                                    if(bt3 == null) {
                                                        bt3 = new bt(new is[16]);
                                                    }
                                                    if(is5 != null) {
                                                        bt3.b(is5);
                                                        is5 = null;
                                                    }
                                                    bt3.b(is6);
                                                }
                                            }
                                            is6 = is6.E;
                                        }
                                        if(v2 != 1) {
                                            goto label_120;
                                        }
                                        continue;
                                    }
                                label_120:
                                    is5 = Lm.o(bt3);
                                }
                                goto label_89;
                            }
                            is5 = is5.E;
                        }
                    }
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                LinkedHashSet linkedHashSet1 = (LinkedHashSet)gb0.d;
                linkedHashSet1.clear();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                LinkedHashSet linkedHashSet3 = (LinkedHashSet)gb0.c;
                for(Object object2: linkedHashSet3) {
                    gi gi0 = (gi)object2;
                    is is7 = (is)gi0;
                    is is8 = is7.z;
                    ti ti0 = ti.B;
                    if(is8.L) {
                        boolean z1 = false;
                        boolean z2 = true;
                        ui ui0 = null;
                        bt bt4 = null;
                        while(is8 != null) {
                            if(is8 instanceof ui) {
                                if(ui0 != null) {
                                    z1 = true;
                                }
                                if(linkedHashSet0.contains(((ui)is8))) {
                                    linkedHashSet2.add(((ui)is8));
                                    z2 = false;
                                }
                                ui0 = (ui)is8;
                            }
                            else if((is8.B & 0x400) != 0 && is8 instanceof ke) {
                                for(is is9 = ((ke)is8).N; is9 != null; is9 = is9.E) {
                                    if((is9.B & 0x400) != 0) {
                                        ++v;
                                        if(v == 1) {
                                            is8 = is9;
                                        }
                                        else {
                                            if(bt4 == null) {
                                                v3 = v;
                                                bt5 = new bt(new is[16]);
                                            }
                                            else {
                                                v3 = v;
                                                bt5 = bt4;
                                            }
                                            if(is8 != null) {
                                                bt5.b(is8);
                                                is8 = null;
                                            }
                                            bt5.b(is9);
                                            bt4 = bt5;
                                            v = v3;
                                        }
                                    }
                                }
                                if(v == 1) {
                                    v = 0;
                                    continue;
                                }
                            }
                            is8 = Lm.o(bt4);
                            v = 0;
                        }
                        is is10 = is7.z;
                        if(!is10.L) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        bt bt6 = new bt(new is[16]);
                        is is11 = is10.E;
                        if(is11 == null) {
                            Lm.i(bt6, is10);
                        }
                        else {
                            bt6.b(is11);
                        }
                        while(bt6.k()) {
                            is is12 = (is)bt6.m(bt6.B - 1);
                            if((is12.C & 0x400) == 0) {
                                Lm.i(bt6, is12);
                            }
                            else {
                                while(is12 != null) {
                                    if((is12.B & 0x400) != 0) {
                                        bt bt7 = null;
                                        while(is12 != null) {
                                            if(is12 instanceof ui) {
                                                if(ui0 != null) {
                                                    z1 = true;
                                                }
                                                if(linkedHashSet0.contains(((ui)is12))) {
                                                    linkedHashSet2.add(((ui)is12));
                                                    z2 = false;
                                                }
                                                ui0 = (ui)is12;
                                                is12 = Lm.o(bt7);
                                            }
                                            else {
                                                if((is12.B & 0x400) == 0 || !(is12 instanceof ke)) {
                                                    bt9 = bt6;
                                                }
                                                else {
                                                    is is13 = ((ke)is12).N;
                                                    int v4 = 0;
                                                    while(is13 != null) {
                                                        if((is13.B & 0x400) == 0) {
                                                            bt8 = bt6;
                                                        }
                                                        else {
                                                            ++v4;
                                                            if(v4 == 1) {
                                                                bt8 = bt6;
                                                                is12 = is13;
                                                            }
                                                            else {
                                                                if(bt7 == null) {
                                                                    bt8 = bt6;
                                                                    bt7 = new bt(new is[16]);
                                                                }
                                                                else {
                                                                    bt8 = bt6;
                                                                }
                                                                if(is12 != null) {
                                                                    bt7.b(is12);
                                                                    is12 = null;
                                                                }
                                                                bt7.b(is13);
                                                            }
                                                        }
                                                        is13 = is13.E;
                                                        bt6 = bt8;
                                                    }
                                                    bt9 = bt6;
                                                    if(v4 == 1) {
                                                        goto label_239;
                                                    }
                                                }
                                                is12 = Lm.o(bt7);
                                            label_239:
                                                bt6 = bt9;
                                            }
                                        }
                                        break;
                                    }
                                    is12 = is12.E;
                                }
                            }
                        }
                        if(z2) {
                            if(z1) {
                                ti1 = Lm.I(gi0);
                            }
                            else {
                                if(ui0 != null) {
                                    ti0 = ui0.E0();
                                }
                                ti1 = ti0;
                            }
                            gi0.s(ti1);
                        }
                    }
                    else {
                        gi0.s(ti0);
                    }
                    v = 0;
                }
                linkedHashSet3.clear();
                for(Object object3: linkedHashSet0) {
                    ui ui1 = (ui)object3;
                    if(ui1.L) {
                        ti ti2 = ui1.E0();
                        ui1.F0();
                        if(ti2 != ui1.E0() || linkedHashSet2.contains(ui1)) {
                            Lm.T(ui1);
                        }
                    }
                }
                linkedHashSet0.clear();
                linkedHashSet2.clear();
                if(!linkedHashSet1.isEmpty()) {
                    throw new IllegalStateException("Unprocessed FocusProperties nodes");
                }
                if(!linkedHashSet3.isEmpty()) {
                    throw new IllegalStateException("Unprocessed FocusEvent nodes");
                }
                if(!linkedHashSet0.isEmpty()) {
                    throw new IllegalStateException("Unprocessed FocusTarget nodes");
                }
                return PJ.a;
            }
            case 12: {
                ((ui)this.B).D0();
                return PJ.a;
            }
            case 13: {
                Ci ci0 = (Ci)this.B;
                is is14 = ci0.z;
                bt bt10 = null;
                while(true) {
                    ni0 = ni.D;
                    if(is14 == null) {
                        break;
                    }
                    if(is14 instanceof ui) {
                        return ((ui)is14).D0().a ? Boolean.valueOf(qJ.g0(((ui)is14))) : Boolean.valueOf(Ik.q(((ui)is14), 7, ni0));
                    }
                    if((is14.B & 0x400) != 0 && is14 instanceof ke) {
                        is is15 = ((ke)is14).N;
                        int v5 = 0;
                        while(is15 != null) {
                            if((is15.B & 0x400) != 0) {
                                ++v5;
                                if(v5 == 1) {
                                    is14 = is15;
                                }
                                else {
                                    if(bt10 == null) {
                                        bt10 = new bt(new is[16]);
                                    }
                                    if(is14 != null) {
                                        bt10.b(is14);
                                        is14 = null;
                                    }
                                    bt10.b(is15);
                                }
                            }
                            is15 = is15.E;
                        }
                        if(v5 != 1) {
                            is14 = Lm.o(bt10);
                        }
                    }
                    else {
                        is14 = Lm.o(bt10);
                    }
                }
                is is16 = ci0.z;
                if(!is16.L) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                bt bt11 = new bt(new is[16]);
                is is17 = is16.E;
                if(is17 == null) {
                    Lm.i(bt11, is16);
                }
                else {
                    bt11.b(is17);
                }
                while(bt11.k()) {
                    is is18 = (is)bt11.m(bt11.B - 1);
                    if((is18.C & 0x400) == 0) {
                        Lm.i(bt11, is18);
                    }
                    else {
                        while(is18 != null) {
                            if((is18.B & 0x400) != 0) {
                                bt bt12 = null;
                                while(is18 != null) {
                                    if(is18 instanceof ui) {
                                        return ((ui)is18).D0().a ? Boolean.valueOf(qJ.g0(((ui)is18))) : Boolean.valueOf(Ik.q(((ui)is18), 7, ni0));
                                    }
                                    if((is18.B & 0x400) != 0 && is18 instanceof ke) {
                                        is is19 = ((ke)is18).N;
                                        int v6 = 0;
                                        while(is19 != null) {
                                            if((is19.B & 0x400) != 0) {
                                                ++v6;
                                                if(v6 == 1) {
                                                    is18 = is19;
                                                }
                                                else {
                                                    if(bt12 == null) {
                                                        bt12 = new bt(new is[16]);
                                                    }
                                                    if(is18 != null) {
                                                        bt12.b(is18);
                                                        is18 = null;
                                                    }
                                                    bt12.b(is19);
                                                }
                                            }
                                            is19 = is19.E;
                                        }
                                        if(v6 != 1) {
                                            is18 = Lm.o(bt12);
                                        }
                                    }
                                    else {
                                        is18 = Lm.o(bt12);
                                    }
                                }
                                break;
                            }
                            is18 = is18.E;
                        }
                    }
                }
                return Boolean.valueOf(((boolean)0));
            }
            case 14: {
                return cl.A(((Ec)this.B).k());
            }
            case 15: {
                return (InputMethodManager)((n2)((X4)this.B).a).getContext().getSystemService("input_method");
            }
            case 16: {
                ((androidx.compose.ui.node.a)this.B).W.o.U = true;
                zn zn0 = ((androidx.compose.ui.node.a)this.B).W.p;
                if(zn0 != null) {
                    zn0.Q = true;
                }
                return PJ.a;
            }
            case 17: {
                An an0 = (An)this.B;
                an0.d0.k = 0;
                bt bt13 = an0.d0.a.t();
                int v7 = bt13.B;
                if(v7 > 0) {
                    Object[] arr_object = bt13.z;
                    int v8 = 0;
                    while(true) {
                        An an1 = ((androidx.compose.ui.node.a)arr_object[v8]).W.o;
                        an1.F = an1.G;
                        an1.G = 0x7FFFFFFF;
                        an1.R = false;
                        if(an1.J == 2) {
                            an1.J = 3;
                        }
                        ++v8;
                        if(v8 >= v7) {
                            break;
                        }
                    }
                }
                Bn bn0 = an0.d0;
                bt bt14 = bn0.a.t();
                int v9 = bt14.B;
                if(v9 > 0) {
                    Object[] arr_object1 = bt14.z;
                    int v10 = 0;
                    while(true) {
                        ((androidx.compose.ui.node.a)arr_object1[v10]).W.o.S.d = false;
                        ++v10;
                        if(v10 >= v9) {
                            break;
                        }
                    }
                }
                an0.E().q0().d();
                androidx.compose.ui.node.a a0 = bn0.a;
                bt bt15 = a0.t();
                int v11 = bt15.B;
                if(v11 > 0) {
                    Object[] arr_object2 = bt15.z;
                    int v12 = 0;
                    while(true) {
                        androidx.compose.ui.node.a a1 = (androidx.compose.ui.node.a)arr_object2[v12];
                        if(a1.W.o.F != a1.r()) {
                            a0.H();
                            a0.w();
                            if(a1.r() == 0x7FFFFFFF) {
                                a1.W.o.o0();
                            }
                        }
                        ++v12;
                        if(v12 >= v11) {
                            break;
                        }
                    }
                }
                bt bt16 = a0.t();
                int v13 = bt16.B;
                if(v13 > 0) {
                    Object[] arr_object3 = bt16.z;
                    while(true) {
                        wn wn0 = ((androidx.compose.ui.node.a)arr_object3[v]).W.o.S;
                        wn0.e = wn0.d;
                        ++v;
                        if(v >= v13) {
                            break;
                        }
                    }
                }
                return PJ.a;
            }
            case 18: {
                ((Bn)this.B).a().b(((Bn)this.B).q);
                return PJ.a;
            }
            case 19: {
                return new Po(((HA)this.B), Kg.z);
            }
            case 20: {
                ks ks0 = (ks)this.B;
                ks0.f = false;
                HashSet hashSet0 = new HashSet();
                bt bt17 = ks0.d;
                int v14 = bt17.B;
                bt bt18 = ks0.e;
                if(v14 > 0) {
                    Object[] arr_object4 = bt17.z;
                    int v15 = 0;
                    while(true) {
                        androidx.compose.ui.node.a a2 = (androidx.compose.ui.node.a)arr_object4[v15];
                        wy wy0 = (wy)bt18.z[v15];
                        is is20 = (is)a2.V.f;
                        if(is20.L) {
                            ks.b(is20, wy0, hashSet0);
                        }
                        ++v15;
                        if(v15 >= v14) {
                            break;
                        }
                    }
                }
                bt17.f();
                bt18.f();
                bt bt19 = ks0.b;
                int v16 = bt19.B;
                bt bt20 = ks0.c;
                if(v16 > 0) {
                    Object[] arr_object5 = bt19.z;
                    while(true) {
                        b6 b60 = (b6)arr_object5[v];
                        wy wy1 = (wy)bt20.z[v];
                        if(b60.L) {
                            ks.b(b60, wy1, hashSet0);
                        }
                        ++v;
                        if(v >= v16) {
                            break;
                        }
                    }
                }
                bt19.f();
                bt20.f();
                for(Object object4: hashSet0) {
                    ((b6)object4).F0();
                }
                return PJ.a;
            }
            case 21: {
                return (Ec)((X4)this.B).c;
            }
            case 22: {
                return ((zt)this.B).D0();
            }
            case 23: {
                Jt jt0 = ((Jt)this.B).J;
                if(jt0 != null) {
                    jt0.M0();
                }
                return PJ.a;
            }
            case 24: {
                ((bj)this.B).n(Jt.a0);
                return PJ.a;
            }
            case 25: {
                HashMap hashMap0 = new HashMap();
                tw tw0 = (tw)this.B;
                int v17 = tw0.a.size();
                while(v < v17) {
                    Mm mm0 = (Mm)tw0.a.get(v);
                    int v18 = mm0.a;
                    ym ym0 = mm0.b == null ? v18 : new ym(v18, mm0.b);
                    LinkedHashSet linkedHashSet4 = hashMap0.get(ym0);
                    if(linkedHashSet4 == null) {
                        linkedHashSet4 = new LinkedHashSet();
                        hashMap0.put(ym0, linkedHashSet4);
                    }
                    linkedHashSet4.add(mm0);
                    ++v;
                }
                return hashMap0;
            }
            case 26: {
                Bx bx0 = (Bx)this.B;
                if(((in)bx0.N.getValue()) != null && ((Pl)bx0.M.getValue()) != null) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 27: {
                return Lk.l0(((Number)((Zi)this.B).c()).floatValue(), 0.0f, 1.0f);
            }
            case 28: {
                Ry ry0 = (Ry)this.B;
                synchronized(ry0.b) {
                    T7 t70 = ry0.s();
                    if(((Ly)ry0.r.getValue()).compareTo(Ly.A) > 0) {
                        if(t70 != null) {
                            ((U7)t70).l(PJ.a);
                        }
                        return PJ.a;
                    }
                    Throwable throwable0 = ry0.d;
                    cancellationException0 = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                    cancellationException0.initCause(throwable0);
                }
                throw cancellationException0;
            }
            default: {
                CA cA0 = (CA)this.B;
                G7 g70 = cA0.z;
                Object object0 = cA0.C;
                if(object0 == null) {
                    throw new IllegalArgumentException("Value should be initialized");
                }
                return ((dj)g70.A).k(cA0, object0);
            }
        }
    }
}

