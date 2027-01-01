package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Which system assigned the Trade ID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIdIndicator {

    /**
     * OASIS Trade ID
     */
    OASIS_TRADE_ID('1'),

    /**
     * Other Venue Trade ID
     */
    OTHER_VENUE_TRADE_ID('2');

    private static final TradeIdIndicator[] BY_WIRE = new TradeIdIndicator[256];

    static {
        for (TradeIdIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeIdIndicator(char wire) {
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
    public static TradeIdIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
