package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * File identifier requested.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DataType {

    /**
     * Market Display Data
     */
    MARKET_DISPLAY_DATA((short) 1),

    /**
     * Instruments Data
     */
    INSTRUMENTS_DATA((short) 2),

    /**
     * Contract Dates
     */
    CONTRACT_DATES((short) 3),

    /**
     * Strike Data
     */
    STRIKE_DATA((short) 4),

    /**
     * Member Data
     */
    MEMBER_DATA((short) 15),

    /**
     * Mtm Data
     */
    MTM_DATA((short) 16),

    /**
     * Holiday
     */
    HOLIDAY((short) 18),

    /**
     * Clearing Member Data
     */
    CLEARING_MEMBER_DATA((short) 65),

    /**
     * Exchange Announcements
     */
    EXCHANGE_ANNOUNCEMENTS((short) 89),

    /**
     * News
     */
    NEWS((short) 129),

    /**
     * Coupon Information
     */
    COUPON_INFORMATION((short) 131),

    /**
     * Trading Sessions
     */
    TRADING_SESSIONS((short) 136),

    /**
     * Indices
     */
    INDICES((short) 138),

    /**
     * Indices Data
     */
    INDICES_DATA((short) 139),

    /**
     * Instrument Types
     */
    INSTRUMENT_TYPES((short) 39),

    /**
     * Indices Price Data
     */
    INDICES_PRICE_DATA((short) 137),

    /**
     * Shares In Issue Data
     */
    SHARES_IN_ISSUE_DATA((short) 141),

    /**
     * Index Data
     */
    INDEX_DATA((short) 146),

    /**
     * Index Constituents Data
     */
    INDEX_CONSTITUENTS_DATA((short) 147);

    private static final DataType[] BY_WIRE = new DataType[256];

    static {
        for (DataType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DataType(short wire) {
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
    public static DataType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
