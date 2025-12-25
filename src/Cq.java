import android.os.ParcelFileDescriptor;
import java.io.FileReader;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class Cq extends XF implements dj {
    public int D;
    public final zM E;
    public final Ws F;
    public final Ws G;
    public final Ws H;

    public Cq(Pb pb0, Ws ws0, Ws ws1, Ws ws2, zM zM0) {
        this.E = zM0;
        this.F = ws0;
        this.G = ws1;
        this.H = ws2;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Cq(pb0, this.F, this.G, this.H, this.E);
    }

    @Override  // e6
    public final Object f(Object object0) {
        String s2;
        String s1;
        FileReader fileReader0;
        ParcelFileDescriptor parcelFileDescriptor0;
        String s;
        ArrayList arrayList0;
        Fc fc0 = Fc.z;
        Ws ws0 = this.H;
        Ws ws1 = this.G;
        boolean z = true;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                try {
                    try {
                        List list0 = G9.G(new String[]{"root.pem", "inter.pem", "leaf.pem"});
                        arrayList0 = new ArrayList();
                        Iterator iterator0 = list0.iterator();
                        while(true) {
                        label_10:
                            if(!iterator0.hasNext()) {
                                if(!arrayList0.isEmpty()) {
                                    List list1 = t8.f(arrayList0);
                                    this.D = 1;
                                    r8 r80 = new r8(list1, null);
                                    object0 = qJ.A0(Le.b, r80, this);
                                    if(object0 != fc0) {
                                        goto label_36;
                                    }
                                    return fc0;
                                }
                                ws1.setValue("No certificates found. Please reset certificate chain.");
                                goto label_100;
                            }
                            Object object1 = iterator0.next();
                            s = (String)object1;
                            break;
                        }
                    }
                    catch(Exception exception0) {
                        goto label_95;
                    }
                    try {
                        parcelFileDescriptor0 = this.E.c(s);
                        fileReader0 = new FileReader(parcelFileDescriptor0.getFileDescriptor());
                    }
                    catch(Exception unused_ex) {
                        goto label_10;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
                try {
                    s1 = cl.N(fileReader0);
                    goto label_29;
                }
                catch(Throwable throwable1) {
                    try {
                        try {
                            Pr.l(fileReader0, throwable1);
                            throw throwable1;
                        label_29:
                            Pr.l(fileReader0, null);
                            parcelFileDescriptor0.close();
                            X509Certificate x509Certificate0 = t8.e(s1);
                            if(x509Certificate0 == null) {
                                goto label_10;
                            }
                            arrayList0.add(x509Certificate0);
                        }
                        catch(Exception unused_ex) {
                        }
                        goto label_10;
                        try {
                        label_35:
                            Lk.M0(object0);
                        label_36:
                            boolean z1 = false;
                            List list2 = F9.N(((List)object0));
                            if(!list2.isEmpty()) {
                                for(Object object2: list2) {
                                    Gz gz0 = ((l8)object2).p;
                                    if(Jk.j((gz0 == null ? null : gz0.a), "REVOKED")) {
                                        z1 = true;
                                        break;
                                    }
                                }
                            }
                            boolean z2 = false;
                            List list3 = F9.N(((List)object0));
                            if(!list3.isEmpty()) {
                                for(Object object3: list3) {
                                    Gz gz1 = ((l8)object3).p;
                                    if(Jk.j((gz1 == null ? null : gz1.a), "SUSPENDED")) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            boolean z3 = false;
                            if(((List)object0) == null || !((List)object0).isEmpty()) {
                                for(Object object4: ((List)object0)) {
                                    if(((l8)object4).h) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            boolean z4 = false;
                            List list4 = F9.N(((List)object0));
                            if(!list4.isEmpty()) {
                                for(Object object5: list4) {
                                    Gz gz2 = ((l8)object5).p;
                                    if(Jk.j((gz2 == null ? null : gz2.a), "UNKNOWN")) {
                                        z4 = true;
                                        break;
                                    }
                                }
                            }
                            l8 l80 = (l8)F9.Q(((List)object0));
                            boolean z5 = l80 != null && l80.q;
                            if(z3 || z1 || z2) {
                                z = false;
                            }
                            Ws ws2 = this.F;
                            if(z1) {
                                s2 = "Certificate chain contains REVOKED certificate(s)";
                            }
                            else if(z2) {
                                s2 = "Certificate chain contains SUSPENDED certificate(s)";
                            }
                            else if(z3) {
                                s2 = "Certificate chain contains expired certificate(s)";
                            }
                            else if(z4) {
                                s2 = "Could not verify revocation status for some certificates";
                            }
                            else if(z && z5) {
                                s2 = "Certificate chain is valid with trusted Google root";
                            }
                            else {
                                s2 = z ? "Certificate chain is valid" : "Certificate chain validation failed";
                            }
                            ws2.setValue(new j8(((List)object0), z, s2, z5));
                            ws1.setValue(null);
                        }
                        catch(Exception exception0) {
                        label_95:
                            ws1.setValue("Failed to load certificates: " + exception0.getMessage());
                        }
                        goto label_100;
                    }
                    catch(Throwable throwable0) {
                        break;
                    }
                }
            }
            case 1: {
                goto label_35;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ws0.setValue(Boolean.FALSE);
        throw throwable0;
    label_100:
        ws0.setValue(Boolean.FALSE);
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Cq)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

