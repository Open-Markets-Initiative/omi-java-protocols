package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the MdEntryType values.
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
     * Trade Volume
     */
    TRADE_VOLUME((short) 66),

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
     * Ipo Auction
     */
    IPO_AUCTION((short) 204),

    /**
     * Retail Auction
     */
    RETAIL_AUCTION((short) 205),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
