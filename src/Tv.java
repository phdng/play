import android.os.Parcel;
import android.os.Parcelable;

public final class Tv extends iF implements Ws, YE, Parcelable, lE {
    public iE A;

    public Tv(float f) {
        this.A = new iE(f);
    }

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
        this.A = (iE)jF0;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    // Deobfuscation rating: LOW(20)
    @Override  // hF
    public final jF e(jF jF0, jF jF1, jF jF2) {
        return ((iE)jF1).c == ((iE)jF2).c ? jF1 : null;
    }

    public final float g() {
        return ((iE)gE.s(this.A, this)).c;
    }

    @Override  // YE
    public Object getValue() {
        return this.g();
    }

    public final void h(float f) {
        ZD zD0;
        iE iE0 = (iE)gE.i(this.A);
        if(iE0.c != f) {
            iE iE1 = this.A;
            synchronized(gE.b) {
                zD0 = gE.j();
                ((iE)gE.n(iE1, this, zD0, iE0)).c = f;
            }
            gE.m(zD0, this);
        }
    }

    @Override  // Ws
    public void setValue(Object object0) {
        this.h(((Number)object0).floatValue());
    }

    @Override
    public final String toString() {
        return "MutableFloatState(value=" + ((iE)gE.i(this.A)).c + ")@" + this.hashCode();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeFloat(this.g());
    }
}

