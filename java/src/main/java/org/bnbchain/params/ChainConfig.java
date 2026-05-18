package org.bnbchain.params;

import java.math.BigInteger;

/**
 * Incremental Java port of selected fields from params/config.go.
 * This class starts with BSC-relevant fork activation fields and can be expanded module-by-module.
 */
public final class ChainConfig {
    public final BigInteger chainId;

    public final Long shanghaiTime;
    public final Long keplerTime;
    public final Long feynmanTime;
    public final Long feynmanFixTime;
    public final Long cancunTime;
    public final Long haberTime;
    public final Long haberFixTime;
    public final Long bohrTime;
    public final Long pascalTime;
    public final Long pragueTime;
    public final Long lorentzTime;
    public final Long maxwellTime;
    public final Long fermiTime;
    public final Long osakaTime;
    public final Long mendelTime;

    public ChainConfig(
            BigInteger chainId,
            Long shanghaiTime,
            Long keplerTime,
            Long feynmanTime,
            Long feynmanFixTime,
            Long cancunTime,
            Long haberTime,
            Long haberFixTime,
            Long bohrTime,
            Long pascalTime,
            Long pragueTime,
            Long lorentzTime,
            Long maxwellTime,
            Long fermiTime,
            Long osakaTime,
            Long mendelTime) {
        this.chainId = chainId;
        this.shanghaiTime = shanghaiTime;
        this.keplerTime = keplerTime;
        this.feynmanTime = feynmanTime;
        this.feynmanFixTime = feynmanFixTime;
        this.cancunTime = cancunTime;
        this.haberTime = haberTime;
        this.haberFixTime = haberFixTime;
        this.bohrTime = bohrTime;
        this.pascalTime = pascalTime;
        this.pragueTime = pragueTime;
        this.lorentzTime = lorentzTime;
        this.maxwellTime = maxwellTime;
        this.fermiTime = fermiTime;
        this.osakaTime = osakaTime;
        this.mendelTime = mendelTime;
    }
}
