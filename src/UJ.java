import java.io.Serializable;
import java.util.ArrayList;

public final class Uj extends G {
    public final int a;
    public final t6 b;
    public final Serializable c;

    public Uj() {
        this.a = 1;
        super();
        this.b = new dl();  // initializer: LCt;-><init>()V
        this.c = new ArrayList();
    }

    public Uj(String s, int v) {
        this.a = 0;
        super();
        Tj tj0 = new Tj();  // initializer: LCt;-><init>()V
        this.b = tj0;
        tj0.f = v;
        this.c = s;
    }

    @Override  // G
    public void a(CharSequence charSequence0) {
        if(this.a != 1) {
            return;
        }
        ((ArrayList)this.c).add(charSequence0);
    }

    @Override  // G
    public void c() {
        if(this.a != 1) {
            return;
        }
        ArrayList arrayList0 = (ArrayList)this.c;
        int v = arrayList0.size() - 1;
        while(true) {
            if(v < 0) {
                goto label_21;
            }
            CharSequence charSequence0 = (CharSequence)arrayList0.get(v);
            int v2 = charSequence0.length();
            int v3 = 0;
            while(true) {
                if(v3 < v2) {
                    int v4 = charSequence0.charAt(v3);
                    if(v4 != 0x20 && (v4 != 9 && v4 != 10 && v4 != 11 && v4 != 12 && v4 != 13)) {
                        break;
                    }
                    else {
                        ++v3;
                        continue;
                    }
                }
                v3 = -1;
                break;
            }
            if(v3 != -1) {
                break;
            }
            --v;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        goto label_22;
    label_21:
        stringBuilder0 = new StringBuilder();
    label_22:
        for(int v1 = 0; v1 < v + 1; ++v1) {
            stringBuilder0.append(((CharSequence)arrayList0.get(v1)));
            stringBuilder0.append('\n');
        }
        ((dl)this.b).f = stringBuilder0.toString();
    }

    @Override  // G
    public final t6 d() {
        return this.a != 0 ? ((dl)this.b) : ((Tj)this.b);
    }

    @Override  // G
    public void f(tl tl0) {
        if(this.a != 0) {
            return;
        }
        tl0.f(((String)this.c), ((Tj)this.b));
    }

    @Override  // G
    public final u6 g(cf cf0) {
        if(this.a != 0) {
            if(cf0.g >= 4) {
                return new u6(-1, cf0.c + 4, false);
            }
            return cf0.h ? u6.a(cf0.e) : null;
        }
        return null;
    }
}

