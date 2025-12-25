import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences.Editor;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public abstract class Fr {
    public static final oG a;

    static {
        Fr.a = new oG(new uq(0));
    }

    public static final void A(Context context0) {
        try {
            Intent intent0 = new Intent("android.intent.action.VIEW_DOWNLOADS");
            intent0.setFlags(0x10000000);
            context0.startActivity(intent0);
        }
        catch(Exception exception0) {
            Log.e("MainActivity", "Failed to open downloads folder: " + exception0.getMessage());
        }
    }

    public static final void a(Ok ok0, String s, String s1, Zi zi0, cb cb0, int v) {
        cb0.W(0x9AC59E04);
        int v1 = (v & 6) == 0 ? (cb0.f(ok0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.f(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (cb0.f(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (cb0.h(zi0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !cb0.D()) {
            CM.b(zi0, c.e(gs.a, 1.0f), false, jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.5f), cb0, 0), null, null, null, CM.j(cb0, 2090383673, new yq(ok0, s, s1)), cb0, v1 >> 9 & 14 | 0x6000030);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new mq(ok0, s, s1, zi0, v);
        }
    }

    public static final void b(int v, cb cb0) {
        cb0.W(0x7C1BCF26);
        if(v != 0 || !cb0.D()) {
            gs gs0 = gs.a;
            js js0 = c.e(gs0, 1.0f);
            c5 c50 = new c5(8.0f);
            cb0.V(0xE32F0E82);
            Ur ur0 = ba.a(c50, cb0);
            cb0.V(-1323940314);
            int v1 = cb0.P;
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
            pl.L(cb0, Sa.e, ur0);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v1)) {
                C4.q(v1, cb0, v1, d20);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            cb0.V(-1587800194);
            for(int v2 = 0; v2 < 3; ++v2) {
                CM.c(c.e(gs0, 1.0f), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.1f), cb0, 0), null, null, Ka.V, cb0, 0x30006, 24);
            }
            cb0.r(false);
            pl.f(cb0, c.g(gs0, 16.0f));
            CM.c(a.i(c.e(gs0, 1.0f), 0.0f, 8.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).c, 0.1f), cb0, 0), null, null, Ka.W, cb0, 0x30006, 24);
            C4.s(cb0, false, true, false, false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new jq(v, 2);
        }
    }

    public static final void c(zM zM0, cb cb0, int v) {
        Ws ws13;
        boolean z11;
        gs gs2;
        Ws ws12;
        D2 d27;
        D2 d26;
        lb lb2;
        Ws ws11;
        Ws ws10;
        Ws ws9;
        Ws ws8;
        Ws ws7;
        h1 h14;
        Ws ws6;
        Ws ws5;
        Ws ws4;
        Ws ws3;
        Ws ws2;
        Ws ws1;
        lb lb1;
        Ws ws0;
        PJ pJ1;
        Map map0;
        gs gs1;
        D2 d25;
        qF qF1;
        D2 d24;
        h1 h13;
        h1 h12;
        D2 d23;
        cb0.W(0xC8BA2279);
        if((((v & 6) == 0 ? (cb0.h(zM0) ? 4 : 2) | v : v) & 3) != 2 || !cb0.D()) {
            Object object0 = Fr.a.getValue();
            gs gs0 = gs.a;
            js js0 = Wl.r(a.g(c.e(gs0, 1.0f), 16.0f), jA.a(8.0f));
            qF qF0 = R9.a;
            js js1 = a.g(androidx.compose.foundation.a.b(js0, ((Q9)cb0.k(qF0)).p, Fd.i), 16.0f);
            cb0.V(0xE32F0E82);
            h1 h10 = e5.c;
            Ur ur0 = ba.a(h10, cb0);
            cb0.V(-1323940314);
            int v1 = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca0 = Ik.K(js1);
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
            if(cb0.O || !Jk.j(cb0.L(), v1)) {
                C4.q(v1, cb0, v1, d22);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            cb0.V(0xA56021FD);
            Wv wv0 = cb0.L();
            h1 h11 = Xa.a;
            B1 b10 = B1.j0;
            if(wv0 == h11) {
                wv0 = ol.G("", b10);
                cb0.h0(wv0);
            }
            Wv wv1 = C4.i(cb0, false, 0xA560297D);
            if(wv1 == h11) {
                wv1 = ol.G("", b10);
                cb0.h0(wv1);
            }
            Wv wv2 = C4.i(cb0, false, 0xA560317D);
            if(wv2 == h11) {
                wv2 = ol.G("", b10);
                cb0.h0(wv2);
            }
            Wv wv3 = C4.i(cb0, false, -1520420547);
            if(wv3 == h11) {
                wv3 = ol.G("", b10);
                cb0.h0(wv3);
            }
            Wv wv4 = C4.i(cb0, false, -1520418080);
            if(wv4 == h11) {
                wv4 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv4);
            }
            Wv wv5 = C4.i(cb0, false, -1520416099);
            if(wv5 == h11) {
                wv5 = ol.G("", b10);
                cb0.h0(wv5);
            }
            Wv wv6 = C4.i(cb0, false, 0xA56051DD);
            if(wv6 == h11) {
                wv6 = ol.G("", b10);
                cb0.h0(wv6);
            }
            Wv wv7 = C4.i(cb0, false, 0xA560597D);
            if(wv7 == h11) {
                wv7 = ol.G("", b10);
                cb0.h0(wv7);
            }
            Wv wv8 = C4.i(cb0, false, -1520410179);
            if(wv8 == h11) {
                wv8 = ol.G("", b10);
                cb0.h0(wv8);
            }
            Wv wv9 = C4.i(cb0, false, -1520408291);
            if(wv9 == h11) {
                wv9 = ol.G("", b10);
                cb0.h0(wv9);
            }
            Wv wv10 = C4.i(cb0, false, 0xA560705D);
            if(wv10 == h11) {
                wv10 = ol.G("", b10);
                cb0.h0(wv10);
            }
            Wv wv11 = C4.i(cb0, false, -1520404547);
            if(wv11 == h11) {
                wv11 = ol.G("", b10);
                cb0.h0(wv11);
            }
            cb0.r(false);
            PJ pJ0 = PJ.a;
            cb0.V(0xA56093F7);
            boolean z = cb0.h(zM0);
            boolean z1 = cb0.h(((Map)object0));
            zq zq0 = cb0.L();
            if(z || z1 || zq0 == h11) {
                ws1 = wv0;
                ws2 = wv2;
                ws3 = wv3;
                ws4 = wv4;
                ws5 = wv10;
                ws6 = wv1;
                d23 = d21;
                h12 = h11;
                h13 = h10;
                d24 = d22;
                qF1 = qF0;
                d25 = d20;
                gs1 = gs0;
                map0 = (Map)object0;
                pJ1 = pJ0;
                ws0 = wv11;
                lb1 = lb0;
                zq zq1 = new zq(zM0, ((Map)object0), ws1, ws6, ws2, ws3, ws4, wv5, wv6, wv7, wv8, wv9, ws5, ws0, null);
                cb0.h0(zq1);
                zq0 = zq1;
            }
            else {
                d23 = d21;
                h12 = h11;
                h13 = h10;
                d24 = d22;
                qF1 = qF0;
                d25 = d20;
                gs1 = gs0;
                map0 = (Map)object0;
                pJ1 = pJ0;
                ws0 = wv11;
                lb1 = lb0;
                ws1 = wv0;
                ws2 = wv2;
                ws3 = wv3;
                ws4 = wv4;
                ws5 = wv10;
                ws6 = wv1;
            }
            cb0.r(false);
            qJ.f(cb0, zq0, pJ1);
            String s = (String)ws1.getValue();
            Vm vm0 = new Vm(3, 27);
            js js2 = a.i(c.e(gs1, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1520278965);
            boolean z2 = cb0.h(zM0);
            nq nq0 = cb0.L();
            if(z2) {
                h14 = h12;
            label_141:
                ws7 = ws1;
                nq0 = new nq(ws7, zM0, 0);
                cb0.h0(nq0);
            }
            else {
                h14 = h12;
                if(nq0 == h14) {
                    goto label_141;
                }
                else {
                    ws7 = ws1;
                }
            }
            cb0.r(false);
            kv.a(s, nq0, js2, false, false, null, Ka.o, null, null, null, null, null, Ka.p, false, null, vm0, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC30180, 0, 8220600);
            String s1 = (String)ws6.getValue();
            Vm vm1 = new Vm(3, 27);
            js js3 = a.i(c.e(gs1, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1520247886);
            boolean z3 = cb0.h(zM0);
            nq nq1 = cb0.L();
            if(z3 || nq1 == h14) {
                ws8 = ws6;
                nq1 = new nq(ws8, zM0, 1);
                cb0.h0(nq1);
            }
            else {
                ws8 = ws6;
            }
            cb0.r(false);
            kv.a(s1, nq1, js3, false, false, null, Ka.q, null, null, null, null, null, Ka.r, false, null, vm1, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC30180, 0, 8220600);
            String s2 = (String)ws2.getValue();
            Vm vm2 = new Vm(3, 27);
            js js4 = a.i(c.e(gs1, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1520223042);
            boolean z4 = cb0.h(zM0);
            nq nq2 = cb0.L();
            if(z4 || nq2 == h14) {
                ws9 = ws2;
                nq2 = new nq(ws9, zM0, 2);
                cb0.h0(nq2);
            }
            else {
                ws9 = ws2;
            }
            cb0.r(false);
            kv.a(s2, nq2, js4, false, false, null, Ka.s, null, null, null, null, null, Ka.t, false, null, vm2, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC30180, 0, 8220600);
            String s3 = (String)ws3.getValue();
            Vm vm3 = new Vm(3, 27);
            js js5 = a.i(c.e(gs1, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1520197702);
            boolean z5 = cb0.h(zM0);
            nq nq3 = cb0.L();
            if(z5 || nq3 == h14) {
                ws10 = ws3;
                nq3 = new nq(ws10, zM0, 3);
                cb0.h0(nq3);
            }
            else {
                ws10 = ws3;
            }
            cb0.r(false);
            kv.a(s3, nq3, js5, false, false, null, Ka.u, null, null, null, null, null, Ka.v, false, null, vm3, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC30180, 0, 8220600);
            js js6 = a.i(c.e(gs1, 1.0f), 0.0f, 8.0f, 1);
            cb0.V(-1520170508);
            boolean z6 = cb0.h(zM0);
            oq oq0 = cb0.L();
            if(z6 || oq0 == h14) {
                ws11 = ws4;
                oq0 = new oq(ws11, zM0, 0);
                cb0.h0(oq0);
            }
            else {
                ws11 = ws4;
            }
            cb0.r(false);
            js js7 = androidx.compose.foundation.a.e(js6, oq0);
            cb0.V(693286680);
            Ur ur1 = oA.a(e5.a, B1.H, cb0);
            cb0.V(-1323940314);
            int v2 = cb0.P;
            xw xw1 = cb0.n();
            Ca ca1 = Ik.K(js7);
            cb0.Y();
            if(cb0.O) {
                lb2 = lb1;
                cb0.m(lb2);
            }
            else {
                lb2 = lb1;
                cb0.k0();
            }
            pl.L(cb0, d25, ur1);
            pl.L(cb0, d23, xw1);
            if(!cb0.O && Jk.j(cb0.L(), v2)) {
                d26 = d24;
            }
            else {
                d26 = d24;
                C4.q(v2, cb0, v2, d26);
            }
            C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
            boolean z7 = ((Boolean)ws11.getValue()).booleanValue();
            cb0.V(0x644A0CE6);
            boolean z8 = cb0.h(zM0);
            nq nq4 = cb0.L();
            if(z8 || nq4 == h14) {
                nq4 = new nq(ws11, zM0, 4);
                cb0.h0(nq4);
            }
            cb0.r(false);
            Object object1 = cb0.k(qF1);
            long v3 = ((Q9)cb0.k(qF1)).A;
            W8.a(z7, nq4, null, false, CM.i(((Q9)object1).a, v3, cb0), null, cb0, 0);
            pl.f(cb0, c.o(gs1, 8.0f));
            cb0.V(0xE32F0E82);
            Ur ur2 = ba.a(h13, cb0);
            cb0.V(-1323940314);
            int v4 = cb0.P;
            xw xw2 = cb0.n();
            Ca ca2 = Ik.K(gs1);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb2);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, d25, ur2);
            pl.L(cb0, d23, xw2);
            if(!cb0.O && Jk.j(cb0.L(), v4)) {
                d27 = d26;
            }
            else {
                d27 = d26;
                C4.q(v4, cb0, v4, d27);
            }
            C4.p(0, ca2, new zD(cb0), cb0, 2058660585);
            yI yI0 = ((EJ)cb0.k(FJ.a)).k;
            kI.b("Force Disable Device Attestation", null, 0L, 0L, null, Vi.C, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 0x30006, 0, 0xFFDE);
            yI yI1 = ((EJ)cb0.k(FJ.a)).l;
            kI.b("Check to exclude device properties from attestation", null, M9.c(((Q9)cb0.k(qF1)).s, 0.7f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb0, 6, 0, 0xFFFA);
            C4.s(cb0, false, true, false, false);
            C4.s(cb0, false, true, false, false);
            androidx.compose.animation.a.b(!((Boolean)ws11.getValue()).booleanValue(), null, Ug.a(qJ.u0(300, 6, null), 14).a(Ug.b(qJ.u0(300, 6, null), 2)), Ug.d(qJ.u0(200, 6, null), 14).a(Ug.c(qJ.u0(200, 6, null), 2)), null, CM.j(cb0, 0x2E93096B, new Bq(zM0, wv5, wv8, wv9, wv7, wv6)), cb0, 1600518);
            String s4 = (String)ws5.getValue();
            boolean z9 = ((String)ws5.getValue()).length() != 0x40;
            js js8 = a.i(c.e(gs1, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1520022204);
            boolean z10 = cb0.h(zM0);
            nq nq5 = cb0.L();
            if(z10 || nq5 == h14) {
                ws12 = ws5;
                nq5 = new nq(ws12, zM0, 5);
                cb0.h0(nq5);
            }
            else {
                ws12 = ws5;
            }
            cb0.r(false);
            Ca ca3 = CM.j(cb0, 148408002, new Aq(ws12, 0));
            kv.a(s4, nq5, js8, false, false, null, Ka.C, null, null, null, null, null, ca3, z9, null, null, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC00180, 0, 0x7DCFB8);
            String s5 = (String)ws0.getValue();
            if(((String)ws0.getValue()).length() == 0x40) {
                gs2 = gs1;
                z11 = false;
            }
            else {
                gs2 = gs1;
                z11 = true;
            }
            js js9 = a.i(c.e(gs2, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(-1519994970);
            boolean z12 = cb0.h(zM0);
            nq nq6 = cb0.L();
            if(z12 || nq6 == h14) {
                ws13 = ws0;
                nq6 = new nq(ws13, zM0, 6);
                cb0.h0(nq6);
            }
            else {
                ws13 = ws0;
            }
            cb0.r(false);
            Ca ca4 = CM.j(cb0, 433543905, new Aq(ws13, 1));
            kv.a(s5, nq6, js9, false, false, null, Ka.D, null, null, null, null, null, ca4, z11, null, null, null, true, 0, 0, null, null, null, cb0, 0x180180, 0xC00180, 0, 0x7DCFB8);
            js js10 = a.j(c.e(gs2, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
            cb0.V(693286680);
            Ur ur3 = oA.a(e5.e, B1.G, cb0);
            cb0.V(-1323940314);
            int v5 = cb0.P;
            xw xw3 = cb0.n();
            Ca ca5 = Ik.K(js10);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb2);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, d25, ur3);
            pl.L(cb0, d23, xw3);
            if(cb0.O || !Jk.j(cb0.L(), v5)) {
                C4.q(v5, cb0, v5, d27);
            }
            C4.p(0, ca5, new zD(cb0), cb0, 2058660585);
            cb0.V(0x644D0623);
            boolean z13 = cb0.h(zM0);
            oq oq1 = cb0.L();
            if(z13 || oq1 == h14) {
                oq1 = new oq(ws12, zM0, 1);
                cb0.h0(oq1);
            }
            cb0.r(false);
            CM.a(oq1, a.j(pA.a(), 0.0f, 0.0f, 4.0f, 0.0f, 11), false, null, null, null, null, null, null, Ka.E, cb0, 0x30000000, 508);
            cb0.V(0x644D3983);
            boolean z14 = cb0.h(map0);
            boolean z15 = cb0.h(zM0);
            pq pq0 = cb0.L();
            if(z14 || z15 || pq0 == h14) {
                pq pq1 = new pq(map0, ws7, ws8, ws9, ws10, wv5, wv6, wv7, wv8, wv9, ws13, zM0);
                cb0.h0(pq1);
                pq0 = pq1;
            }
            cb0.r(false);
            CM.a(pq0, a.j(pA.a(), 4.0f, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, Ka.F, cb0, 0x30000000, 508);
            C4.s(cb0, false, true, false, false);
            C4.s(cb0, false, true, false, false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new kq(v, 2, zM0);
        }
    }

    public static final void d(zM zM0, String s, Object object0) {
        try {
            SharedPreferences.Editor sharedPreferences$Editor0 = zM0.b("attConf").edit();
            if(object0 instanceof Integer) {
                sharedPreferences$Editor0.putInt(s, ((Number)object0).intValue());
            }
            else if(object0 instanceof String) {
                sharedPreferences$Editor0.putString(s, ((String)object0));
            }
            else if(object0 instanceof Boolean) {
                sharedPreferences$Editor0.putBoolean(s, ((Boolean)object0).booleanValue());
            }
            sharedPreferences$Editor0.apply();
        }
        catch(Exception unused_ex) {
        }
    }

    public static final void e(zM zM0, int v, Zi zi0, cb cb0, int v1) {
        Integer integer1;
        cb0.W(0x5E974C11);
        int v2 = (v1 & 6) == 0 ? (cb0.h(zM0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (cb0.d(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (cb0.h(zi0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) == 0x92 && cb0.D()) {
            cb0.Q();
        }
        else if(zM0 != null) {
            cb0.V(0x7EDE5E8F);
            Wv wv0 = cb0.L();
            h1 h10 = Xa.a;
            B1 b10 = B1.j0;
            if(wv0 == h10) {
                wv0 = ol.G(null, b10);
                cb0.h0(wv0);
            }
            Wv wv1 = C4.i(cb0, false, 2128504892);
            if(wv1 == h10) {
                wv1 = ol.G(Boolean.TRUE, b10);
                cb0.h0(wv1);
            }
            Wv wv2 = C4.i(cb0, false, 0x7EDE7005);
            if(wv2 == h10) {
                wv2 = ol.G(null, b10);
                cb0.h0(wv2);
            }
            Wv wv3 = C4.i(cb0, false, 2128509085);
            if(wv3 == h10) {
                wv3 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv3);
            }
            cb0.r(false);
            Integer integer0 = v;
            cb0.V(0x7EDE9EC8);
            boolean z = cb0.h(zM0);
            Dq dq0 = cb0.L();
            if(z || dq0 == h10) {
                integer1 = integer0;
                Dq dq1 = new Dq(null, wv1, wv0, wv2, zM0);
                cb0.h0(dq1);
                dq0 = dq1;
            }
            else {
                integer1 = integer0;
            }
            cb0.r(false);
            qJ.g(zM0, integer1, dq0, cb0);
            CM.c(a.i(c.e(gs.a, 1.0f), 0.0f, 4.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.3f), cb0, 0), null, null, CM.j(cb0, 0xDB6EF918, new Fq(wv3, wv1, wv0, wv2, zi0)), cb0, 0x30006, 24);
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new lq(zM0, v, zi0, v1);
        }
    }

    public static final void f(int v, cb cb0) {
        cb0.W(-869536550);
        if(v != 0 || !cb0.D()) {
            CM.c(a.i(c.e(gs.a, 1.0f), 0.0f, 4.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.1f), cb0, 0), null, null, Ka.U, cb0, 0x30006, 24);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new jq(v, 0);
        }
    }

    public static final void g(l8 l80, String s, js js0, cb cb0, int v) {
        long v2;
        cb0.W(0x36AED89D);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? cb0.f(l80) : cb0.h(l80)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.f(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (cb0.f(js0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !cb0.D()) {
            cb0.V(2102675116);
            Wv wv0 = cb0.L();
            h1 h10 = Xa.a;
            if(wv0 == h10) {
                wv0 = ol.G(Boolean.FALSE, B1.j0);
                cb0.h0(wv0);
            }
            cb0.r(false);
            boolean z = l80.h || F9.M(G9.G(new String[]{"REVOKED", "SUSPENDED"}), (l80.p == null ? null : l80.p.a));
            boolean z1 = s.equals("Root CA");
            js js1 = c.e(js0, 1.0f);
            cb0.V(2102685088);
            qq qq0 = cb0.L();
            if(qq0 == h10) {
                qq0 = new qq(wv0, 0);
                cb0.h0(qq0);
            }
            cb0.r(false);
            js js2 = androidx.compose.foundation.a.e(js1, qq0);
            iA iA0 = jA.a(8.0f);
            a8 a80 = qJ.s(M9.g, cb0, 6);
            if(z) {
                cb0.V(2102695004);
                v2 = M9.c(((Q9)cb0.k(R9.a)).w, 0.5f);
            }
            else {
                cb0.V(2102697244);
                v2 = M9.c(((Q9)cb0.k(R9.a)).A, 0.3f);
            }
            cb0.r(false);
            CM.c(js2, iA0, a80, null, new H6(1.0f, new GE(v2)), CM.j(cb0, 650367595, new Gq(z, z1, l80, s)), cb0, 0x30000, 8);
            if(((Boolean)wv0.getValue()).booleanValue()) {
                cb0.V(0x7D55E041);
                qq qq1 = cb0.L();
                if(qq1 == h10) {
                    qq1 = new qq(wv0, 1);
                    cb0.h0(qq1);
                }
                cb0.r(false);
                Ca ca0 = CM.j(cb0, 0xC082EFEA, new Aq(wv0, 2));
                Ca ca1 = CM.j(cb0, 0xE04588AF, new Hq(0, l80));
                R1.b(qq1, ca0, null, null, null, Ka.Y, ca1, null, 0L, 0L, 0L, 0L, 0.0f, null, cb0, 0x1B0036, 0, 0x3F9C);
            }
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new rq(l80, s, js0, v);
        }
    }

    public static final void h(int v, cb cb0) {
        cb0.W(0xC4749862);
        if(v != 0 || !cb0.D()) {
            cb0.V(0xE32F0E82);
            gs gs0 = gs.a;
            Ur ur0 = ba.a(e5.c, cb0);
            cb0.V(-1323940314);
            int v1 = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca0 = Ik.K(gs0);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb0);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, Sa.e, ur0);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v1)) {
                C4.q(v1, cb0, v1, d20);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            pl.e(Wl.r(c.o(c.g(gs0, 20.0f), 180.0f), jA.a(4.0f)), 0L, 0L, cb0, 0);
            pl.f(cb0, c.g(gs0, 4.0f));
            pl.e(Wl.r(c.o(c.g(gs0, 14.0f), 120.0f), jA.a(4.0f)), 0L, 0L, cb0, 0);
            C4.s(cb0, false, true, false, false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new jq(v, 4);
        }
    }

    public static final void i(String s, String s1, cb cb0, int v) {
        cb0.W(0x64E9145A);
        int v1 = (v & 6) == 0 ? (cb0.f(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.f(s1) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !cb0.D()) {
            js js0 = a.i(c.e(gs.a, 1.0f), 0.0f, 4.0f, 1);
            cb0.V(693286680);
            Ur ur0 = oA.a(e5.f, B1.G, cb0);
            cb0.V(-1323940314);
            int v2 = cb0.P;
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
            pl.L(cb0, Sa.e, ur0);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v2)) {
                C4.q(v2, cb0, v2, d20);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            yI yI0 = ((EJ)cb0.k(FJ.a)).k;
            kI.b(s, null, ((Q9)cb0.k(R9.a)).s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, v1 & 14, 0, 0xFFFA);
            yI yI1 = ((EJ)cb0.k(FJ.a)).k;
            kI.b(s1, null, 0L, 0L, null, Vi.C, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb0, v1 >> 3 & 14 | 0x30000, 0, 0xFFDE);
            C4.s(cb0, false, true, false, false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new iq(v, 1, s, s1);
        }
    }

    public static final void j(Hr hr0, cb cb0, int v) {
        Ws ws14;
        Ws ws13;
        B1 b12;
        Ws ws12;
        dp dp0;
        int v4;
        Context context1;
        B1 b11;
        ND nD1;
        Ws ws11;
        Ob ob3;
        Ws ws10;
        Ws ws9;
        Ws ws8;
        h1 h11;
        Ws ws7;
        Ws ws6;
        UC uC1;
        cb0.W(-1834068954);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? cb0.f(hr0) : cb0.h(hr0)) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !cb0.D()) {
            cb0.S();
            if((v & 1) != 0 && !cb0.B()) {
                cb0.Q();
            }
            cb0.s();
            Ws ws0 = ol.j(hr0.e, cb0);
            Ws ws1 = ol.j(hr0.g, cb0);
            Ws ws2 = ol.j(hr0.i, cb0);
            Ws ws3 = ol.j(hr0.k, cb0);
            Ws ws4 = ol.j(hr0.m, cb0);
            Ws ws5 = ol.j(hr0.o, cb0);
            Context context0 = (Context)cb0.k(P2.b);
            cb0.V(0xA87C61C5);
            ND nD0 = cb0.L();
            h1 h10 = Xa.a;
            if(nD0 == h10) {
                nD0 = new ND();
                cb0.h0(nD0);
            }
            cb0.r(false);
            cb0.V(0x2E20B340);
            cb0.V(0xE2A708A4);
            ob ob0 = cb0.L();
            if(ob0 == h10) {
                ob ob1 = new ob(qJ.C(cb0));
                cb0.h0(ob1);
                ob0 = ob1;
            }
            cb0.r(false);
            Ob ob2 = ob0.z;
            Wv wv0 = C4.i(cb0, false, 0xA87C7863);
            B1 b10 = B1.j0;
            if(wv0 == h10) {
                wv0 = ol.G(0, b10);
                cb0.h0(wv0);
            }
            Wv wv1 = C4.i(cb0, false, 0xA87C8747);
            if(wv1 == h10) {
                wv1 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv1);
            }
            Wv wv2 = C4.i(cb0, false, 0xA87C9004);
            if(wv2 == h10) {
                wv2 = ol.G(0L, b10);
                cb0.h0(wv2);
            }
            Wv wv3 = C4.i(cb0, false, -1468229710);
            if(wv3 == h10) {
                wv3 = ol.G(Jg.z, b10);
                cb0.h0(wv3);
            }
            Wv wv4 = C4.i(cb0, false, 0xA87CA187);
            if(wv4 == h10) {
                wv4 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv4);
            }
            Wv wv5 = C4.i(cb0, false, 0xA87CA987);
            if(wv5 == h10) {
                wv5 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv5);
            }
            Wv wv6 = C4.i(cb0, false, -1468220601);
            if(wv6 == h10) {
                wv6 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv6);
            }
            Wv wv7 = C4.i(cb0, false, 0xA87CC364);
            if(wv7 == h10) {
                wv7 = ol.G("", b10);
                cb0.h0(wv7);
            }
            Wv wv8 = C4.i(cb0, false, -1468216604);
            if(wv8 == h10) {
                wv8 = ol.G("", b10);
                cb0.h0(wv8);
            }
            Wv wv9 = C4.i(cb0, false, 0xA87CD267);
            if(wv9 == h10) {
                wv9 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv9);
            }
            Wv wv10 = C4.i(cb0, false, 0xA87CD994);
            if(wv10 == h10) {
                wv10 = ol.G(new nJ("", "", ""), b10);
                cb0.h0(wv10);
            }
            Wv wv11 = C4.i(cb0, false, -1468209305);
            if(wv11 == h10) {
                wv11 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv11);
            }
            Wv wv12 = C4.i(cb0, false, 0xA87CEF43);
            if(wv12 == h10) {
                wv12 = ol.G(0, b10);
                cb0.h0(wv12);
            }
            if(C4.i(cb0, false, 0xA87CF5ED) == h10) {
                cb0.h0(ol.G(null, b10));
            }
            Wv wv13 = C4.i(cb0, false, 0xA87CFE47);
            if(wv13 == h10) {
                wv13 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv13);
            }
            Wv wv14 = C4.i(cb0, false, 0xA87D0DAC);
            if(wv14 == h10) {
                wv14 = ol.G(null, b10);
                cb0.h0(wv14);
            }
            Wv wv15 = C4.i(cb0, false, 0xA87D1B07);
            if(wv15 == h10) {
                wv15 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv15);
            }
            Wv wv16 = C4.i(cb0, false, 0xA87D294C);
            if(wv16 == h10) {
                wv16 = ol.G(null, b10);
                cb0.h0(wv16);
            }
            Wv wv17 = C4.i(cb0, false, 0xA87D3767);
            if(wv17 == h10) {
                wv17 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv17);
            }
            Wv wv18 = C4.i(cb0, false, 0xA87D4447);
            if(wv18 == h10) {
                wv18 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv18);
            }
            Wv wv19 = C4.i(cb0, false, 0xA87D5567);
            if(wv19 == h10) {
                wv19 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv19);
            }
            Wv wv20 = C4.i(cb0, false, 0xA87D6244);
            if(wv20 == h10) {
                wv20 = ol.G(-1, b10);
                cb0.h0(wv20);
            }
            Wv wv21 = C4.i(cb0, false, 0xA87D7747);
            if(wv21 == h10) {
                wv21 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv21);
            }
            we we0 = C4.i(cb0, false, 0xA87D8F2B);
            if(we0 == h10) {
                we0 = ol.n(new vq(wv21, wv19, wv6, wv1, wv9, wv13));
                cb0.h0(we0);
            }
            cb0.r(false);
            UC uC0 = (UC)ws1.getValue();
            cb0.V(-1468111500);
            boolean z = cb0.f(ws1);
            boolean z1 = cb0.h(context0);
            Iq iq0 = cb0.L();
            if(z || z1 || iq0 == h10) {
                ws8 = wv9;
                ws9 = wv7;
                ws10 = wv8;
                uC1 = uC0;
                b11 = b10;
                ob3 = ob2;
                ws11 = wv12;
                ws6 = wv13;
                ws7 = wv19;
                nD1 = nD0;
                h11 = h10;
                iq0 = new Iq(context0, ws1, wv19, wv20, null);
                cb0.h0(iq0);
            }
            else {
                uC1 = uC0;
                ws6 = wv13;
                ws7 = wv19;
                h11 = h10;
                ws8 = wv9;
                ws9 = wv7;
                ws10 = wv8;
                ob3 = ob2;
                ws11 = wv12;
                nD1 = nD0;
                b11 = b10;
            }
            cb0.r(false);
            qJ.f(cb0, iq0, uC1);
            Object object0 = cb0.k(P2.d);
            cb0.V(-1468080805);
            boolean z2 = cb0.h(context0);
            boolean z3 = cb0.h(((dp)object0));
            int v2 = v1 & 14 ^ 6;
            int v3 = (v2 <= 4 || !cb0.h(hr0)) && (v1 & 6) != 4 ? 0 : 1;
            wq wq0 = cb0.L();
            if((z2 | z3 | v3) != 0 || wq0 == h11) {
                context1 = context0;
                v4 = v2;
                dp0 = (dp)object0;
                ws12 = ws2;
                wq wq1 = new wq(((dp)object0), hr0, context1, wv17, wv14, wv18);
                cb0.h0(wq1);
                wq0 = wq1;
            }
            else {
                context1 = context0;
                v4 = v2;
                dp0 = (dp)object0;
                ws12 = ws2;
            }
            cb0.r(false);
            qJ.e(dp0, wq0, cb0);
            UC uC2 = (UC)ws1.getValue();
            cb0.V(0xA880BECF);
            boolean z4 = cb0.f(ws1);
            boolean z5 = cb0.f(ws0);
            boolean z6 = cb0.h(ob3);
            boolean z7 = cb0.h(context1);
            kr kr0 = cb0.L();
            if((z4 | z5 | z6 | z7) != 0 || kr0 == h11) {
                kr0 = new kr(ob3, ws1, ws0, wv5, context1, wv3, wv2, wv4, wv1, wv10, ws6, ws8, wv21, ws10, ws9, wv6, null);
                cb0.h0(kr0);
            }
            cb0.r(false);
            qJ.f(cb0, kr0, uC2);
            cb0.V(0xA8895EFC);
            if(((Boolean)wv6.getValue()).booleanValue()) {
                cb0.V(0xA8895E88);
                uq uq0 = cb0.L();
                if(uq0 == h11) {
                    uq0 = new uq(1);
                    cb0.h0(uq0);
                }
                cb0.r(false);
                R1.a(uq0, null, new De(4, false, false), CM.j(cb0, 0xE047D637, new cr(ws10, ws9, context1, 2)), cb0, 0xD86, 2);
            }
            cb0.r(false);
            cb0.V(0xA88AE02F);
            if(((Boolean)ws8.getValue()).booleanValue()) {
                nJ nJ0 = (nJ)wv10.getValue();
                String s = (String)nJ0.z;
                String s1 = (String)nJ0.A;
                String s2 = (String)nJ0.B;
                cb0.V(-1467302769);
                Wv wv22 = cb0.L();
                if(wv22 == h11) {
                    b12 = b11;
                    wv22 = ol.G(null, b12);
                    cb0.h0(wv22);
                }
                else {
                    b12 = b11;
                }
                Wv wv23 = C4.i(cb0, false, -1467300313);
                if(wv23 == h11) {
                    wv23 = ol.G(Boolean.FALSE, b12);
                    cb0.h0(wv23);
                }
                cb0.r(false);
                Boolean boolean0 = (Boolean)ws8.getValue();
                boolean0.getClass();
                cb0.V(0xA88ADA35);
                boolean z8 = cb0.h(ob3);
                boolean z9 = cb0.f(s2);
                or or0 = cb0.L();
                if(z8 || z9 || or0 == h11) {
                    or0 = new or(ob3, ws8, wv22, wv23, s2, null);
                    cb0.h0(or0);
                }
                cb0.r(false);
                qJ.f(cb0, or0, boolean0);
                De de0 = new De(4, !Fr.l(ws6), !((Boolean)ws6.getValue()).booleanValue());
                js js0 = c.e(gs.a, 0.95f);
                cb0.V(0xA88B605B);
                xq xq0 = cb0.L();
                if(xq0 == h11) {
                    ws13 = ws8;
                    ws14 = ws6;
                    xq0 = new xq(ws14, 0, ws13);
                    cb0.h0(xq0);
                }
                else {
                    ws13 = ws8;
                    ws14 = ws6;
                }
                cb0.r(false);
                R1.a(xq0, js0, de0, CM.j(cb0, -925073042, new ur(s, ws14, wv22, wv23, context1, s1, ob3, ws13, wv11, wv18, ws11, wv15, wv16, wv14, wv17, nD1, 1)), cb0, 0xC36, 0);
            }
            cb0.r(false);
            cb0.V(0xA890FC14);
            if(((Boolean)wv11.getValue()).booleanValue()) {
                cb0.V(0xA890FCE8);
                uq uq1 = cb0.L();
                if(uq1 == h11) {
                    uq1 = new uq(1);
                    cb0.h0(uq1);
                }
                cb0.r(false);
                R1.a(uq1, null, new De(4, false, false), CM.j(cb0, 0xF893B56F, new Aq(ws11, 4)), cb0, 0xD86, 2);
            }
            cb0.r(false);
            cb0.V(0xA89228BB);
            if(((Boolean)wv15.getValue()).booleanValue() && ((Uri)wv16.getValue()) != null) {
                cb0.V(-1466816056);
                uq uq2 = cb0.L();
                if(uq2 == h11) {
                    uq2 = new uq(1);
                    cb0.h0(uq2);
                }
                cb0.r(false);
                R1.a(uq2, null, new De(4, false, false), CM.j(cb0, 0x284AE970, new Kq(context1, wv16, wv14, wv17, 1)), cb0, 0xD86, 2);
            }
            cb0.r(false);
            cb0.V(-1466710520);
            if(((Boolean)ws7.getValue()).booleanValue()) {
                cb0.V(0xA893BEDF);
                uq uq3 = cb0.L();
                if(uq3 == h11) {
                    uq3 = new uq(1);
                    cb0.h0(uq3);
                }
                cb0.r(false);
                R1.a(uq3, null, new De(4, false, false), CM.j(cb0, 0x58021D71, new Lq(context1, ws7, 1)), cb0, 0xD86, 2);
            }
            cb0.r(false);
            Boolean boolean1 = (Boolean)ws12.getValue();
            boolean1.getClass();
            cb0.V(0xA895EFA1);
            boolean z10 = cb0.f(ws12);
            boolean z11 = v4 > 4 && cb0.h(hr0) || (v1 & 6) == 4;
            Mq mq0 = cb0.L();
            if(z10 || z11 || mq0 == h11) {
                mq0 = new Mq(hr0, ws12, null);
                cb0.h0(mq0);
            }
            cb0.r(false);
            qJ.f(cb0, mq0, boolean1);
            yB yB0 = cl.O(cb0);
            gB.b(null, null, null, CM.j(cb0, -1876535700, new Hq(1, nD1)), null, 0, 0L, 0L, null, CM.j(cb0, -1120789643, new dr(yB0, hr0, context1, ws1, ws0, ws5, ob3, we0, wv4, wv0, nD1, ws3, ws4, wv1, wv2, wv3)), cb0, 0x30000C00);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new kq(v, 3, hr0);
        }
    }

    public static final void k(Ws ws0, boolean z) {
        ws0.setValue(Boolean.valueOf(z));
    }

    public static final boolean l(Ws ws0) {
        return ((Boolean)ws0.getValue()).booleanValue();
    }

    public static final void m(String s, String s1, Drawable drawable0, boolean z, bj bj0, cb cb0, int v) {
        qF qF1;
        lb lb2;
        D2 d26;
        int v9;
        gs gs1;
        D2 d25;
        D2 d24;
        lb lb1;
        D2 d23;
        Bitmap bitmap0;
        cb0.W(-742770920);
        int v1 = (v & 6) == 0 ? (cb0.f(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.f(s1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (cb0.h(drawable0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (cb0.g(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (cb0.h(bj0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !cb0.D()) {
            gs gs0 = gs.a;
            js js0 = c.e(gs0, 1.0f);
            cb0.V(-1821054411);
            sq sq0 = cb0.L();
            h1 h10 = Xa.a;
            if((((0xE000 & v1) == 0x4000 ? 1 : 0) | ((v1 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || sq0 == h10) {
                sq0 = new sq(bj0, z);
                cb0.h0(sq0);
            }
            cb0.r(false);
            js js1 = a.h(androidx.compose.foundation.a.e(js0, sq0), 12.0f, 12.0f);
            cb0.V(693286680);
            Ur ur0 = oA.a(e5.a, B1.H, cb0);
            cb0.V(-1323940314);
            int v2 = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca0 = Ik.K(js1);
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
            if(cb0.O || !Jk.j(cb0.L(), v2)) {
                C4.q(v2, cb0, v2, d22);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            js js2 = Wl.r(c.l(gs0, 48.0f), jA.a(8.0f));
            qF qF0 = R9.a;
            js js3 = androidx.compose.foundation.a.b(js2, ((Q9)cb0.k(qF0)).p, Fd.i);
            o6 o60 = B1.E;
            cb0.V(0x2BB5B5D7);
            Ur ur1 = M6.c(o60, false, cb0);
            cb0.V(-1323940314);
            int v3 = cb0.P;
            xw xw1 = cb0.n();
            Ca ca1 = Ik.K(js3);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb0);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, d20, ur1);
            pl.L(cb0, d21, xw1);
            if(cb0.O || !Jk.j(cb0.L(), v3)) {
                C4.q(v3, cb0, v3, d22);
            }
            C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
            if(drawable0 == null) {
                d24 = d22;
                cb0.V(-1797930108);
                Ok ok0 = Jk.C();
                long v10 = M9.c(((Q9)cb0.k(qF0)).q, 0.6f);
                qF1 = qF0;
                d26 = d21;
                d25 = d20;
                gs1 = gs0;
                v9 = v1;
                lb2 = lb0;
                Fk.a(ok0, s1, c.l(gs0, 24.0f), v10, cb0, v1 & 0x70 | 0x180, 0);
                cb0.r(false);
            }
            else {
                cb0.V(0x94D093F7);
                cb0.V(0xDB829C68);
                boolean z1 = cb0.f(drawable0);
                n3 n30 = cb0.L();
                if(z1 || n30 == h10) {
                    if(drawable0 instanceof BitmapDrawable) {
                        if(((BitmapDrawable)drawable0).getBitmap() == null) {
                            throw new IllegalArgumentException("bitmap is null");
                        }
                        bitmap0 = 0x60 != ((BitmapDrawable)drawable0).getBitmap().getWidth() || 0x60 != ((BitmapDrawable)drawable0).getBitmap().getHeight() ? Bitmap.createScaledBitmap(((BitmapDrawable)drawable0).getBitmap(), 0x60, 0x60, true) : ((BitmapDrawable)drawable0).getBitmap();
                        d23 = d21;
                        lb1 = lb0;
                    }
                    else {
                        Rect rect0 = drawable0.getBounds();
                        int v4 = rect0.left;
                        int v5 = rect0.top;
                        int v6 = rect0.right;
                        int v7 = rect0.bottom;
                        d23 = d21;
                        Bitmap bitmap1 = Bitmap.createBitmap(0x60, 0x60, Bitmap.Config.ARGB_8888);
                        lb1 = lb0;
                        drawable0.setBounds(0, 0, 0x60, 0x60);
                        drawable0.draw(new Canvas(bitmap1));
                        drawable0.setBounds(v4, v5, v6, v7);
                        bitmap0 = bitmap1;
                    }
                    n30 = new n3(bitmap0);
                    cb0.h0(n30);
                }
                else {
                    d23 = d21;
                    lb1 = lb0;
                }
                cb0.r(false);
                FillElement fillElement0 = c.b;
                cb0.V(0xACC6C084);
                h1 h11 = Mb.a;
                cb0.V(0x44FAF204);
                boolean z2 = cb0.f(n30);
                q6 q60 = cb0.L();
                if(z2 || q60 == h10) {
                    long v8 = pl.a(n30.a.getWidth(), n30.a.getHeight());
                    q60 = new q6(n30, Il.b, v8);
                    q60.h = 1;
                    cb0.h0(q60);
                }
                cb0.r(false);
                d24 = d22;
                Lk.a(q60, s1, fillElement0, o60, h11, 1.0f, null, cb0, (v1 & 0x70 | 0x180) & 0x70 | 392);
                cb0.r(false);
                cb0.r(false);
                d25 = d20;
                gs1 = gs0;
                v9 = v1;
                d26 = d23;
                lb2 = lb1;
                qF1 = qF0;
            }
            C4.s(cb0, false, true, false, false);
            pl.f(cb0, c.o(gs1, 12.0f));
            js js4 = pA.a();
            cb0.V(0xE32F0E82);
            Ur ur2 = ba.a(e5.c, cb0);
            cb0.V(-1323940314);
            int v11 = cb0.P;
            xw xw2 = cb0.n();
            Ca ca2 = Ik.K(js4);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb2);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, d25, ur2);
            pl.L(cb0, d26, xw2);
            if(cb0.O || !Jk.j(cb0.L(), v11)) {
                C4.q(v11, cb0, v11, d24);
            }
            C4.p(0, ca2, new zD(cb0), cb0, 2058660585);
            yI yI0 = ((EJ)cb0.k(FJ.a)).k;
            kI.b(s1, null, 0L, 0L, null, Vi.C, null, 0L, null, null, 0L, 2, false, 1, 0, null, yI0, cb0, v9 >> 3 & 14 | 0x30000, 0xC30, 0xD7DE);
            yI yI1 = ((EJ)cb0.k(FJ.a)).l;
            kI.b(s, null, M9.c(((Q9)cb0.k(qF1)).s, 0.7f), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, yI1, cb0, v9 & 14, 0xC30, 0xD7FA);
            C4.s(cb0, false, true, false, false);
            pl.f(cb0, c.o(gs1, 8.0f));
            W8.a(z, bj0, null, false, CM.i(((Q9)cb0.k(qF1)).a, ((Q9)cb0.k(qF1)).A, cb0), null, cb0, v9 >> 9 & 0x7E);
            C4.s(cb0, false, true, false, false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new tq(s, s1, drawable0, z, bj0, v);
        }
    }

    public static final void n(zM zM0, Zi zi0, cb cb0, int v) {
        String s2;
        PJ pJ1;
        cb0.W(-1402345430);
        int v1 = (v & 6) == 0 ? (cb0.h(zM0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.h(zi0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !cb0.D()) {
            Object object0 = cb0.k(P2.b);
            if(zM0 != null) {
                cb0.V(0xCC4472FA);
                Wv wv0 = cb0.L();
                h1 h10 = Xa.a;
                Kg kg0 = Kg.z;
                B1 b10 = B1.j0;
                if(wv0 == h10) {
                    wv0 = ol.G(kg0, b10);
                    cb0.h0(wv0);
                }
                Wv wv1 = C4.i(cb0, false, 0xCC447DFA);
                if(wv1 == h10) {
                    wv1 = ol.G(kg0, b10);
                    cb0.h0(wv1);
                }
                Wv wv2 = C4.i(cb0, false, 0xCC4488EA);
                if(wv2 == h10) {
                    wv2 = ol.G(Jg.z, b10);
                    cb0.h0(wv2);
                }
                Wv wv3 = C4.i(cb0, false, -867920668);
                if(wv3 == h10) {
                    wv3 = ol.G("", b10);
                    cb0.h0(wv3);
                }
                Wv wv4 = C4.i(cb0, false, 0xCC449CA7);
                if(wv4 == h10) {
                    wv4 = ol.G("all", b10);
                    cb0.h0(wv4);
                }
                cb0.r(false);
                PJ pJ0 = PJ.a;
                cb0.V(0xCC44B992);
                boolean z = cb0.h(((Context)object0));
                boolean z1 = cb0.h(zM0);
                vr vr0 = cb0.L();
                if(z || z1 || vr0 == h10) {
                    pJ1 = pJ0;
                    vr vr1 = new vr(((Context)object0), zM0, wv0, wv1, wv2, null);
                    cb0.h0(vr1);
                    vr0 = vr1;
                }
                else {
                    pJ1 = pJ0;
                }
                cb0.r(false);
                qJ.f(cb0, vr0, pJ1);
                String s = (String)wv3.getValue();
                String s1 = (String)wv4.getValue();
                Map map0 = (Map)wv1.getValue();
                List list0 = (List)wv2.getValue();
                cb0.V(-867830077);
                boolean z2 = cb0.f(s);
                boolean z3 = cb0.f(s1);
                boolean z4 = cb0.f(map0);
                boolean z5 = cb0.f(list0);
                ArrayList arrayList0 = cb0.L();
                if((z2 | z3 | z4 | z5) != 0 || arrayList0 == h10) {
                    List list1 = (List)wv2.getValue();
                    arrayList0 = new ArrayList();
                    for(Object object1: list1) {
                        PackageInfo packageInfo0 = (PackageInfo)object1;
                        PackageManager packageManager0 = ((Context)object0).getPackageManager();
                        try {
                            s2 = packageManager0.getApplicationLabel(packageInfo0.applicationInfo).toString();
                        }
                        catch(Exception unused_ex) {
                            s2 = packageInfo0.packageName;
                        }
                        boolean z6 = true;
                        boolean z7 = ((String)wv3.getValue()).length() == 0 || uF.Z(s2, ((String)wv3.getValue()), true) || uF.Z(packageInfo0.packageName, ((String)wv3.getValue()), true);
                        String s3 = (String)wv4.getValue();
                        if(Jk.j(s3, "enabled")) {
                            z6 = Jk.j(((Map)wv1.getValue()).get(packageInfo0.packageName), Boolean.TRUE);
                        }
                        else if(Jk.j(s3, "disabled")) {
                            z6 = Jk.j(((Map)wv1.getValue()).get(packageInfo0.packageName), Boolean.FALSE);
                        }
                        if(z7 && z6) {
                            arrayList0.add(object1);
                        }
                    }
                    cb0.h0(arrayList0);
                }
                cb0.r(false);
                R1.a(zi0, c.c(c.e(gs.a, 1.0f)), new De(true, true, 1, false, true), CM.j(cb0, 0xF51D7B5, new Ar(arrayList0, ((Context)object0), zi0, wv3, wv4, wv2, wv1, zM0, wv0, 1)), cb0, v1 >> 3 & 14 | 0xDB0, 0);
            }
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new iq(v, 0, zM0, zi0);
        }
    }

    public static final void o(boolean z, Ca ca0, cb cb0, int v) {
        cb0.W(0xE27A6D);
        int v1 = (v & 6) == 0 ? (cb0.g(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.h(ca0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !cb0.D()) {
            cb0.S();
            if((v & 1) != 0 && !cb0.B()) {
                cb0.Q();
            }
            cb0.s();
            qJ.h((z ? new Q9(0xFF9FC5FF00000000L, 0xFF00325800000000L, 0xFF00497D00000000L, 0xFFD1E4FF00000000L, 0xFF006DB300000000L, 0xFFBFC8DB00000000L, 0xFF29304100000000L, 0xFF3F475900000000L, 0xFFDBE2F900000000L, 0xFFD9BBE000000000L, 0xFF3C294600000000L, 0xFF533F5D00000000L, 0xFFF6D8FC00000000L, 0xFF12131600000000L, 0xFFE3E2E600000000L, 0xFF1C1B1F00000000L, 0xFFE6E1E500000000L, 0xFF44474F00000000L, 0xFFC4C6D000000000L, 0xFF9FC5FF00000000L, 0xFFE2E2E600000000L, 0xFF2F313300000000L, 0xFFFFB4AB00000000L, 0xFF69000500000000L, 0xFF93000A00000000L, 0xFFFFDAD600000000L, 0xFF8D919900000000L, 0xFF43474E00000000L, 0xFF00000000000000L, N9.a, N9.g, N9.b, N9.c, N9.d, N9.e, N9.f) : R9.e(0xFF006DB300000000L, 0xFFFFFFFF00000000L, 0xFFD1E4FF00000000L, 0xFF00213C00000000L, 0xFF82B1FF00000000L, 0xFF535F7000000000L, 0xFFFFFFFF00000000L, 0xFFD7E3F700000000L, 0xFF101C2B00000000L, 0xFF6B577800000000L, 0xFFFFFFFF00000000L, 0xFFF2DAFF00000000L, 0xFF25143100000000L, 0xFFFDFCFF00000000L, 0xFF1A1C1E00000000L, 0xFFFDFCFF00000000L, 0xFF1A1C1E00000000L, 0xFFDFE2EB00000000L, 0xFF43474E00000000L, 0xFF2F313300000000L, 0xFFF1F0F400000000L, 0xFFBA1A1A00000000L, 0xFFFFFFFF00000000L, 0xFFFFDAD600000000L, 0xFF41000200000000L, 0xFF73777F00000000L, 0xFFC3C7CF00000000L, 0xFF00000000000000L, 0xE0080000)), null, new EJ(), ca0, cb0, v1 << 6 & 0x1C00 | 0x180);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new gq(z, ca0, v);
        }
    }

    public static final void p(zM zM0, cb cb0, int v) {
        cb0.W(0xD6D0C09A);
        if((((v & 6) == 0 ? (cb0.h(zM0) ? 4 : 2) | v : v) & 3) == 2 && cb0.D()) {
            cb0.Q();
        }
        else if(zM0 != null) {
            CM.c(c.e(gs.a, 1.0f), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.6f), cb0, 0), null, null, CM.j(cb0, 0xCFB5F721, new Br(0, zM0)), cb0, 0x30006, 24);
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new kq(v, 1, zM0);
        }
    }

    public static final void q(int v, cb cb0) {
        cb0.W(0x6D992460);
        if(v != 0 || !cb0.D()) {
            CM.c(c.e(gs.a, 1.0f), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.1f), cb0, 0), null, null, Ka.S, cb0, 0x30006, 24);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new jq(v, 3);
        }
    }

    public static final void r(zM zM0, cb cb0, int v) {
        cb0.W(0x255283D6);
        if((((v & 6) == 0 ? (cb0.h(zM0) ? 4 : 2) | v : v) & 3) == 2 && cb0.D()) {
            cb0.Q();
        }
        else if(zM0 != null) {
            gs gs0 = gs.a;
            js js0 = c.e(gs0, 1.0f);
            cb0.V(0xE32F0E82);
            Ur ur0 = ba.a(e5.c, cb0);
            cb0.V(-1323940314);
            int v1 = cb0.P;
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
            pl.L(cb0, Sa.e, ur0);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v1)) {
                C4.q(v1, cb0, v1, d20);
            }
            C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
            cb0.V(0x9C8B4D42);
            Wv wv0 = cb0.L();
            h1 h10 = Xa.a;
            B1 b10 = B1.j0;
            if(wv0 == h10) {
                wv0 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv0);
            }
            Wv wv1 = C4.i(cb0, false, -1668590046);
            if(wv1 == h10) {
                wv1 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv1);
            }
            Wv wv2 = C4.i(cb0, false, 0x9C8B5F02);
            if(wv2 == h10) {
                wv2 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv2);
            }
            Wv wv3 = C4.i(cb0, false, -1668582590);
            if(wv3 == h10) {
                wv3 = ol.G(Boolean.FALSE, b10);
                cb0.h0(wv3);
            }
            cb0.r(false);
            PJ pJ0 = PJ.a;
            cb0.V(0x9C8B860D);
            boolean z = cb0.h(zM0);
            Cr cr0 = cb0.L();
            if(z || cr0 == h10) {
                cr0 = new Cr(zM0, wv0, wv3, null);
                cb0.h0(cr0);
            }
            cb0.r(false);
            qJ.f(cb0, cr0, pJ0);
            Boolean boolean0 = (Boolean)wv0.getValue();
            boolean0.getClass();
            cb0.V(0x9C8BE652);
            Dr dr0 = cb0.L();
            if(dr0 == h10) {
                dr0 = new Dr(wv0, wv1, null);
                cb0.h0(dr0);
            }
            cb0.r(false);
            qJ.f(cb0, dr0, boolean0);
            CM.c(a.i(c.e(gs0, 1.0f), 0.0f, 4.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.3f), cb0, 0), null, null, CM.j(cb0, 0x757CFD79, new yr(zM0, wv0, wv1, wv2)), cb0, 0x30006, 24);
            CM.c(a.i(c.e(gs0, 1.0f), 0.0f, 4.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.3f), cb0, 0), null, null, CM.j(cb0, -1445795102, new Eq(zM0, wv3)), cb0, 0x30006, 24);
            C4.s(cb0, false, true, false, false);
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new kq(v, 0, zM0);
        }
    }

    public static final void s(int v, cb cb0) {
        cb0.W(0x81CECFA4);
        if(v != 0 || !cb0.D()) {
            CM.c(a.i(c.e(gs.a, 1.0f), 0.0f, 4.0f, 1), jA.a(12.0f), qJ.s(M9.c(((Q9)cb0.k(R9.a)).r, 0.1f), cb0, 0), null, null, Ka.T, cb0, 0x30006, 24);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new jq(v, 1);
        }
    }

    public static final void t(Context context0, Ws ws0, Ws ws1, Uri uri0) {
        if(Build.VERSION.SDK_INT >= 26 && !context0.getPackageManager().canRequestPackageInstalls()) {
            Objects.toString(uri0);
            ws0.setValue(uri0);
            ws1.setValue(Boolean.TRUE);
            Intent intent0 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent0.setData(Uri.parse("package:io.github.mhmrdd.libxposed.ps.passit"));
            intent0.setFlags(0x10000000);
            context0.startActivity(intent0);
            return;
        }
        Fr.z(context0, uri0);
    }

    public static final UC u(YE yE0) {
        return (UC)yE0.getValue();
    }

    public static final void v(Ws ws0) {
        ws0.setValue(Boolean.TRUE);
    }

    public static final boolean w(YE yE0) {
        return ((Boolean)yE0.getValue()).booleanValue();
    }

    public static final boolean x(Context context0, LinkedHashMap linkedHashMap0) {
        Signature[] arr_signature;
        try {
            int v = Build.VERSION.SDK_INT;
            PackageInfo packageInfo0 = v < 28 ? context0.getPackageManager().getPackageInfo("io.github.mhmrdd.libxposed.ps.passit", 0x40) : context0.getPackageManager().getPackageInfo("io.github.mhmrdd.libxposed.ps.passit", 0x8000000);
            if(v >= 28) {
                SigningInfo signingInfo0 = packageInfo0.signingInfo;
                if(signingInfo0 == null) {
                    arr_signature = null;
                }
                else if(signingInfo0.hasMultipleSigners()) {
                    arr_signature = signingInfo0.getApkContentsSigners();
                }
                else {
                    arr_signature = signingInfo0.getSigningCertificateHistory();
                }
            }
            else {
                arr_signature = packageInfo0.signatures;
            }
            if(arr_signature != null) {
                int v1 = 0;
                for(int v2 = 0; v1 < arr_signature.length; ++v2) {
                    Signature signature0 = arr_signature[v1];
                    String s = p5.h0(MessageDigest.getInstance("SHA-256").digest(signature0.toByteArray()), "", new n8(2));
                    String s1 = (String)linkedHashMap0.get(v2);
                    if(s1 != null && !(s == null ? false : s.equalsIgnoreCase(s1))) {
                        Log.e("MainActivity", "Certificate " + v2 + " fingerprint mismatch");
                        return false;
                    }
                    ++v1;
                }
                for(Object object0: linkedHashMap0.entrySet()) {
                    int v3 = ((Number)((Map.Entry)object0).getKey()).intValue();
                    String s2 = (String)((Map.Entry)object0).getValue();
                    if(v3 >= arr_signature.length) {
                        Log.e("MainActivity", "Missing certificate at index " + v3);
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
                return true;
            }
        }
        catch(Exception exception0) {
            Log.e("MainActivity", "Failed to verify certificates: " + exception0.getMessage());
        }
        return false;
    }

    public static final String y() {
        CharSequence charSequence0;
        Ll ll0 = new Ll(1, 0x20, 1);  // initializer: LJl;-><init>(III)V
        ArrayList arrayList0 = new ArrayList(H9.J(ll0));
        Iterator iterator0 = ll0.iterator();
        while(((Kl)iterator0).B) {
            ((Kl)iterator0).a();
            Ey.z.getClass();
            int v = Ey.A.c(0, 0x100);
            Lm.z(16);
            String s = Integer.toString(v, 16);
            if(2 <= s.length()) {
                charSequence0 = s.subSequence(0, s.length());
            }
            else {
                StringBuilder stringBuilder0 = new StringBuilder(2);
                int v1 = 2 - s.length();
                if(1 <= v1) {
                    for(int v2 = 1; true; ++v2) {
                        stringBuilder0.append('0');
                        if(v2 == v1) {
                            break;
                        }
                    }
                }
                stringBuilder0.append(s);
                charSequence0 = stringBuilder0;
            }
            arrayList0.add(charSequence0.toString());
        }
        return F9.T(arrayList0, "", null, null, null, 62);
    }

    public static final void z(Context context0, Uri uri0) {
        Intent intent2;
        try {
            Objects.toString(uri0);
            uri0.getScheme();
            uri0.getAuthority();
            if(Build.VERSION.SDK_INT >= 26 && !context0.getPackageManager().canRequestPackageInstalls()) {
                Log.w("MainActivity", "App doesn\'t have permission to install packages");
                Intent intent0 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                intent0.setData(Uri.parse("package:io.github.mhmrdd.libxposed.ps.passit"));
                intent0.setFlags(0x10000000);
                context0.startActivity(intent0);
                return;
            }
            if(!Jk.j(uri0.getScheme(), "content")) {
                Log.w("MainActivity", "Non-content URI received, opening downloads folder");
                Fr.A(context0);
                return;
            }
            Intent intent1 = new Intent("android.intent.action.VIEW");
            intent1.setDataAndType(uri0, "application/vnd.android.package-archive");
            intent1.setFlags(0x10000001);
            intent1.addFlags(0x4000000);
            try {
                context0.startActivity(intent1);
                return;
            }
            catch(ActivityNotFoundException unused_ex) {
            }
            Log.e("MainActivity", "Package installer not found, trying ACTION_INSTALL_PACKAGE");
            intent2 = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent2.setData(uri0);
            intent2.setFlags(0x10000001);
            intent2.addFlags(0x4000000);
            intent2.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
            intent2.putExtra("android.intent.extra.RETURN_RESULT", false);
        }
        catch(Exception exception0) {
            Log.e("MainActivity", "Failed to install APK: " + exception0.getMessage(), exception0);
            exception0.printStackTrace();
            Fr.A(context0);
            return;
        }
        try {
            context0.startActivity(intent2);
            return;
        }
        catch(Exception exception1) {
            try {
                Log.e("MainActivity", "All installation methods failed: " + exception1.getMessage());
                Fr.A(context0);
                return;
            }
            catch(Exception exception0) {
            }
        }
        Log.e("MainActivity", "Failed to install APK: " + exception0.getMessage(), exception0);
        exception0.printStackTrace();
        Fr.A(context0);
    }
}

