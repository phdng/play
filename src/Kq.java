import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;

public final class Kq implements dj {
    public final Context A;
    public final Ws B;
    public final Ws C;
    public final Ws D;
    public final int z;

    public Kq(Context context0, Ws ws0, Ws ws1, Ws ws2, int v) {
        this.z = v;
        this.A = context0;
        this.B = ws0;
        this.C = ws1;
        this.D = ws2;
        super();
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        D2 d23;
        Ok ok1;
        PJ pJ0 = PJ.a;
        gs gs0 = gs.a;
        if(this.z != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return pJ0;
            }
            TF.a(c.q(c.e(gs0, 1.0f)), jA.a(24.0f), ((Q9)((cb)object0).k(R9.a)).p, 0L, 3.0f, 0.0f, null, CM.j(((cb)object0), 0xE69968F5, new Kq(this.A, this.B, this.C, this.D, 0)), ((cb)object0), 0xC06006, 104);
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
        Ok ok0 = Pr.v;
        if(ok0 == null) {
            Nk nk0 = new Nk("Filled.FileDownload");
            d23 = d22;
            GE gE0 = new GE(M9.b);
            aw aw0 = new aw(0);
            aw0.g(19.0f, 9.0f);
            aw0.d(-4.0f);
            aw0.j(3.0f);
            ew ew0 = new ew(9.0f);
            aw0.a.add(ew0);
            aw0.k(6.0f);
            ew ew1 = new ew(5.0f);
            aw0.a.add(ew1);
            aw0.f(7.0f, 7.0f);
            aw0.f(7.0f, -7.0f);
            aw0.a();
            aw0.g(5.0f, 18.0f);
            aw0.k(2.0f);
            aw0.d(14.0f);
            aw0.k(-2.0f);
            ew ew2 = new ew(5.0f);
            aw0.a.add(ew2);
            aw0.a();
            Nk.a(nk0, aw0.a, gE0);
            Ok ok2 = nk0.b();
            Pr.v = ok2;
            ok1 = ok2;
        }
        else {
            ok1 = ok0;
            d23 = d22;
        }
        long v1 = ((Q9)cb0.k(R9.a)).a;
        Fk.a(ok1, null, c.l(gs0, 24.0f), v1, cb0, 0x1B0, 0);
        pl.f(cb0, c.g(gs0, 16.0f));
        yI yI0 = ((EJ)cb0.k(FJ.a)).f;
        kI.b("Download Complete", null, ((Q9)cb0.k(R9.a)).q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 6, 0, 0xFFFA);
        pl.f(cb0, c.g(gs0, 16.0f));
        yI yI1 = ((EJ)cb0.k(FJ.a)).k;
        kI.b("The update has been downloaded successfully. Click Install to proceed with the installation.", null, ((Q9)cb0.k(R9.a)).s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb0, 6, 0, 0xFFFA);
        pl.f(cb0, c.g(gs0, 24.0f));
        js js1 = c.e(gs0, 1.0f);
        cb0.V(693286680);
        Ur ur1 = oA.a(e5.b, B1.G, cb0);
        cb0.V(-1323940314);
        int v2 = cb0.P;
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
        if(cb0.O || !Jk.j(cb0.L(), v2)) {
            C4.q(v2, cb0, v2, d23);
        }
        C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
        cb0.V(0x39E7221D);
        Context context0 = this.A;
        boolean z = cb0.h(context0);
        Jq jq0 = cb0.L();
        if(z || jq0 == Xa.a) {
            jq0 = new Jq(this.B, this.C, this.D, context0);
            cb0.h0(jq0);
        }
        cb0.r(false);
        CM.a(jq0, c.b(90.0f, 0.0f, 2), false, null, null, null, null, null, null, Ka.f, cb0, 0x30000030, 508);
        C4.s(cb0, false, true, false, false);
        C4.s(cb0, false, true, false, false);
        return pJ0;
    }
}

