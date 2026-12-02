package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Market Qualifier value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketQualifier {

    /**
     * Opening Order
     */
    OPENING_ORDER('O'),

    /**
     * Implied Order
     */
    IMPLIED_ORDER('I'),

    /**
     * N/A
     */
    NA(' ');

    private static final MarketQualifier[] BY_WIRE = new MarketQualifier[256];

    static {
        for (MarketQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketQualifier(char wire) {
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
    public static MarketQualifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
