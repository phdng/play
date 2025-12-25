public final class Ad {
    public long a;
    public float b;

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Ad)) {
            return false;
        }
        return this.a == ((Ad)object0).a ? Float.compare(this.b, ((Ad)object0).b) == 0 : false;
    }

    @Override
    public final int hashCode() {
        return Float.hashCode(this.b) + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DataPointAtTime(time=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", dataPoint=");
        return C4.l(stringBuilder0, this.b, ')');
    }
}

