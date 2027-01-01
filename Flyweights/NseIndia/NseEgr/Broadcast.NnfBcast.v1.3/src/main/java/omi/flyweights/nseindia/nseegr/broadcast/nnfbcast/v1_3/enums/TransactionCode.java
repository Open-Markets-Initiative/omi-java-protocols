package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Carries a general message broadcast to the trading terminals
     */
    BROADCAST_JOURNAL_VCT_MESSAGE((short) 6501),

    /**
     * Sent whenever a parameter of any security is changed
     */
    SECURITY_MASTER_CHANGE_MESSAGE((short) 18720),

    /**
     * Sent whenever there is any participant change
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306),

    /**
     * Sent whenever the status of any security changes
     */
    SECURITY_STATUS_CHANGE_MESSAGE((short) 18130),

    /**
     * Sent whenever the status of any security changes during the preopen session
     */
    SECURITY_STATUS_CHANGE_PREOPEN_MESSAGE((short) 18707),

    /**
     * Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker
     */
    TURNOVER_EXCEEDED_MESSAGE((short) 9010),

    /**
     * Sent when a broker is reactivated after being deactivated
     */
    BROKER_REACTIVATED_MESSAGE((short) 9011),

    /**
     * Sent whenever there is any auction related activity, including a change in the auction market by order
     */
    AUCTION_INQUIRY_MESSAGE((short) 18700),

    /**
     * Sent when the status of an auction changes
     */
    AUCTION_STATUS_CHANGE_MESSAGE((short) 6581),

    /**
     * Sent when the market is preopened.
     */
    PREOPEN_SHUTDOWN_MESSAGE((short) 6531),

    /**
     * Sent when the preopen period ends.
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571),

    /**
     * Sent when the market is opened.
     */
    MARKET_OPEN_MESSAGE((short) 6511),

    /**
     * Sent when the market is closed.
     */
    MARKET_CLOSE_MESSAGE((short) 6521),

    /**
     * Sent when the closing session is opened.
     */
    CLOSING_START_MESSAGE((short) 6583),

    /**
     * Sent when the closing session is closed.
     */
    CLOSING_END_MESSAGE((short) 6584),

    /**
     * Carries a security level trading or market status change
     */
    SYMBOL_STATUS_CHANGE_ACTION_MESSAGE((short) 7764),

    /**
     * Carries the best buy orders and the best sell orders of a security
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200),

    /**
     * Carries the best buy and sell prices of a security without the order level detail
     */
    ONLY_MARKET_BY_PRICE_MESSAGE((short) 7208),

    /**
     * Carries the best buy and sell order, their quantities and the last trade price
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201),

    /**
     * Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
