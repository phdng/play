import java.util.Enumeration;
import java.util.Hashtable;

public final class J5 extends Wl {
    public final Hashtable m;
    public final Hashtable n;
    public static final r o;
    public static final r p;
    public static final r q;
    public static final r r;
    public static final r s;
    public static final r t;
    public static final r u;
    public static final Hashtable v;
    public static final Hashtable w;
    public static final J5 x;

    static {
        r r0 = C4.h("2.5.4.6");
        J5.o = r0;
        r r1 = C4.h("2.5.4.10");
        r r2 = C4.h("2.5.4.11");
        r r3 = C4.h("2.5.4.12");
        r r4 = C4.h("2.5.4.3");
        J5.p = C4.h("2.5.4.5");
        r r5 = C4.h("2.5.4.9");
        r r6 = C4.h("2.5.4.5");
        r r7 = C4.h("2.5.4.7");
        r r8 = C4.h("2.5.4.8");
        r r9 = C4.h("2.5.4.4");
        r r10 = C4.h("2.5.4.42");
        r r11 = C4.h("2.5.4.43");
        r r12 = C4.h("2.5.4.44");
        r r13 = C4.h("2.5.4.45");
        r r14 = C4.h("2.5.4.13");
        r r15 = C4.h("2.5.4.15");
        r r16 = C4.h("2.5.4.17");
        r r17 = C4.h("2.5.4.46");
        J5.q = r17;
        r r18 = C4.h("2.5.4.65");
        r r19 = C4.h("2.5.4.72");
        r r20 = C4.h("1.3.6.1.5.5.7.9.1");
        J5.r = r20;
        r r21 = C4.h("1.3.6.1.5.5.7.9.2");
        r r22 = C4.h("1.3.6.1.5.5.7.9.3");
        r r23 = C4.h("1.3.6.1.5.5.7.9.4");
        r r24 = C4.h("1.3.6.1.5.5.7.9.5");
        r r25 = C4.h("1.3.36.8.3.14");
        r r26 = C4.h("2.5.4.16");
        new r("2.5.4.54").v();
        J5.s = rM.a;
        J5.t = yv.u;
        r r27 = new r("0.9.2342.19200300.100.1.25");
        J5.u = r27;
        r r28 = new r("0.9.2342.19200300.100.1.1");
        Hashtable hashtable0 = new Hashtable();
        J5.v = hashtable0;
        Hashtable hashtable1 = new Hashtable();
        J5.w = hashtable1;
        hashtable0.put(r0, "C");
        hashtable0.put(r1, "O");
        hashtable0.put(r3, "T");
        hashtable0.put(r2, "OU");
        hashtable0.put(r4, "CN");
        hashtable0.put(r7, "L");
        hashtable0.put(r8, "ST");
        hashtable0.put(r6, "SERIALNUMBER");
        hashtable0.put(yv.u, "E");
        hashtable0.put(r27, "DC");
        hashtable0.put(r28, "UID");
        hashtable0.put(r5, "STREET");
        hashtable0.put(r9, "SURNAME");
        hashtable0.put(r10, "GIVENNAME");
        hashtable0.put(r11, "INITIALS");
        hashtable0.put(r12, "GENERATION");
        hashtable0.put(r14, "DESCRIPTION");
        hashtable0.put(r19, "ROLE");
        hashtable0.put(yv.x, "unstructuredAddress");
        hashtable0.put(yv.v, "unstructuredName");
        hashtable0.put(r13, "UniqueIdentifier");
        hashtable0.put(r17, "DN");
        hashtable0.put(r18, "Pseudonym");
        hashtable0.put(r26, "PostalAddress");
        hashtable0.put(r25, "NameAtBirth");
        hashtable0.put(r23, "CountryOfCitizenship");
        hashtable0.put(r24, "CountryOfResidence");
        hashtable0.put(r22, "Gender");
        hashtable0.put(r21, "PlaceOfBirth");
        hashtable0.put(r20, "DateOfBirth");
        hashtable0.put(r16, "PostalCode");
        hashtable0.put(r15, "BusinessCategory");
        hashtable0.put(rM.a, "TelephoneNumber");
        hashtable0.put(rM.b, "Name");
        hashtable0.put(rM.c, "organizationIdentifier");
        hashtable1.put("c", r0);
        hashtable1.put("o", r1);
        hashtable1.put("t", r3);
        hashtable1.put("ou", r2);
        hashtable1.put("cn", r4);
        hashtable1.put("l", r7);
        hashtable1.put("st", r8);
        hashtable1.put("sn", r9);
        hashtable1.put("serialnumber", r6);
        hashtable1.put("street", r5);
        hashtable1.put("emailaddress", yv.u);
        hashtable1.put("dc", r27);
        hashtable1.put("e", yv.u);
        hashtable1.put("uid", r28);
        hashtable1.put("surname", r9);
        hashtable1.put("givenname", r10);
        hashtable1.put("initials", r11);
        hashtable1.put("generation", r12);
        hashtable1.put("description", r14);
        hashtable1.put("role", r19);
        hashtable1.put("unstructuredaddress", yv.x);
        hashtable1.put("unstructuredname", yv.v);
        hashtable1.put("uniqueidentifier", r13);
        hashtable1.put("dn", r17);
        hashtable1.put("pseudonym", r18);
        hashtable1.put("postaladdress", r26);
        hashtable1.put("nameatbirth", r25);
        hashtable1.put("countryofcitizenship", r23);
        hashtable1.put("countryofresidence", r24);
        hashtable1.put("gender", r22);
        hashtable1.put("placeofbirth", r21);
        hashtable1.put("dateofbirth", r20);
        hashtable1.put("postalcode", r16);
        hashtable1.put("businesscategory", r15);
        hashtable1.put("telephonenumber", rM.a);
        hashtable1.put("name", rM.b);
        hashtable1.put("organizationidentifier", rM.c);
        J5.x = new J5();
    }

    public J5() {
        Hashtable hashtable0 = J5.v;
        Hashtable hashtable1 = new Hashtable();
        Enumeration enumeration0 = hashtable0.keys();
        while(enumeration0.hasMoreElements()) {
            Object object0 = enumeration0.nextElement();
            hashtable1.put(object0, hashtable0.get(object0));
        }
        this.n = hashtable1;
        Hashtable hashtable2 = J5.w;
        Hashtable hashtable3 = new Hashtable();
        Enumeration enumeration1 = hashtable2.keys();
        while(enumeration1.hasMoreElements()) {
            Object object1 = enumeration1.nextElement();
            hashtable3.put(object1, hashtable2.get(object1));
        }
        this.m = hashtable3;
    }

    public final r U(String s) {
        Hashtable hashtable0 = this.m;
        if(tF.e(s).startsWith("OID.")) {
            return new r(s.substring(4));
        }
        if(s.charAt(0) >= 0x30 && s.charAt(0) <= 57) {
            return new r(s);
        }
        r r0 = (r)hashtable0.get(tF.c(s));
        if(r0 == null) {
            throw new IllegalArgumentException("Unknown object id - " + s + " - passed to distinguished name");
        }
        return r0;
    }
}

