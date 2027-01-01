package omi.flyweights.siac.cqs.output.cta.v2_11_b.enums;

/**
 * Identifies the type of Quote message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteMessageType {

    /**
     * Auction Status
     */
    AUCTION_STATUS('A'),

    /**
     * Round Lot Long Quote
     */
    ROUND_LOT_LONG_QUOTE('K'),

    /**
     * Odd Lot Long Quote
     */
    ODD_LOT_LONG_QUOTE('M'),

    /**
     * Round Lot Short Quote
     */
    ROUND_LOT_SHORT_QUOTE('P'),

    /**
     * Odd Lot Short Quote
     */
    ODD_LOT_SHORT_QUOTE('R'),

    /**
     * Odd Lot Extended Quote
     */
    ODD_LOT_EXTENDED_QUOTE('T'),

    /**
     * Round Lot Finra Adf Quote
     */
    ROUND_LOT_FINRA_ADF_QUOTE('U'),

    /**
     * Long Quote
     */
    LONG_QUOTE('L'),

    /**
     * Short Quote
     */
    SHORT_QUOTE('Q'),

    /**
     * Special Long Quote
     */
    SPECIAL_LONG_QUOTE('S');

    private static final QuoteMessageType[] BY_WIRE = new QuoteMessageType[256];

    static {
        for (QuoteMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteMessageType(char wire) {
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
    public static QuoteMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
