// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Fc extends Enum {
    public static final enum Fc A;
    public static final enum Fc B;
    public static final enum Fc z;

    static {
        Fc.z = new Fc("COROUTINE_SUSPENDED", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Fc.A = new Fc("UNDECIDED", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Fc.B = new Fc("RESUMED", 2);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

