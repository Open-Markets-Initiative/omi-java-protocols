package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * DiscretionPriceType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DiscretionPriceType {

    /**
     * limit (default)
     */
    LIMIT('L'),

    /**
     * market peg
     */
    MARKET_PEG('P'),

    /**
     * midpoint peg
     */
    MIDPOINT_PEG('M'),

    /**
     * primary peg
     */
    PRIMARY_PEG('R');

    private static final DiscretionPriceType[] BY_WIRE = new DiscretionPriceType[256];

    static {
        for (DiscretionPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DiscretionPriceType(char wire) {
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
    public static DiscretionPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
