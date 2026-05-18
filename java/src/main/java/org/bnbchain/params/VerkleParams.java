package org.bnbchain.params;

public final class VerkleParams {
    public static long witnessBranchReadCost = 1900L;
    public static long witnessChunkReadCost = 200L;
    public static long witnessBranchWriteCost = 3000L;
    public static long witnessChunkWriteCost = 500L;
    public static long witnessChunkFillCost = 6200L;

    private VerkleParams() {}

    public static void clearVerkleWitnessCosts() {
        witnessBranchReadCost = 0L;
        witnessChunkReadCost = 0L;
        witnessBranchWriteCost = 0L;
        witnessChunkWriteCost = 0L;
        witnessChunkFillCost = 0L;
    }
}
