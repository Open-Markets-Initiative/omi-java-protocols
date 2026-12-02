package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums;

/**
 * Indicates whether the reference volatility was created in Delta or Strike space.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SurfaceDomain {

    /**
     * Strike
     */
    STRIKE('S'),

    /**
     * Delta
     */
    DELTA('D');

    private static final SurfaceDomain[] BY_WIRE = new SurfaceDomain[256];

    static {
        for (SurfaceDomain value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SurfaceDomain(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SurfaceDomain get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
