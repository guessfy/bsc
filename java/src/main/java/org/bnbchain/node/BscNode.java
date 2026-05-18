package org.bnbchain.node;

import org.bnbchain.params.ChainConfig;

public class BscNode {
    private final ChainConfig config;
    private boolean started;

    public BscNode(ChainConfig config) {
        this.config = config;
    }

    public void start() {
        started = true;
    }

    public void stop() {
        started = false;
    }

    public boolean isStarted() {
        return started;
    }

    public ChainConfig getConfig() {
        return config;
    }
}
