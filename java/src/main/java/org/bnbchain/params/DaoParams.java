package org.bnbchain.params;

import java.math.BigInteger;
import java.util.List;

/** Java port of params/dao.go using hex string representations for addresses/bytes. */
public final class DaoParams {
    public static final String DAO_FORK_BLOCK_EXTRA_HEX = "0x64616f2d686172642d666f726b";
    public static final BigInteger DAO_FORK_EXTRA_RANGE = BigInteger.TEN;
    public static final String DAO_REFUND_CONTRACT = "0xbf4ed7b27f1d666546e30d74d50d173d20bca754";

    private DaoParams() {}

    public static List<String> daoDrainList() {
        return List.of(
            "0xd4fe7bc31cedb7bfb8a345f31e668033056b2728",
            "0xb3fb0e5aba0e20e5c49d252dfd30e102b171a425",
            "0x2c19c7f9ae8b751e37aeb2d93a699722395ae18f",
            "0xecd135fa4f61a655311e86238c92adcd779555d2",
            "0x1975bd06d486162d5dc297798dfc41edd5d160a7",
            "0xa3acf3a1e16b1d7c315e23510fdd7847b48234f6",
            "0x319f70bab6845585f412ec7724b744fec6095c85",
            "0x06706dd3f2c9abf0a21ddcc6941d9b86f0596936",
            "0x5c8536898fbb74fc7445814902fd08422eac56d0",
            "0x6966ab0d485353095148a2155858910e0965b6f9"
        );
    }
}
