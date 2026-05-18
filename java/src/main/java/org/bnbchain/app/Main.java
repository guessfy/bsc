package org.bnbchain.app;

import org.bnbchain.consensus.ParliaEngine;
import org.bnbchain.core.BlockHeader;
import org.bnbchain.core.BlockValidator;
import org.bnbchain.node.BscNode;
import org.bnbchain.params.ChainConfigs;

public class Main {
    public static void main(String[] args) {
        BscNode node = new BscNode(ChainConfigs.BSC);
        node.start();

        BlockHeader p = new BlockHeader(100, 1_700_000_000L, "0x00", "0xabc");
        BlockHeader c = new BlockHeader(101, 1_700_000_003L, "0xabc", "0xdef");

        boolean ok = new BlockValidator(new ParliaEngine()).validate(p, c);
        System.out.println("nodeStarted=" + node.isStarted() + ", sampleBlockValid=" + ok);
    }
}
