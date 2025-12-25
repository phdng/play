import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;

public final class Lq implements dj {
    public final Context A;
    public final Ws B;
    public final int z;

    public Lq(Context context0, Ws ws0, int v) {
        this.z = v;
        this.A = context0;
        this.B = ws0;
        super();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        Ok ok1;
        PJ pJ0 = PJ.a;
        Context context0 = this.A;
        Ws ws0 = this.B;
        gs gs0 = gs.a;
        if(this.z != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return pJ0;
            }
            TF.a(c.q(c.e(gs0, 1.0f)), jA.a(24.0f), ((Q9)((cb)object0).k(R9.a)).p, 0L, 3.0f, 0.0f, null, CM.j(((cb)object0), 0x16509CF6, new Lq(context0, ws0, 0)), ((cb)object0), 0xC06006, 104);
            return pJ0;
        }
        cb cb0 = (cb)object0;
        if((3 & ((Number)object1).intValue()) == 2 && cb0.D()) {
            cb0.Q();
            return pJ0;
        }
        js js0 = a.g(c.e(gs0, 1.0f), 24.0f);
        cb0.V(0xE32F0E82);
        Ur ur0 = ba.a(e5.c, cb0);
        cb0.V(-1323940314);
        int v = cb0.P;
        xw xw0 = cb0.n();
        Ta.i.getClass();
        lb lb0 = Sa.b;
        Ca ca0 = Ik.K(js0);
        cb0.Y();
        if(cb0.O) {
            cb0.m(lb0);
        }
        else {
            cb0.k0();
        }
        D2 d20 = Sa.e;
        pl.L(cb0, d20, ur0);
        D2 d21 = Sa.d;
        pl.L(cb0, d21, xw0);
        D2 d22 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v)) {
            C4.q(v, cb0, v, d22);
        }
        C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
        Ok ok0 = cl.b;
        if(ok0 == null) {
            Nk nk0 = new Nk("Outlined.Warning");
            GE gE0 = new GE(M9.b);
            aw aw0 = new aw(0);
            aw0.g(1.0f, 21.0f);
            aw0.d(22.0f);
            aw0.e(12.0f, 2.0f);
            aw0.e(1.0f, 21.0f);
            aw0.a();
            aw0.g(13.0f, 18.0f);
            aw0.d(-2.0f);
            aw0.k(-2.0f);
            aw0.d(2.0f);
            aw0.k(2.0f);
            aw0.a();
            aw0.g(13.0f, 14.0f);
            aw0.d(-2.0f);
            aw0.k(-4.0f);
            aw0.d(2.0f);
            aw0.k(4.0f);
            aw0.a();
            Nk.a(nk0, aw0.a, gE0);
            Ok ok2 = nk0.b();
            cl.b = ok2;
            ok1 = ok2;
        }
        else {
            ok1 = ok0;
        }
        Fk.a(ok1, null, c.l(gs0, 24.0f), 0xFFFFA72600000000L, cb0, 0xDB0, 0);
        pl.f(cb0, c.g(gs0, 16.0f));
        yI yI0 = ((EJ)cb0.k(FJ.a)).f;
        kI.b("Module Updated", null, ((Q9)cb0.k(R9.a)).q, 0L, null, Vi.D, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 0x30006, 0, 0xFFDA);
        pl.f(cb0, c.g(gs0, 16.0f));
        yI yI1 = ((EJ)cb0.k(FJ.a)).k;
        kI.b("The PlayStrong module has been updated. You must force stop Google Play Store to apply the changes.", null, ((Q9)cb0.k(R9.a)).s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb0, 6, 0, 0xFFFA);
        pl.f(cb0, c.g(gs0, 24.0f));
        js js1 = c.e(gs0, 1.0f);
        cb0.V(693286680);
        Ur ur1 = oA.a(e5.b, B1.G, cb0);
        cb0.V(-1323940314);
        int v1 = cb0.P;
        xw xw1 = cb0.n();
        Ca ca1 = Ik.K(js1);
        cb0.Y();
        if(cb0.O) {
            cb0.m(lb0);
        }
        else {
            cb0.k0();
        }
        pl.L(cb0, d20, ur1);
        pl.L(cb0, d21, xw1);
        if(cb0.O || !Jk.j(cb0.L(), v1)) {
            C4.q(v1, cb0, v1, d22);
        }
        C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
        cb0.V(0x39E8C45E);
        boolean z = cb0.h(context0);
        xq xq0 = cb0.L();
        if(z || xq0 == Xa.a) {
            xq0 = new xq(context0, ws0);
            cb0.h0(xq0);
        }
        cb0.r(false);
        CM.a(xq0, c.b(90.0f, 0.0f, 2), false, null, null, null, null, null, null, Ka.g, cb0, 0x30000030, 508);
        C4.s(cb0, false, true, false, false);
        C4.s(cb0, false, true, false, false);
        return pJ0;
    }
}

