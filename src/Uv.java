import android.os.Parcel;
import android.os.Parcelable;

public final class Uv extends iF implements Ws, YE, Parcelable, lE {
    public jE A;

    @Override  // hF
    public final jF a() {
        return this.A;
    }

    @Override  // lE
    public final nE b() {
        return B1.j0;
    }

    @Override  // hF
    public final void c(jF jF0) {
        this.A = (jE)jF0;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override  // hF
    public final jF e(jF jF0, jF jF1, jF jF2) {
        return ((jE)jF1).c == ((jE)jF2).c ? jF1 : null;
    }

    public final int g() {
        return ((jE)gE.s(this.A, this)).c;
    }

    @Override  // YE
    public Object getValue() {
        return this.g();
    }

    public final void h(int v) {
        ZD zD0;
        jE jE0 = (jE)gE.i(this.A);
        if(jE0.c != v) {
            jE jE1 = this.A;
            synchronized(gE.b) {
                zD0 = gE.j();
                ((jE)gE.n(jE1, this, zD0, jE0)).c = v;
            }
            gE.m(zD0, this);
        }
    }

    @Override  // Ws
    public void setValue(Object object0) {
        this.h(((Number)object0).intValue());
    }

    @Override
    public final String toString() {
        return "MutableIntState(value=" + ((jE)gE.i(this.A)).c + ")@" + this.hashCode();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.g());
    }
}

