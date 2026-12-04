package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.enums;

/**
 * LULD Price Band Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldPriceBandIndicator {

    /**
     * Opening Update Us Market Hours
     */
    OPENING_UPDATE_US_MARKET_HOURS('A'),

    /**
     * Intra Day Update Us Market Hours
     */
    INTRA_DAY_UPDATE_US_MARKET_HOURS('B'),

    /**
     * Restated Value
     */
    RESTATED_VALUE('C'),

    /**
     * Suspended During Trading Halt Or Trading Pause
     */
    SUSPENDED_DURING_TRADING_HALT_OR_TRADING_PAUSE('D'),

    /**
     * Re Opening Update Us Market Hours
     */
    RE_OPENING_UPDATE_US_MARKET_HOURS('E'),

    /**
     * Outside Price Band Rule Hours
     */
    OUTSIDE_PRICE_BAND_RULE_HOURS('F'),

    /**
     * Extended Operational Hours Initial Update Value
     */
    EXTENDED_OPERATIONAL_HOURS_INITIAL_UPDATE_VALUE('G'),

    /**
     * Extended Operational Hours Zeroing Value
     */
    EXTENDED_OPERATIONAL_HOURS_ZEROING_VALUE('H'),

    /**
     * None Provided
     */
    NONE_PROVIDED(' ');

    private static final LuldPriceBandIndicator[] BY_WIRE = new LuldPriceBandIndicator[256];

    static {
        for (LuldPriceBandIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldPriceBandIndicator(char wire) {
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
    public static LuldPriceBandIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
