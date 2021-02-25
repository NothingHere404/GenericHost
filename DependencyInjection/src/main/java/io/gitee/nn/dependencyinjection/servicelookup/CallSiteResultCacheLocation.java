package io.gitee.nn.dependencyinjection.servicelookup;

enum CallSiteResultCacheLocation {
    Root(0),
    Scope(1),
    Dispose(2),
    None(3);

    private final int value;

    CallSiteResultCacheLocation(int value) {
        this.value = value;
    }

    public static CallSiteResultCacheLocation ValueOf(int value) {
        return switch (value) {
            case 0 -> Root;
            case 1 -> Scope;
            case 2 -> Dispose;
            default -> None;
        };
    }

    public int getValue() {
        return value;
    }
}
