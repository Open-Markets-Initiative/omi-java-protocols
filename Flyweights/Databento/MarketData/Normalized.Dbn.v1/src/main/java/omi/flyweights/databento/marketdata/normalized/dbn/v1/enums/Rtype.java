package omi.flyweights.databento.marketdata.normalized.dbn.v1.enums;

/**
 * The record type, which selects the record that follows the header
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Rtype {

    /**
     * Market By Price 0
     */
    MARKET_BY_PRICE_0((short) 0),

    /**
     * Market By Price 1
     */
    MARKET_BY_PRICE_1((short) 1),

    /**
     * Market By Price 10
     */
    MARKET_BY_PRICE_10((short) 10),

    /**
     * Ohlcv Deprecated
     */
    OHLCV_DEPRECATED((short) 17),

    /**
     * Status
     */
    STATUS((short) 18),

    /**
     * Instrument Definition
     */
    INSTRUMENT_DEFINITION((short) 19),

    /**
     * Imbalance
     */
    IMBALANCE((short) 20),

    /**
     * Error
     */
    ERROR((short) 21),

    /**
     * Symbol Mapping
     */
    SYMBOL_MAPPING((short) 22),

    /**
     * System
     */
    SYSTEM((short) 23),

    /**
     * Statistics
     */
    STATISTICS((short) 24),

    /**
     * Ohlcv 1 Second
     */
    OHLCV_1_SECOND((short) 32),

    /**
     * Ohlcv 1 Minute
     */
    OHLCV_1_MINUTE((short) 33),

    /**
     * Ohlcv 1 Hour
     */
    OHLCV_1_HOUR((short) 34),

    /**
     * Ohlcv 1 Day
     */
    OHLCV_1_DAY((short) 35),

    /**
     * Ohlcv End Of Day
     */
    OHLCV_END_OF_DAY((short) 36),

    /**
     * Market By Order
     */
    MARKET_BY_ORDER((short) 160),

    /**
     * Consolidated Market By Price 1
     */
    CONSOLIDATED_MARKET_BY_PRICE_1((short) 177),

    /**
     * Consolidated Bbo 1 Second
     */
    CONSOLIDATED_BBO_1_SECOND((short) 192),

    /**
     * Consolidated Bbo 1 Minute
     */
    CONSOLIDATED_BBO_1_MINUTE((short) 193),

    /**
     * Trade With Consolidated Bbo
     */
    TRADE_WITH_CONSOLIDATED_BBO((short) 194),

    /**
     * Bbo 1 Second
     */
    BBO_1_SECOND((short) 195),

    /**
     * Bbo 1 Minute
     */
    BBO_1_MINUTE((short) 196);

    private static final Rtype[] BY_WIRE = new Rtype[256];

    static {
        for (Rtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Rtype(short wire) {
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
    public static Rtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
