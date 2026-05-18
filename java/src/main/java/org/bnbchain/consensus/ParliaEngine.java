package org.bnbchain.consensus;

public class ParliaEngine {
    public boolean verifyBlockTimestamp(long blockTimestamp, long parentTimestamp) {
        return blockTimestamp > parentTimestamp;
    }
}
