package org.bnbchain.core;

public record BlockHeader(long number, long timestamp, String parentHash, String hash) {}
