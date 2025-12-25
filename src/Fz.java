public final class Fz implements se {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public long G;
    public long H;
    public float I;
    public float J;
    public float K;
    public float L;
    public long M;
    public cD N;
    public boolean O;
    public int P;
    public se Q;
    public int z;

    @Override  // se
    public final float a() {
        return this.Q.a();
    }

    public final void b(float f) {
        if(this.C != f) {
            this.z |= 4;
            this.C = f;
        }
    }

    public final void c(float f) {
        if(this.A != f) {
            this.z |= 1;
            this.A = f;
        }
    }

    public final void e(float f) {
        if(this.B != f) {
            this.z |= 2;
            this.B = f;
        }
    }

    public final void h(long v) {
        if(this.M != v) {
            this.z |= 0x1000;
            this.M = v;
        }
    }

    @Override  // se
    public final float p() {
        return this.Q.p();
    }
}

