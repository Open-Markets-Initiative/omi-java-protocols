package omi.flyweights.asx.asxsecurities.trade.itch.v3_4.enums;

/**
 * Indicates if an order was executed in an auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OccurredAtCross {

    /**
     * order executed in an auction
     */
    YES('Y'),

    /**
     * order executed in continuous matching
     */
    NO('N');

    private static final OccurredAtCross[] BY_WIRE = new OccurredAtCross[256];

    static {
        for (OccurredAtCross value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OccurredAtCross(char wire) {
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
    public static OccurredAtCross get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
