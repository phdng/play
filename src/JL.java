import java.util.Iterator;

public class Jl implements Cm, Iterable {
    public final int A;
    public final int B;
    public final int z;

    public Jl(int v, int v1, int v2) {
        switch(v2) {
            case 0x80000000: {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            case 0: {
                throw new IllegalArgumentException("Step must be non-zero.");
            }
            default: {
                this.z = v;
                this.A = pl.x(v, v1, v2);
                this.B = v2;
            }
        }
    }

    // Deobfuscation rating: LOW(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Jl && (this.isEmpty() && ((Jl)object0).isEmpty() || this.z == ((Jl)object0).z && this.A == ((Jl)object0).A && this.B == ((Jl)object0).B);
    }

    // Deobfuscation rating: LOW(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : (this.z * 0x1F + this.A) * 0x1F + this.B;
    }

    public boolean isEmpty() {
        return this.B <= 0 ? this.z < this.A : this.z > this.A;
    }

    @Override
    public final Iterator iterator() {
        return new Kl(this.z, this.A, this.B);
    }

    @Override
    public String toString() {
        return this.B <= 0 ? this.z + " downTo " + this.A + " step " + -this.B : this.z + ".." + this.A + " step " + this.B;
    }
}

