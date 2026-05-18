package org.bnbchain.core;

import org.bnbchain.consensus.ParliaEngine;

public class BlockValidator {
    private final ParliaEngine engine;

    public BlockValidator(ParliaEngine engine) {
        this.engine = engine;
    }

    public boolean validate(BlockHeader parent, BlockHeader current) {
        if (current.number() != parent.number() + 1) {
            return false;
        }
        if (!current.parentHash().equals(parent.hash())) {
            return false;
        }
        return engine.verifyBlockTimestamp(current.timestamp(), parent.timestamp());
    }
}
