package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.enums;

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
     * Sent when market orders restriction starts during the preopen session.
     */
    PREOPEN_MARKET_ORDER_RESTRICTED_MESSAGE((short) 6664),

    /**
     * Sent when the preopen period ends.
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571),

    /**
     * Sent when the market is opened.
     */
    MARKET_OPEN_MESSAGE((short) 6511),

    /**
     * Sent when the normal market has closed for securities participating in the closing auction session.
     */
    CTS_CLOSE_FOR_CAS_MESSAGE((short) 6651),

    /**
     * Sent when the price band of securities is revised for the Closing Auction Session.
     */
    REVISED_PRICE_BAND_COMPLETED_MESSAGE((short) 6652),

    /**
     * Sent when the closing auction session has started.
     */
    CAS_START_MESSAGE((short) 6653),

    /**
     * Sent when market orders restriction starts during the closing auction session.
     */
    MARKET_ORDER_RESTRICTED_MESSAGE((short) 6654),

    /**
     * Sent when the closing auction session has ended.
     */
    CAS_END_MESSAGE((short) 6655),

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
     * Carries ticker and market index information
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 18703),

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
     * Carries Call Auction 2 market data during the preopen session
     */
    CALL_AUCTION_MARKET_BY_PRICE_MESSAGE((short) 7214),

    /**
     * Carries the market watch data for the Call Auction market
     */
    CALL_AUCTION_MARKET_WATCH_MESSAGE((short) 7215),

    /**
     * Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541),

    /**
     * Carries the multiple index broadcast
     */
    INDICES_MESSAGE((short) 7207),

    /**
     * BCAST_INDICATIVE_CTS_INDICES: carries the indicative CTS VWAP index, computed from the constituents' volume weighted average prices during the last 30 minutes of the Continuous Trading Session
     */
    INDICATIVE_CTS_INDICES_MESSAGE((short) 8207),

    /**
     * BCAST_INDICATIVE_CAS_INDICES: carries the indicative CAS index, computed from the Indicative Equilibrium Price of CAS enabled securities during the Closing Auction Session
     */
    INDICATIVE_CAS_INDICES_MESSAGE((short) 9207),

    /**
     * Carries the multiple index broadcast for India VIX
     */
    INDICES_VIX_MESSAGE((short) 7216),

    /**
     * Carries the index values of seventeen industry indices with their names
     */
    INDUSTRY_INDICES_MESSAGE((short) 7203),

    /**
     * Carries the buyback information running on that day, broadcast every hour from market open until market close
     */
    BUY_BACK_MESSAGE((short) 18708),

    /**
     * Carries order cancellation statistics during the Special Preopen Session order collection period
     */
    CALL_AUCTION_ORDER_CANCEL_UPDATE_MESSAGE((short) 7210),

    /**
     * Sent for CAS enabled securities at the conclusion of the continuous trading session and before the CAS session starts
     */
    CAS_REFERENCE_PRICE_MESSAGE((short) 7338),

    /**
     * Sent when any global operating parameter or the status of a market is changed
     */
    SYSTEM_INFORMATION_BROADCAST_MESSAGE((short) 7206);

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
