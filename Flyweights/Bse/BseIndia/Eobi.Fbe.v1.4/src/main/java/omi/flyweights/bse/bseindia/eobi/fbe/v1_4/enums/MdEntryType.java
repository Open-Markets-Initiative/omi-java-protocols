package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums;

/**
 * Type of market data entry.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdEntryType {

    /**
     * Trade
     */
    TRADE((short) 2),

    /**
     * Opening Price
     */
    OPENING_PRICE((short) 4),

    /**
     * Closing Price
     */
    CLOSING_PRICE((short) 5),

    /**
     * High Price
     */
    HIGH_PRICE((short) 7),

    /**
     * Low Price
     */
    LOW_PRICE((short) 8),

    /**
     * Previous Closing Price
     */
    PREVIOUS_CLOSING_PRICE((short) 101),

    /**
     * Opening Auction
     */
    OPENING_AUCTION((short) 200),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION((short) 201),

    /**
     * Circuit Breaker Auction
     */
    CIRCUIT_BREAKER_AUCTION((short) 202),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION((short) 203),

    /**
     * Upper Ckt Limit
     */
    UPPER_CKT_LIMIT((short) 204),

    /**
     * Lower Ckt Limit
     */
    LOWER_CKT_LIMIT((short) 205),

    /**
     * Gross Trade Amt
     */
    GROSS_TRADE_AMT((short) 206),

    /**
     * Upper Exec Limit
     */
    UPPER_EXEC_LIMIT((short) 208),

    /**
     * Lower Exec Limit
     */
    LOWER_EXEC_LIMIT((short) 209);

    private static final MdEntryType[] BY_WIRE = new MdEntryType[256];

    static {
        for (MdEntryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdEntryType(short wire) {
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
    public static MdEntryType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
