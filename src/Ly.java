// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Ly extends Enum {
    public static final enum Ly A;
    public static final enum Ly B;
    public static final enum Ly C;
    public static final enum Ly D;
    public static final enum Ly E;
    public static final enum Ly z;

    static {
        Ly.z = new Ly("ShutDown", 0);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Ly.A = new Ly("ShuttingDown", 1);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Ly.B = new Ly("Inactive", 2);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Ly.C = new Ly("InactivePendingWork", 3);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Ly.D = new Ly("Idle", 4);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
        Ly.E = new Ly("PendingWork", 5);  // initializer: Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V
    }
}

