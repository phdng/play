// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Mj extends Enum {
    public static final enum Mj A;
    public static final enum Mj B;
    public static final enum Mj z;

    static {
        Mj.z = new Mj("None", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Mj.A = new Mj("Selection", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Mj.B = new Mj("Cursor", 2);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

