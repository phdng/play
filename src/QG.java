// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Qg extends Enum {
    public static final enum Qg A;
    public static final enum Qg B;
    public static final enum Qg z;

    static {
        Qg.z = new Qg("PreEnter", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Qg.A = new Qg("Visible", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Qg.B = new Qg("PostExit", 2);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

