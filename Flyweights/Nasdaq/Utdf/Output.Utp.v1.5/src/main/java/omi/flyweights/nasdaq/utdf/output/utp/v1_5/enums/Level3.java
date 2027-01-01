package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Extended Hours or Sold
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Level3 {

    /**
     * Form T
     */
    FORM_T('T'),

    /**
     * Sold Last
     */
    SOLD_LAST('L'),

    /**
     * Sold Out Of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z'),

    /**
     * Extended Trading Hours
     */
    EXTENDED_TRADING_HOURS('U'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' '),

    /**
     * Stopped Stock
     */
    STOPPED_STOCK('1'),

    /**
     * Acquisition
     */
    ACQUISITION('A'),

    /**
     * Bunched
     */
    BUNCHED('B'),

    /**
     * Distribution
     */
    DISTRIBUTION('D'),

    /**
     * Placeholder Future
     */
    PLACEHOLDER_FUTURE('E'),

    /**
     * Bunched Sold Trade
     */
    BUNCHED_SOLD_TRADE('G'),

    /**
     * Price Variation
     */
    PRICE_VARIATION('H'),

    /**
     * Odd Lot Trade
     */
    ODD_LOT_TRADE('I'),

    /**
     * Rule 155
     */
    RULE_155('K'),

    /**
     * Market Center Official Close Price
     */
    MARKET_CENTER_OFFICIAL_CLOSE_PRICE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Market Center Official Open Price
     */
    MARKET_CENTER_OFFICIAL_OPEN_PRICE('Q'),

    /**
     * Split Trade
     */
    SPLIT_TRADE('S'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V'),

    /**
     * Average Price Trade
     */
    AVERAGE_PRICE_TRADE('W'),

    /**
     * Cross Trade
     */
    CROSS_TRADE('X');

    private static final Level3[] BY_WIRE = new Level3[256];

    static {
        for (Level3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Level3(char wire) {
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
    public static Level3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
