package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.enums;

/**
 * Public trade type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdType {

    /**
     * Automatch Normal Public Trade Type Space
     */
    AUTOMATCH_NORMAL_PUBLIC_TRADE_TYPE_SPACE((short) 0),

    /**
     * Late Trade Off Exchange Previous Day Public Trade Type P
     */
    LATE_TRADE_OFF_EXCHANGE_PREVIOUS_DAY_PUBLIC_TRADE_TYPE_P((short) 4),

    /**
     * Non Direct Off Exchange Trade Public Trade Type M
     */
    NON_DIRECT_OFF_EXCHANGE_TRADE_PUBLIC_TRADE_TYPE_M((short) 22),

    /**
     * Automatch Internalized Public Trade Type Y
     */
    AUTOMATCH_INTERNALIZED_PUBLIC_TRADE_TYPE_Y((short) 100),

    /**
     * Direct Off Exchange Trade Public Trade Type X
     */
    DIRECT_OFF_EXCHANGE_TRADE_PUBLIC_TRADE_TYPE_X((short) 101),

    /**
     * Odd Lot Trade Public Trade Type D
     */
    ODD_LOT_TRADE_PUBLIC_TRADE_TYPE_D((short) 102),

    /**
     * Auction Trade Public Trade Type U
     */
    AUCTION_TRADE_PUBLIC_TRADE_TYPE_U((short) 103),

    /**
     * Overseas Trade
     */
    OVERSEAS_TRADE((short) 104);

    private static final TrdType[] VALUES = values();

    private final short wire;

    TrdType(short wire) {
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
    public static TrdType get(short wire) {
        for (TrdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
