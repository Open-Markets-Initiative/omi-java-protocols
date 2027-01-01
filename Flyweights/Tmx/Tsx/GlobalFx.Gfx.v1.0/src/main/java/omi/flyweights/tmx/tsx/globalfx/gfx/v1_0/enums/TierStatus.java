package omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.enums;

/**
 * Whether a reference price is available at this size tier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TierStatus {

    /**
     * Valid reference price
     */
    VALID_REFERENCE_PRICE('R'),

    /**
     * Price not available at this size tier
     */
    PRICE_NOT_AVAILABLE('Z');

    private static final TierStatus[] BY_WIRE = new TierStatus[256];

    static {
        for (TierStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TierStatus(char wire) {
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
    public static TierStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
