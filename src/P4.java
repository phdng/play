import java.util.ArrayList;
import java.util.List;

public final class P4 implements Appendable {
    public final StringBuilder a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;

    public P4(R4 r40) {
        this.a = new StringBuilder(16);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        new ArrayList();
        this.b(r40);
    }

    public final void a(IE iE0, int v, int v1) {
        O4 o40 = new O4(v, v1, iE0);
        this.b.add(o40);
    }

    @Override
    public final Appendable append(char c) {
        this.a.append(c);
        return this;
    }

    @Override
    public final Appendable append(CharSequence charSequence0) {
        if(charSequence0 instanceof R4) {
            this.b(((R4)charSequence0));
            return this;
        }
        this.a.append(charSequence0);
        return this;
    }

    @Override
    public final Appendable append(CharSequence charSequence0, int v, int v1) {
        List list2;
        StringBuilder stringBuilder0 = this.a;
        if(charSequence0 instanceof R4) {
            int v2 = stringBuilder0.length();
            stringBuilder0.append(((R4)charSequence0).a, v, v1);
            List list0 = S4.b(((R4)charSequence0), v, v1);
            if(list0 != null) {
                int v4 = list0.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    Q4 q40 = (Q4)list0.get(v5);
                    this.a(((IE)q40.a), q40.b + v2, q40.c + v2);
                }
            }
            List list1 = null;
            String s = ((R4)charSequence0).a;
            if(v == v1) {
                list2 = null;
            }
            else {
                list2 = ((R4)charSequence0).c;
                if(list2 == null) {
                    list2 = null;
                }
                else if(v != 0 || v1 < s.length()) {
                    ArrayList arrayList0 = new ArrayList(list2.size());
                    int v6 = list2.size();
                    for(int v7 = 0; v7 < v6; ++v7) {
                        Object object0 = list2.get(v7);
                        if(S4.c(v, v1, ((Q4)object0).b, ((Q4)object0).c)) {
                            arrayList0.add(object0);
                        }
                    }
                    list2 = new ArrayList(arrayList0.size());
                    int v8 = arrayList0.size();
                    for(int v9 = 0; v9 < v8; ++v9) {
                        Q4 q41 = (Q4)arrayList0.get(v9);
                        ((ArrayList)list2).add(new Q4(Lk.m0(q41.b, v, v1) - v, Lk.m0(q41.c, v, v1) - v, q41.a));
                    }
                }
            }
            if(list2 != null) {
                int v10 = list2.size();
                for(int v11 = 0; v11 < v10; ++v11) {
                    Q4 q42 = (Q4)list2.get(v11);
                    O4 o40 = new O4(q42.b + v2, q42.c + v2, ((Rv)q42.a));
                    this.c.add(o40);
                }
            }
            if(v != v1) {
                List list3 = ((R4)charSequence0).d;
                if(list3 != null) {
                    if(v != 0 || v1 < s.length()) {
                        ArrayList arrayList1 = new ArrayList(list3.size());
                        int v12 = list3.size();
                        for(int v13 = 0; v13 < v12; ++v13) {
                            Object object1 = list3.get(v13);
                            if(S4.c(v, v1, ((Q4)object1).b, ((Q4)object1).c)) {
                                arrayList1.add(object1);
                            }
                        }
                        list3 = new ArrayList(arrayList1.size());
                        int v14 = arrayList1.size();
                        for(int v15 = 0; v15 < v14; ++v15) {
                            Q4 q43 = (Q4)arrayList1.get(v15);
                            int v16 = Lk.m0(q43.b, v, v1);
                            int v17 = Lk.m0(q43.c, v, v1);
                            ((ArrayList)list3).add(new Q4(q43.a, v16 - v, v17 - v, q43.d));
                        }
                    }
                    list1 = list3;
                }
            }
            if(list1 != null) {
                int v18 = list1.size();
                for(int v3 = 0; v3 < v18; ++v3) {
                    Q4 q44 = (Q4)list1.get(v3);
                    O4 o41 = new O4(q44.a, q44.b + v2, q44.c + v2, q44.d);
                    this.d.add(o41);
                }
                return this;
            }
        }
        else {
            stringBuilder0.append(charSequence0, v, v1);
        }
        return this;
    }

    public final void b(R4 r40) {
        int v = this.a.length();
        this.a.append(r40.a);
        List list0 = r40.b;
        if(list0 != null) {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Q4 q40 = (Q4)list0.get(v3);
                this.a(((IE)q40.a), q40.b + v, q40.c + v);
            }
        }
        List list1 = r40.c;
        if(list1 != null) {
            int v4 = list1.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                Q4 q41 = (Q4)list1.get(v5);
                O4 o40 = new O4(q41.b + v, q41.c + v, ((Rv)q41.a));
                this.c.add(o40);
            }
        }
        List list2 = r40.d;
        if(list2 != null) {
            int v6 = list2.size();
            for(int v1 = 0; v1 < v6; ++v1) {
                Q4 q42 = (Q4)list2.get(v1);
                O4 o41 = new O4(q42.a, q42.b + v, q42.c + v, q42.d);
                this.d.add(o41);
            }
        }
    }

    public final R4 c() {
        ArrayList arrayList2;
        StringBuilder stringBuilder0 = this.a;
        String s = stringBuilder0.toString();
        ArrayList arrayList0 = this.b;
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v = arrayList0.size();
        for(int v2 = 0; true; ++v2) {
            arrayList2 = null;
            if(v2 >= v) {
                break;
            }
            arrayList1.add(((O4)arrayList0.get(v2)).a(stringBuilder0.length()));
        }
        if(arrayList1.isEmpty()) {
            arrayList1 = null;
        }
        ArrayList arrayList3 = this.c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int v3 = arrayList3.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            arrayList4.add(((O4)arrayList3.get(v4)).a(stringBuilder0.length()));
        }
        if(arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int v5 = arrayList5.size();
        for(int v1 = 0; v1 < v5; ++v1) {
            arrayList6.add(((O4)arrayList5.get(v1)).a(stringBuilder0.length()));
        }
        if(!arrayList6.isEmpty()) {
            arrayList2 = arrayList6;
        }
        return new R4(s, arrayList1, arrayList4, arrayList2);
    }
}

