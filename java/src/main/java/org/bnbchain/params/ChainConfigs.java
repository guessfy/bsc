package org.bnbchain.params;

import java.math.BigInteger;

/** Java port of selected predefined chain configs from params/config.go. */
public final class ChainConfigs {
    private ChainConfigs() {}

    /** BSCChainConfig (time-based fork subset). */
    public static final ChainConfig BSC = new ChainConfig(
            BigInteger.valueOf(56L),
            1705996800L,
            1705996800L,
            1713419340L,
            1713419340L,
            1718863500L,
            1718863500L,
            1727316120L,
            1727317200L,
            1742436600L,
            1742436600L,
            1745903100L,
            1751250600L,
            1768357800L,
            1777343400L,
            1777343400L);
}
