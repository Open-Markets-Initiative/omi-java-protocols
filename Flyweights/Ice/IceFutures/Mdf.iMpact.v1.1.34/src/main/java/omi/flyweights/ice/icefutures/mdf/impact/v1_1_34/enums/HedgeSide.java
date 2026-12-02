package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Number of futures contracts per increment quantity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HedgeSide {

    /**
     * None
     */
    NONE(' '),

    /**
     * Bid
     */
    BID('1'),

    /**
     * Offer
     */
    OFFER('2');

    private static final HedgeSide[] BY_WIRE = new HedgeSide[256];

    static {
        for (HedgeSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HedgeSide(char wire) {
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
    public static HedgeSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
