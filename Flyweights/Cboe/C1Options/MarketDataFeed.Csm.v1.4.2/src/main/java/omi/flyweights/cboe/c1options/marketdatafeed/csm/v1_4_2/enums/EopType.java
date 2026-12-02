package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * Defines the EopType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EopType {

    /**
     * Undefined – not used.
     */
    UNDEFINED((short) 0),

    /**
     * Opening Price
     */
    OPENING_PRICE((short) 1),

    /**
     * Need More Sellers
     */
    NEED_MORE_SELLERS((short) 2),

    /**
     * Need More Buyers
     */
    NEED_MORE_BUYERS((short) 3),

    /**
     * No Opening Trades
     */
    NO_OPENING_TRADES((short) 4),

    /**
     * Multiple Opening Prices
     */
    MULTIPLE_OPENING_PRICES((short) 5),

    /**
     * Need Quote To Open
     */
    NEED_QUOTE_TO_OPEN((short) 6),

    /**
     * Price Not In Quote Range
     */
    PRICE_NOT_IN_QUOTE_RANGE((short) 7),

    /**
     * Need DPM Quote To Open
     */
    NEED_DPM_QUOTE_TO_OPEN((short) 8),

    /**
     * DPM Quote Invalid
     */
    DPM_QUOTE_INVALID((short) 9),

    /**
     * Price Not In BOTR Range
     */
    PRICE_NOT_IN_BOTR_RANGE((short) 10);

    private static final EopType[] BY_WIRE = new EopType[256];

    static {
        for (EopType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EopType(short wire) {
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
    public static EopType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
