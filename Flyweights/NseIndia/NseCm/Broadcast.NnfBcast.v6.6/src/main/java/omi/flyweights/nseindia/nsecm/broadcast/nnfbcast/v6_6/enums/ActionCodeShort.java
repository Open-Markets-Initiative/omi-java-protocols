package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

/**
 * Action code indicating the status the security moved to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ActionCodeShort {

    /**
     * Security Preopened
     */
    SECURITY_PREOPENED((short) 6531),

    /**
     * Security Preopen Period Ended
     */
    SECURITY_PREOPEN_PERIOD_ENDED((short) 6571),

    /**
     * Security Opened
     */
    SECURITY_OPENED((short) 6511),

    /**
     * Security Closed
     */
    SECURITY_CLOSED((short) 6521),

    /**
     * Security Closing Session Opened
     */
    SECURITY_CLOSING_SESSION_OPENED((short) 6583),

    /**
     * Security Closing Session Closed
     */
    SECURITY_CLOSING_SESSION_CLOSED((short) 6584),

    /**
     * Normal Market Closed For Securities Participating In The Closing Auction Session
     */
    NORMAL_MARKET_CLOSED_FOR_SECURITIES_PARTICIPATING_IN_THE_CLOSING_AUCTION_SESSION((short) 6651),

    /**
     * Price Band Of Securities Revised For The Closing Auction Session
     */
    PRICE_BAND_OF_SECURITIES_REVISED_FOR_THE_CLOSING_AUCTION_SESSION((short) 6652),

    /**
     * Closing Auction Session Started
     */
    CLOSING_AUCTION_SESSION_STARTED((short) 6653),

    /**
     * Market Orders Restricted For The Closing Auction Session
     */
    MARKET_ORDERS_RESTRICTED_FOR_THE_CLOSING_AUCTION_SESSION((short) 6654),

    /**
     * Closing Auction Session Ended
     */
    CLOSING_AUCTION_SESSION_ENDED((short) 6655);

    private static final ActionCodeShort[] VALUES = values();

    private final short wire;

    ActionCodeShort(short wire) {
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
    public static ActionCodeShort get(short wire) {
        for (ActionCodeShort value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
