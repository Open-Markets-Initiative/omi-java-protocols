package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.enums;

/**
 * indexPriceCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexPriceCode {

    /**
     * Only_Index
     */
    ONLY_INDEX((short) 0),

    /**
     * Index_and_Session_High
     */
    INDEX_AND_SESSION_HIGH((short) 1),

    /**
     * Index_and_Session_Low
     */
    INDEX_AND_SESSION_LOW((short) 2),

    /**
     * Index_and_Session_High_and_Low__typically_first_price_
     */
    INDEX_AND_SESSION_HIGH_AND_LOW_TYPICALLY_FIRST_PRICE((short) 3),

    /**
     * Only_Session_High
     */
    ONLY_SESSION_HIGH((short) 4),

    /**
     * Only_Session_Low
     */
    ONLY_SESSION_LOW((short) 5),

    /**
     * Previous_Day_Close
     */
    PREVIOUS_DAY_CLOSE((short) 6);

    private static final IndexPriceCode[] BY_WIRE = new IndexPriceCode[256];

    static {
        for (IndexPriceCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexPriceCode(short wire) {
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
    public static IndexPriceCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
