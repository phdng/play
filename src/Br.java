import android.os.Parcel;
import android.os.RemoteException;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;
import java.util.ArrayList;

public final class Br implements ej {
    public final Object A;
    public final int z;

    public Br(int v, Object object0) {
        this.z = v;
        this.A = object0;
        super();
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        ArrayList arrayList0;
        long v7;
        String s1;
        String s;
        int v3;
        switch(this.z) {
            case 0: {
                ca ca2 = (ca)object0;
                cb cb1 = (cb)object1;
                if((((Number)object2).intValue() & 17) == 16 && cb1.D()) {
                    cb1.Q();
                    return PJ.a;
                }
                gs gs1 = gs.a;
                js js1 = a.g(c.e(gs1, 1.0f), 16.0f);
                cb1.V(0xE32F0E82);
                Ur ur1 = ba.a(e5.c, cb1);
                cb1.V(-1323940314);
                int v1 = cb1.P;
                xw xw1 = cb1.n();
                Ta.i.getClass();
                lb lb1 = Sa.b;
                Ca ca3 = Ik.K(js1);
                cb1.Y();
                if(cb1.O) {
                    cb1.m(lb1);
                }
                else {
                    cb1.k0();
                }
                pl.L(cb1, Sa.e, ur1);
                pl.L(cb1, Sa.d, xw1);
                D2 d21 = Sa.f;
                if(cb1.O || !Jk.j(cb1.L(), v1)) {
                    C4.q(v1, cb1, v1, d21);
                }
                C4.p(0, ca3, new zD(cb1), cb1, 2058660585);
                yI yI1 = ((EJ)cb1.k(FJ.a)).h;
                kI.b("Service Information", a.j(gs1, 0.0f, 0.0f, 0.0f, 12.0f, 7), 0L, 0L, null, Vi.D, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb1, 0x30036, 0, 0xFFDC);
                ((zM)this.A).getClass();
                yk yk0 = ((zM)this.A).a;
                try {
                    ((wk)yk0).getClass();
                    Parcel parcel0 = Parcel.obtain();
                    Parcel parcel1 = Parcel.obtain();
                    try {
                        parcel0.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                        ((wk)yk0).a.transact(2, parcel0, parcel1, 0);
                        parcel1.readException();
                        v3 = parcel1.readInt();
                    }
                    finally {
                        parcel1.recycle();
                        parcel0.recycle();
                    }
                }
                catch(RemoteException remoteException0) {
                    throw new oa(remoteException0);
                }
                Fr.i("API Version", String.valueOf(v3), cb1, 6);
                try {
                    ((wk)yk0).getClass();
                    Parcel parcel2 = Parcel.obtain();
                    Parcel parcel3 = Parcel.obtain();
                    try {
                        parcel2.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                        ((wk)yk0).a.transact(3, parcel2, parcel3, 0);
                        parcel3.readException();
                        s = parcel3.readString();
                    }
                    finally {
                        parcel3.recycle();
                        parcel2.recycle();
                    }
                }
                catch(RemoteException remoteException1) {
                    throw new oa(remoteException1);
                }
                Fr.i("Framework", s, cb1, 6);
                StringBuilder stringBuilder0 = new StringBuilder();
                try {
                    ((wk)yk0).getClass();
                    Parcel parcel4 = Parcel.obtain();
                    Parcel parcel5 = Parcel.obtain();
                    try {
                        parcel4.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                        ((wk)yk0).a.transact(4, parcel4, parcel5, 0);
                        parcel5.readException();
                        s1 = parcel5.readString();
                    }
                    finally {
                        parcel5.recycle();
                        parcel4.recycle();
                    }
                }
                catch(RemoteException remoteException2) {
                    throw new oa(remoteException2);
                }
                stringBuilder0.append(s1);
                stringBuilder0.append(" (");
                try {
                    ((wk)yk0).getClass();
                    Parcel parcel6 = Parcel.obtain();
                    Parcel parcel7 = Parcel.obtain();
                    try {
                        parcel6.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                        ((wk)yk0).a.transact(5, parcel6, parcel7, 0);
                        parcel7.readException();
                        v7 = parcel7.readLong();
                    }
                    finally {
                        parcel7.recycle();
                        parcel6.recycle();
                    }
                }
                catch(RemoteException remoteException3) {
                    throw new oa(remoteException3);
                }
                stringBuilder0.append(v7);
                stringBuilder0.append(')');
                Fr.i("Framework Version", stringBuilder0.toString(), cb1, 6);
                try {
                    ((wk)yk0).getClass();
                    Parcel parcel8 = Parcel.obtain();
                    Parcel parcel9 = Parcel.obtain();
                    try {
                        parcel8.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                        ((wk)yk0).a.transact(11, parcel8, parcel9, 0);
                        parcel9.readException();
                        arrayList0 = parcel9.createStringArrayList();
                    }
                    finally {
                        parcel9.recycle();
                        parcel8.recycle();
                    }
                }
                catch(RemoteException remoteException4) {
                    throw new oa(remoteException4);
                }
                String s2 = F9.T(arrayList0, ", ", null, null, null, 62);
                if(s2.length() == 0) {
                    s2 = "None";
                }
                Fr.i("Scope", s2, cb1, 6);
                C4.s(cb1, false, true, false, false);
                return PJ.a;
            }
            case 1: {
                A4 a40 = (A4)object0;
                ((Number)object2).intValue();
                Fr.c(((zM)this.A), ((cb)object1), 0);
                return PJ.a;
            }
            default: {
                ca ca0 = (ca)object0;
                cb cb0 = (cb)object1;
                if((((Number)object2).intValue() & 17) == 16 && cb0.D()) {
                    cb0.Q();
                    return PJ.a;
                }
                gs gs0 = gs.a;
                js js0 = a.h(c.e(gs0, 1.0f), 12.0f, 8.0f);
                cb0.V(693286680);
                Ur ur0 = oA.a(e5.f, B1.H, cb0);
                cb0.V(-1323940314);
                int v = cb0.P;
                xw xw0 = cb0.n();
                Ta.i.getClass();
                lb lb0 = Sa.b;
                Ca ca1 = Ik.K(js0);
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
                if(cb0.O || !Jk.j(cb0.L(), v)) {
                    C4.q(v, cb0, v, d20);
                }
                C4.p(0, ca1, new zD(cb0), cb0, 2058660585);
                yI yI0 = ((EJ)cb0.k(FJ.a)).k;
                kI.b(((String)this.A), null, 0L, 0L, null, null, pG.c, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 0, 0, 0xFFBE);
                Fk.a(pl.z(), "Search", c.l(gs0, 16.0f), ((Q9)cb0.k(R9.a)).a, cb0, 0x1B0, 0);
                C4.s(cb0, false, true, false, false);
                return PJ.a;
            }
        }
    }
}

