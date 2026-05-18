package org.bnbchain.params;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Java port of {@code params/denomination.go} from the BNB Chain Go codebase.
 *
 * <p>These are the multipliers for native token denominations:
 * <ul>
 *   <li>Wei:   1</li>
 *   <li>GWei:  10^9</li>
 *   <li>Ether: 10^18</li>
 * </ul>
 */
public final class Denominations {

    public static final BigInteger WEI = BigInteger.ONE;
    public static final BigInteger GWEI = BigInteger.TEN.pow(9);
    public static final BigInteger ETHER = BigInteger.TEN.pow(18);

    private Denominations() {
        // Utility class
    }

    /** Converts a wei amount to gwei (decimal). */
    public static BigDecimal weiToGwei(BigInteger wei) {
        return new BigDecimal(wei).divide(new BigDecimal(GWEI));
    }

    /** Converts a wei amount to ether (decimal). */
    public static BigDecimal weiToEther(BigInteger wei) {
        return new BigDecimal(wei).divide(new BigDecimal(ETHER));
    }

    /** Converts a gwei amount to wei. */
    public static BigInteger gweiToWei(BigInteger gwei) {
        return gwei.multiply(GWEI);
    }

    /** Converts an ether amount to wei. */
    public static BigInteger etherToWei(BigInteger ether) {
        return ether.multiply(ETHER);
    }
}
