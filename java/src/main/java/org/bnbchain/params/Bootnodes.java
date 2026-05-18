package org.bnbchain.params;

import java.util.List;

/** Java port of params/bootnodes.go (partial list for incremental migration). */
public final class Bootnodes {
    public static final List<String> MAINNET_BOOTNODES = List.of(
        "enode://433c8bfdf53a3e2268ccb1b829e47f629793291cbddf0c76ae626da802f90532251fc558e2e0d10d6725e759088439bf1cd4714716b03a259a35d4b2e4acfa7f@52.69.102.73:30311",
        "enode://571bee8fb902a625942f10a770ccf727ae2ba1bab2a2b64e121594a99c9437317f6166a395670a00b7d93647eacafe598b6bbcef15b40b6d1a10243865a3e80f@35.73.84.120:30311",
        "enode://fac42fb0ba082b7d1eebded216db42161163d42e4f52c9e47716946d64468a62da4ba0b1cac0df5e8bf1e5284861d757339751c33d51dfef318be5168803d0b5@18.203.152.54:30311"
    );

    public static final String DNS_PREFIX = "enrtree://AKA3AM6LPBYEUDMVNU3BSVQJ5AD45Y7YPOHJLEF6W26QOE4VTUDPE@";
    public static final String MAINNET_GENESIS_HASH = "0xd4e56740f876aef8c010b86a40d5f56745a118d0906a34e69aec8c0db1cb8fa3";

    private Bootnodes() {}

    public static String knownDNSNetwork(String genesisHashHex, String protocol) {
        if (MAINNET_GENESIS_HASH.equalsIgnoreCase(genesisHashHex)) {
            return DNS_PREFIX + protocol + ".mainnet.ethdisco.net";
        }
        return "";
    }
}
