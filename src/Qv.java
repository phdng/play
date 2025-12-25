import java.util.Locale;

public final class Qv extends G {
    public final Lv a;
    public final up b;

    public Qv() {
        this.a = new Lv();  // initializer: LCt;-><init>()V
        this.b = new up();
    }

    @Override  // G
    public final void a(CharSequence charSequence0) {
        int v2;
        up up0 = this.b;
        StringBuilder stringBuilder0 = up0.b;
        if(stringBuilder0.length() != 0) {
            stringBuilder0.append('\n');
        }
        stringBuilder0.append(charSequence0);
        int v = 0;
    label_6:
        while(v < charSequence0.length()) {
            switch(C4.v(up0.a)) {
                case 0: {
                    int v1 = ol.N(charSequence0, v, charSequence0.length());
                    if(v1 >= charSequence0.length() || charSequence0.charAt(v1) != 91) {
                        v = -1;
                    }
                    else {
                        up0.a = 2;
                        up0.d = new StringBuilder();
                        v = v1 + 1;
                        if(v >= charSequence0.length()) {
                            up0.d.append('\n');
                        }
                    }
                    goto label_86;
                }
                case 1: {
                    v2 = Ik.R(charSequence0, v);
                    if(v2 != -1) {
                        up0.d.append(charSequence0, v, v2);
                        if(v2 >= charSequence0.length()) {
                            up0.d.append('\n');
                            v = v2;
                            goto label_86;
                        }
                        else if(charSequence0.charAt(v2) == 93 && v2 + 1 < charSequence0.length() && charSequence0.charAt(v2 + 1) == 58 && up0.d.length() <= 999) {
                            String s = Zg.c.matcher(up0.d.toString().trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                            if(!s.isEmpty()) {
                                up0.e = s;
                                up0.a = 3;
                                v = ol.N(charSequence0, v2 + 2, charSequence0.length());
                                goto label_86;
                            }
                        }
                    }
                    v = -1;
                    goto label_86;
                }
                case 2: {
                    int v3 = ol.N(charSequence0, v, charSequence0.length());
                    int v4 = Ik.Q(charSequence0, v3);
                    if(v4 != -1) {
                        up0.f = charSequence0.charAt(v3) == 60 ? charSequence0.subSequence(v3 + 1, v4 - 1).toString() : charSequence0.subSequence(v3, v4).toString();
                        v = ol.N(charSequence0, v4, charSequence0.length());
                        if(v >= charSequence0.length()) {
                            up0.i = true;
                            stringBuilder0.setLength(0);
                            up0.a = 4;
                            goto label_86;
                        }
                        else if(v != v4) {
                            up0.a = 4;
                            goto label_86;
                        }
                    }
                    v = -1;
                    goto label_86;
                }
                case 3: {
                    v = ol.N(charSequence0, v, charSequence0.length());
                    if(v >= charSequence0.length()) {
                        up0.a = 1;
                    }
                    else {
                        up0.g = '\u0000';
                        char c = charSequence0.charAt(v);
                        switch(c) {
                            case 34: 
                            case 39: {
                                up0.g = c;
                                break;
                            }
                            case 40: {
                                up0.g = ')';
                            }
                        }
                        if(up0.g == 0) {
                            up0.a();
                            up0.a = 1;
                        }
                        else {
                            up0.a = 5;
                            up0.h = new StringBuilder();
                            ++v;
                            if(v == charSequence0.length()) {
                                up0.h.append('\n');
                            }
                        }
                    }
                    goto label_86;
                }
                case 4: {
                    v2 = Ik.S(charSequence0, v, up0.g);
                    if(v2 == -1) {
                        v = -1;
                    }
                    else {
                        up0.h.append(charSequence0.subSequence(v, v2));
                        if(v2 >= charSequence0.length()) {
                            up0.h.append('\n');
                            v = v2;
                        }
                        else {
                            v = ol.N(charSequence0, v2 + 1, charSequence0.length());
                            if(v == charSequence0.length()) {
                                up0.i = true;
                                up0.a();
                                stringBuilder0.setLength(0);
                                up0.a = 1;
                            }
                        }
                    }
                label_86:
                    if(v == -1) {
                        up0.a = 6;
                        return;
                    }
                    if(false) {
                        break label_6;
                    }
                    continue;
                }
                case 5: {
                    break label_6;
                }
                default: {
                    goto label_86;
                }
            }
        }
    }

    @Override  // G
    public final void c() {
        if(this.b.b.length() == 0) {
            this.a.f();
        }
    }

    @Override  // G
    public final t6 d() {
        return this.a;
    }

    @Override  // G
    public final void f(tl tl0) {
        StringBuilder stringBuilder0 = this.b.b;
        if(stringBuilder0.length() > 0) {
            tl0.f(stringBuilder0.toString(), this.a);
        }
    }

    @Override  // G
    public final u6 g(cf cf0) {
        return cf0.h ? null : u6.a(cf0.b);
    }
}

