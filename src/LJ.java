// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Lj extends Enum {
    public static final enum Lj A;
    public static final enum Lj B;
    public static final enum Lj z;

    static {
        Lj.z = new Lj("TopLeft", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Lj.A = new Lj("TopRight", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Lj.B = new Lj("TopMiddle", 2);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

