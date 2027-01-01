package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Sent as BCAST_JRNL_VCT_MSG for a general message to all traders
     */
    GENERAL_MESSAGE_BROADCAST_MESSAGE((short) 6501),

    /**
     * Sent as BCAST_SYSTEM_INFORMATION_OUT when global operating parameters or market status change
     */
    CHANGE_IN_SYSTEM_STATUS_PARAMETERS_MESSAGE((short) 7206),

    /**
     * Sent as BCAST_SECURITY_MSTR_CHG whenever a parameter of a security changes
     */
    CHANGE_IN_SECURITY_MASTER_MESSAGE((short) 7305),

    /**
     * Sent as BCAST_PART_MSTR_CHG whenever there is a participant change
     */
    CHANGE_PARTICIPANT_STATUS_MESSAGE((short) 7306),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG when the status of a security changes
     */
    CHANGE_OF_SECURITY_STATUS_MESSAGE((short) 7320),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG_PREOPEN
     */
    CHANGE_OF_SECURITY_STATUS_PREOPEN_MESSAGE((short) 7210),

    /**
     * Sent as BCAST_TURNOVER_EXCEEDED when a broker's turnover is about to exceed or has exceeded its limit
     */
    TURNOVER_LIMIT_EXCEEDED_MESSAGE((short) 9010),

    /**
     * Sent as BROADCAST_BROKER_ACTIVATED when a deactivated broker is reactivated
     */
    BROKER_REACTIVATED_MESSAGE((short) 9011),

    /**
     * Sent as BCAST_AUCTION_INQUIRY_OUT for any auction related activity in CM
     */
    AUCTION_ACTIVITY_MESSAGE((short) 6582),

    /**
     * Sent as BC_AUCTION_STATUS_CHANGE when the status of an auction in CM changes
     */
    CHANGE_OF_AUCTION_STATUS_MESSAGE((short) 6581),

    /**
     * Sent as BC_OPEN_MESSAGE when the market is opened
     */
    MARKET_OPEN_MESSAGE((short) 6511),

    /**
     * Sent as BC_CLOSE_MESSAGE when the market is closed
     */
    MARKET_CLOSE_MESSAGE((short) 6521),

    /**
     * Sent as BC_PREOPEN_SHUTDOWN_MSG when the market is preopened
     */
    PREOPEN_SHUTDOWN_MESSAGE((short) 6531),

    /**
     * Sent as BC_NORMAL_MKT_PREOPEN_ENDED when the preopen period ends
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571),

    /**
     * Sent as BCAST_TICKER_AND_MKT_INDEX with ticker and market index information
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202),

    /**
     * Sent as BCAST_MBO_MBP_UPDATE with the best buy and sell orders and prices
     */
    MARKET_BY_ORDER_MARKET_BY_PRICE_UPDATE_MESSAGE((short) 7200),

    /**
     * Sent as BCAST_ONLY_MBP with the best buy and sell prices
     */
    ONLY_MARKET_BY_PRICE_UPDATE_MESSAGE((short) 7208),

    /**
     * Sent as BCAST_MW_ROUND_ROBIN with the best buy and sell orders and the last trade
     */
    MARKET_WATCH_UPDATE_MESSAGE((short) 7201),

    /**
     * Sent as SECURITY_OPEN_PRICE with the open price of a security when the market opens
     */
    SECURITY_OPEN_MESSAGE((short) 6013),

    /**
     * Sent as BC_CIRCUIT_CHECK when the broadcast circuit has carried no data for nine seconds
     */
    BROADCAST_CIRCUIT_CHECK_MESSAGE((short) 6541),

    /**
     * Sent as BCAST_INDICES with the CM indices; SLBM itself broadcasts no index
     */
    MULTIPLE_INDEX_BROADCAST_MESSAGE((short) 7207),

    /**
     * Sent as BCAST_IND_INDICES with industry index values and names
     */
    BROADCAST_INDUSTRY_INDEX_MESSAGE((short) 7203),

    /**
     * Sent as BCAST_BUY_BACK every hour with the buy backs running that day; there is no buy back in SLBM
     */
    BROADCAST_BUY_BACK_INFORMATION_MESSAGE((short) 7211),

    /**
     * Sent as MARKET_STATS_REPORT_DATA for the security bhav copy: header, records and trailer
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833),

    /**
     * Sent as BCAST_CONTI_MSG at the start and the end of an outage of one or more streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294);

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
