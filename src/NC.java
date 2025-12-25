import java.security.Permission;
import java.util.HashSet;

public final class Nc extends Permission {
    public final HashSet z;

    public Nc(String s) {
        super(s);
        HashSet hashSet0 = new HashSet();
        this.z = hashSet0;
        hashSet0.add(s);
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Nc && this.z.equals(((Nc)object0).z);
    }

    @Override
    public final String getActions() {
        return this.z.toString();
    }

    @Override
    public final int hashCode() {
        return this.z.hashCode();
    }

    @Override
    public final boolean implies(Permission permission0) {
        if(permission0 instanceof Nc) {
            return this.getName().equals(((Nc)permission0).getName()) ? true : this.z.containsAll(((Nc)permission0).z);
        }
        return false;
    }
}

