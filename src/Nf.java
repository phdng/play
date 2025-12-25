public final class NF extends jD implements ZE {
    @Override  // ZE
    public final Object getValue() {
        synchronized(this) {
            return ((Number)Lm.n(this.G, this.H + ((long)(((int)(this.o() + ((long)this.J) - this.H)))) - 1L)).intValue();
        }
    }

    public final void w(int v) {
        synchronized(this) {
            this.q(((int)(((Number)Lm.n(this.G, this.H + ((long)(((int)(this.o() + ((long)this.J) - this.H)))) - 1L)).intValue() + v)));
        }
    }
}

