package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the TradingSessionSubId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * Opening or opening auction
     */
    OPENING_AUCTION((short) 2),

    /**
     * Closing or closing auction
     */
    CLOSING_AUCTION((short) 4),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION((short) 6),

    /**
     * Any auction
     */
    ANY_AUCTION((short) 8),

    /**
     * Special auction
     */
    SPECIAL_AUCTION((short) 105),

    /**
     * Main Trading Hours
     */
    MAIN_TRADING_HOURS((short) 106),

    /**
     * Auction Volume Discovery Opening Auction
     */
    AVD_OPENING_AUCTION((short) 107),

    /**
     * Auction Volume Discovery Intraday Auction
     */
    AVD_INTRADAY_AUCTION((short) 108),

    /**
     * Auction Volume Discovery Closing Auction
     */
    AVD_CLOSING_AUCTION((short) 109),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
