public interface cL {
    default aL a(Ks ks0) {
        return this.b();
    }

    default aL b() {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }
}

