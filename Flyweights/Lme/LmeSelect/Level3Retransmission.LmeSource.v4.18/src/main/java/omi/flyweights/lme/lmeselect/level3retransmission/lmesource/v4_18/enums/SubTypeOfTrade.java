package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Sub type of trade. The specification types this field UiInt8, a typo for Uint8; the stated length of one byte agrees.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubTypeOfTrade {

    /**
     * The Trade Resulted From An Explicit Order
     */
    THE_TRADE_RESULTED_FROM_AN_EXPLICIT_ORDER((short) 1),

    /**
     * The Trade Resulted From Uncrossing
     */
    THE_TRADE_RESULTED_FROM_UNCROSSING((short) 2),

    /**
     * The Trade Resulted From An Implied Order
     */
    THE_TRADE_RESULTED_FROM_AN_IMPLIED_ORDER((short) 7),

    /**
     * The Trade Resulted From Two Implied Orders Matching
     */
    THE_TRADE_RESULTED_FROM_TWO_IMPLIED_ORDERS_MATCHING((short) 8),

    /**
     * The Trade Resulted From An Off Book Cross Trade
     */
    THE_TRADE_RESULTED_FROM_AN_OFF_BOOK_CROSS_TRADE((short) 9);

    private static final SubTypeOfTrade[] BY_WIRE = new SubTypeOfTrade[256];

    static {
        for (SubTypeOfTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SubTypeOfTrade(short wire) {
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
    public static SubTypeOfTrade get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
