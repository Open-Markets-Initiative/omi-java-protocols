package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Indicates whether the executed portion of a passive order during continuous trading session is visible or hidden.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfTrade {

    /**
     * Visible
     */
    VISIBLE((short) 0),

    /**
     * Hidden
     */
    HIDDEN((short) 1),

    /**
     * Not Specified For Aggressive Side Auction Trades And Rfq Trades
     */
    NOT_SPECIFIED_FOR_AGGRESSIVE_SIDE_AUCTION_TRADES_AND_RFQ_TRADES((short) 2);

    private static final TypeOfTrade[] BY_WIRE = new TypeOfTrade[256];

    static {
        for (TypeOfTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TypeOfTrade(short wire) {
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
    public static TypeOfTrade get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
