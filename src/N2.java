import android.content.Context;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.node.a;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

public final class N2 extends bn implements bj {
    public final int A;
    public final Object B;
    public final Object C;

    public N2(Object object0, int v, Object object1) {
        this.A = v;
        this.B = object0;
        this.C = object1;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        String s;
        h7 h70 = null;
        boolean z = false;
        switch(this.A) {
            case 0: {
                Re re0 = (Re)object0;
                ((Context)this.B).getApplicationContext().registerComponentCallbacks(((O2)this.C));
                return new M2(((Context)this.B), 0, ((O2)this.C));
            }
            case 1: {
                Re re1 = (Re)object0;
                ((Bx)this.B).L = (Kj)this.C;
                ((Bx)this.B).k();
                return new B3(0);
            }
            case 2: {
                Throwable throwable0 = (Throwable)object0;
                synchronized(((V3)this.B).C) {
                    ((V3)this.B).E.remove(((W3)this.C));
                    return PJ.a;
                }
            }
            case 3: {
                Throwable throwable1 = (Throwable)object0;
                ((Choreographer)((X3)this.B).A).removeFrameCallback(((W3)this.C));
                return PJ.a;
            }
            case 4: {
                js js0 = ((js)object0).d(((js)this.C));
                ((a)this.B).W(js0);
                return PJ.a;
            }
            case 5: {
                ((xn)object0).b();
                Mf.D(((xn)object0), ((x3)this.B), ((GE)this.C), 0.0f, null, 60);
                return PJ.a;
            }
            case 6: {
                Throwable throwable2 = (Throwable)object0;
                ((U6)this.B).a.l(((Hb)this.C));
                return PJ.a;
            }
            case 7: {
                Throwable throwable3 = (Throwable)object0;
                synchronized(((i7)this.B).A) {
                    ArrayList arrayList0 = ((i7)this.B).C;
                    Object object2 = ((az)this.C).z;
                    if(object2 != null) {
                        h70 = (h7)object2;
                    }
                    arrayList0.remove(h70);
                    return PJ.a;
                }
            }
            case 8: {
                KeyEvent keyEvent0 = ((Km)object0).a;
                if(((VH)this.B).a() == Mj.A && keyEvent0.getKeyCode() == 4 && cl.u(Lm.K(keyEvent0), 1)) {
                    ((PH)this.C).e(null);
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            case 9: {
                vK.a(((uK)this.B), ((tx)object0));
                if(!Ik.j(((tx)object0))) {
                    long v2 = Ik.N(((tx)object0), false);
                    ((tx)object0).a();
                    mf mf0 = new mf(v2);
                    ((o7)this.C).j(mf0);
                }
                return PJ.a;
            }
            case 10: {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append((((gg)this.B) == ((gg)object0) ? " > " : "   "));
                ((G7)this.C).getClass();
                if(((gg)object0) instanceof ga) {
                    StringBuilder stringBuilder1 = new StringBuilder("CommitTextCommand(text.length=");
                    stringBuilder1.append(((ga)(((gg)object0))).a.a.length());
                    stringBuilder1.append(", newCursorPosition=");
                    s = C4.m(stringBuilder1, ((ga)(((gg)object0))).b, ')');
                }
                else if(((gg)object0) instanceof WC) {
                    StringBuilder stringBuilder2 = new StringBuilder("SetComposingTextCommand(text.length=");
                    stringBuilder2.append(((WC)(((gg)object0))).a.a.length());
                    stringBuilder2.append(", newCursorPosition=");
                    s = C4.m(stringBuilder2, ((WC)(((gg)object0))).b, ')');
                }
                else if(((gg)object0) instanceof VC) {
                    s = ((gg)object0).toString();
                }
                else if(((gg)object0) instanceof ne) {
                    s = ((gg)object0).toString();
                }
                else if(((gg)object0) instanceof oe) {
                    s = ((gg)object0).toString();
                }
                else if(((gg)object0) instanceof XC) {
                    s = ((gg)object0).toString();
                }
                else if(((gg)object0) instanceof Ch) {
                    ((Ch)(((gg)object0))).getClass();
                    s = "FinishComposingTextCommand()";
                }
                else if(((gg)object0) instanceof me) {
                    ((me)(((gg)object0))).getClass();
                    s = "DeleteAllCommand()";
                }
                else {
                    String s1 = bz.a(((gg)object0).getClass()).b();
                    if(s1 == null) {
                        s1 = "{anonymous EditCommand}";
                    }
                    s = "Unknown EditCommand: " + s1;
                }
                stringBuilder0.append(s);
                return stringBuilder0.toString();
            }
            case 11: {
                Throwable throwable4 = (Throwable)object0;
                ((Pj)this.B).A.removeCallbacks(((Oj)this.C));
                return PJ.a;
            }
            case 12: {
                Re re2 = (Re)object0;
                ((nl)this.B).a.b(((kl)this.C));
                ((nl)this.B).b.setValue(Boolean.TRUE);
                return new M2(((nl)this.B), 1, ((kl)this.C));
            }
            case 13: {
                Throwable throwable5 = (Throwable)object0;
                synchronized(((cn)this.B).a) {
                    ((cn)this.B).b.remove(((U7)this.C));
                    return PJ.a;
                }
            }
            case 14: {
                Re re3 = (Re)object0;
                ((Po)this.B).c.remove(this.C);
                return new M2(((Po)this.B), 2, this.C);
            }
            case 15: {
                Throwable throwable6 = (Throwable)object0;
                Ry ry0 = (Ry)this.B;
                Object object3 = ry0.b;
                Throwable throwable7 = (Throwable)this.C;
                synchronized(object3) {
                    if(throwable7 == null) {
                        throwable7 = null;
                    }
                    else if(throwable6 != null) {
                        if(throwable6 instanceof CancellationException) {
                            throwable6 = null;
                        }
                        if(throwable6 != null) {
                            Fd.k(throwable7, throwable6);
                        }
                    }
                    ry0.d = throwable7;
                    ry0.r.getClass();
                    ry0.r.i(null, Ly.z);
                    return PJ.a;
                }
            }
            case 16: {
                ((hb)this.B).x(object0);
                Gk gk0 = (Gk)this.C;
                if(gk0 != null) {
                    gk0.add(object0);
                }
                return PJ.a;
            }
            case 17: {
                fh fh0 = new fh(((qL)this.C), ((qL)object0));
                ((ct)this.B).a.setValue(fh0);
                return PJ.a;
            }
            case 18: {
                long v5 = ((Wt)object0).a;
                SB sB0 = (SB)this.B;
                if(sB0.d) {
                    v5 = Wt.h(v5, -1.0f);
                }
                long v6 = sB0.a(((xB)this.C), v5, 2);
                if(sB0.d) {
                    v6 = Wt.h(v6, -1.0f);
                }
                return new Wt(v6);
            }
            case 19: {
                long v7 = ((tx)object0).c;
                Y9 y90 = (Y9)this.C;
                PH pH0 = (PH)((DE)this.B).b;
                if(pH0.i().a.a.length() != 0 && (pH0.d != null && pH0.d.d() != null)) {
                    PH.a(pH0, pH0.i(), v7, false, false, y90, false);
                    z = true;
                }
                if(z) {
                    ((tx)object0).a();
                }
                return PJ.a;
            }
            case 20: {
                Zp.i(((Zp)object0), ((Sw)this.B), 0, 0, ((uD)this.C).c0, 4);
                return PJ.a;
            }
            case 21: {
                KeyEvent keyEvent1 = ((Km)object0).a;
                InputDevice inputDevice0 = keyEvent1.getDevice();
                if(inputDevice0 != null && inputDevice0.supportsSource(0x201) && !inputDevice0.isVirtual() && cl.u(Lm.K(keyEvent1), 2)) {
                    boolean z1 = cl.i(keyEvent1, 19);
                    li li0 = (li)this.B;
                    if(z1) {
                        return Boolean.valueOf(li0.b(5));
                    }
                    if(cl.i(keyEvent1, 20)) {
                        return Boolean.valueOf(li0.b(6));
                    }
                    if(cl.i(keyEvent1, 21)) {
                        return Boolean.valueOf(li0.b(3));
                    }
                    if(cl.i(keyEvent1, 22)) {
                        return Boolean.valueOf(li0.b(4));
                    }
                    if(cl.i(keyEvent1, 23)) {
                        le le0 = ((VH)this.C).c;
                        if(le0 != null) {
                            eI eI0 = le0.a;
                            if(((iI)eI0.b.get()) != null) {
                                eI0.a.a(fI.B);
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
            case 22: {
                Re re4 = (Re)object0;
                return new M2(((Ws)this.B), 4, ((Ns)this.C));
            }
            case 23: {
                Re re5 = (Re)object0;
                ((bJ)this.B).i.add(((bJ)this.C));
                return new M2(((bJ)this.B), 5, ((bJ)this.C));
            }
            case 24: {
                Re re6 = (Re)object0;
                return new M2(((bJ)this.B), 6, ((WI)this.C));
            }
            case 25: {
                Re re7 = (Re)object0;
                ((bJ)this.B).h.add(((YI)this.C));
                return new M2(((bJ)this.B), 7, ((YI)this.C));
            }
            case 26: {
                ((Number)object0).longValue();
                float f = ((YJ)this.B).e;
                ((YJ)this.B).e = 0.0f;
                ((bj)this.C).n(f);
                return PJ.a;
            }
            case 27: {
                Re re8 = (Re)object0;
                NL nL0 = (NL)this.B;
                int v8 = nL0.s;
                View view0 = (View)this.C;
                if(v8 == 0) {
                    Bl bl0 = nL0.t;
                    FK.u(view0, bl0);
                    if(view0.isAttachedToWindow()) {
                        view0.requestApplyInsets();
                    }
                    view0.addOnAttachStateChangeListener(bl0);
                    MK.b(view0, bl0);
                }
                ++nL0.s;
                return new M2(nL0, 8, view0);
            }
            default: {
                hM hM0 = (hM)this.B;
                if(!hM0.B) {
                    fp fp0 = ((e2)object0).a.b();
                    Ca ca0 = (Ca)this.C;
                    hM0.D = ca0;
                    if(hM0.C == null) {
                        hM0.C = fp0;
                        fp0.a(hM0);
                        return PJ.a;
                    }
                    if(fp0.c.compareTo(Yo.B) >= 0) {
                        Ca ca1 = new Ca(-2000640158, true, new gM(hM0, ca0, 1));
                        hM0.A.j(ca1);
                    }
                }
                return PJ.a;
            }
        }
    }
}

