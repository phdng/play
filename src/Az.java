// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Az extends Enum {
    public static final enum Az A;
    public static final enum Az z;

    static {
        Az.z = new Az("Ltr", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Az.A = new Az("Rtl", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

