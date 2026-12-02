package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums;

/**
 * C = Market On Close
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeAttribute {

    /**
     * Bypass (intentional crosses only), Trade Message
     */
    BYPASS('B'),

    /**
     * Market On Close on the Order Execution Message; CXD Conditional on the Trade Message
     */
    MARKET_ON_CLOSE_OR_CXD_CONDITIONAL('C'),

    /**
     * M-ELO, Trade Message
     */
    M_ELO('L'),

    /**
     * CXD PureStream, Trade Message
     */
    CXD_PURE_STREAM('P');

    private static final TradeAttribute[] BY_WIRE = new TradeAttribute[256];

    static {
        for (TradeAttribute value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeAttribute(char wire) {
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
    public static TradeAttribute get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
