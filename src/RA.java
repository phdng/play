public final class Ra extends IllegalStateException {
    public final String z;

    public Ra(String s) {
        this.z = s;
    }

    @Override
    public final String getMessage() {
        return this.z;
    }
}

