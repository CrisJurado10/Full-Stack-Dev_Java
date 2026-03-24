package com.formos.vendor.domain;

public enum Size {
    SMALL(200),
    MEDIUM(300),
    LARGE(400);

    private final int volumeMl;

    Size(int volumeMl) {
        this.volumeMl = volumeMl;
    }

    public int getVolumeMl() {
        return volumeMl;
    }
}
