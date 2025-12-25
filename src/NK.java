import java.util.ArrayList;

public final class Nk {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final Mk j;
    public boolean k;

    public Nk(String s) {
        this.a = s;
        this.b = 24.0f;
        this.c = 24.0f;
        this.d = 24.0f;
        this.e = 24.0f;
        this.f = M9.h;
        this.g = 5;
        this.h = false;
        ArrayList arrayList0 = new ArrayList();
        this.i = arrayList0;
        ArrayList arrayList1 = new ArrayList();
        Mk mk0 = new Mk();  // initializer: Ljava/lang/Object;-><init>()V
        mk0.a = "";
        mk0.b = 0.0f;
        mk0.c = 0.0f;
        mk0.d = 0.0f;
        mk0.e = 1.0f;
        mk0.f = 1.0f;
        mk0.g = 0.0f;
        mk0.h = 0.0f;
        mk0.i = Jg.z;
        mk0.j = arrayList1;
        this.j = mk0;
        arrayList0.add(mk0);
    }

    public static void a(Nk nk0, ArrayList arrayList0, GE gE0) {
        if(nk0.k) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((Mk)nk0.i.get(nk0.i.size() - 1)).j.add(new nK("", arrayList0, 0, gE0, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final Ok b() {
        if(this.k) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while(true) {
            ArrayList arrayList0 = this.i;
            if(arrayList0.size() <= 1) {
                break;
            }
            if(this.k) {
                throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            Mk mk0 = (Mk)arrayList0.remove(arrayList0.size() - 1);
            ((Mk)arrayList0.get(arrayList0.size() - 1)).j.add(new jK(mk0.a, mk0.b, mk0.c, mk0.d, mk0.e, mk0.f, mk0.g, mk0.h, mk0.i, mk0.j));
        }
        jK jK0 = new jK(this.j.a, this.j.b, this.j.c, this.j.d, this.j.e, this.j.f, this.j.g, this.j.h, this.j.i, this.j.j);
        Ok ok0 = new Ok(this.a, this.b, this.c, this.d, this.e, jK0, this.f, this.g, this.h);
        this.k = true;
        return ok0;
    }
}

