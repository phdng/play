public final class Be extends RuntimeException {
    public final transient xc z;

    public Be(xc xc0) {
        this.z = xc0;
    }

    @Override
    public final Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override
    public final String getLocalizedMessage() {
        return this.z.toString();
    }
}

