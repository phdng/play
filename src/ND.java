public abstract class Nd {
    public static final ie a;

    static {
        ie ie0;
        try {
            String s = null;
            s = System.getProperty("kotlinx.coroutines.main.delay");
        }
        catch(SecurityException unused_ex) {
        }
        if((s == null ? false : Boolean.parseBoolean(s))) {
            Pj pj0 = Gr.a;
            ie0 = pj0 instanceof ie ? pj0 : Md.H;
        }
        else {
            ie0 = Md.H;
        }
        Nd.a = ie0;
    }
}

