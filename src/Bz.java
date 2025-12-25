public abstract class Bz extends e6 {
    public Bz(Pb pb0) {
        super(pb0);
        if(pb0 != null && pb0.i() != Hg.z) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override  // Pb
    public final xc i() {
        return Hg.z;
    }
}

