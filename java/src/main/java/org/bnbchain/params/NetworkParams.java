package org.bnbchain.params;

public final class NetworkParams {
    public static final long STABLE_STATE_THRESHOLD = 128L;
    public static final long MAX_BAL_SIZE = 1_048_576L;

    /** Mutable in Go (var), keep mutable for parity. */
    public static long fullImmutabilityThreshold = 600_000L;

    private NetworkParams() {}
}
