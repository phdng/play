import java.text.CharacterIterator;

public final class P8 implements CharacterIterator {
    public final int A;
    public int B;
    public final CharSequence z;

    public P8(CharSequence charSequence0, int v) {
        this.z = charSequence0;
        this.A = v;
        this.B = 0;
    }

    @Override
    public final Object clone() {
        try {
            return super.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            throw new InternalError();
        }
    }

    @Override
    public final char current() {
        return this.B == this.A ? '\uFFFF' : this.z.charAt(this.B);
    }

    @Override
    public final char first() {
        this.B = 0;
        return this.current();
    }

    @Override
    public final int getBeginIndex() {
        return 0;
    }

    @Override
    public final int getEndIndex() {
        return this.A;
    }

    @Override
    public final int getIndex() {
        return this.B;
    }

    @Override
    public final char last() {
        int v = this.A;
        if(v == 0) {
            this.B = 0;
            return '\uFFFF';
        }
        this.B = v - 1;
        return this.z.charAt(v - 1);
    }

    @Override
    public final char next() {
        int v = this.B + 1;
        this.B = v;
        int v1 = this.A;
        if(v >= v1) {
            this.B = v1;
            return '\uFFFF';
        }
        return this.z.charAt(v);
    }

    @Override
    public final char previous() {
        int v = this.B;
        if(v <= 0) {
            return '\uFFFF';
        }
        this.B = v - 1;
        return this.z.charAt(v - 1);
    }

    @Override
    public final char setIndex(int v) {
        if(v > this.A || v < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.B = v;
        return this.current();
    }
}

