package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Sent as BCAST_JRNL_VCT_MSG for a general message to all traders
     */
    GENERAL_MESSAGE_BROADCAST_MESSAGE((short) 6501, "Sent as BCAST_JRNL_VCT_MSG for a general message to all traders"),

    /**
     * Sent as BCAST_SYSTEM_INFORMATION_OUT when global operating parameters or market status change
     */
    CHANGE_IN_SYSTEM_STATUS_PARAMETERS_MESSAGE((short) 7206, "Sent as BCAST_SYSTEM_INFORMATION_OUT when global operating parameters or market status change"),

    /**
     * Sent as BCAST_SECURITY_MSTR_CHG whenever a parameter of a security changes
     */
    CHANGE_IN_SECURITY_MASTER_MESSAGE((short) 7305, "Sent as BCAST_SECURITY_MSTR_CHG whenever a parameter of a security changes"),

    /**
     * Sent as BCAST_PART_MSTR_CHG whenever there is a participant change
     */
    CHANGE_PARTICIPANT_STATUS_MESSAGE((short) 7306, "Sent as BCAST_PART_MSTR_CHG whenever there is a participant change"),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG when the status of a security changes
     */
    CHANGE_OF_SECURITY_STATUS_MESSAGE((short) 7320, "Sent as BCAST_SECURITY_STATUS_CHG when the status of a security changes"),

    /**
     * Sent as BCAST_SECURITY_STATUS_CHG_PREOPEN
     */
    CHANGE_OF_SECURITY_STATUS_PREOPEN_MESSAGE((short) 7210, "Sent as BCAST_SECURITY_STATUS_CHG_PREOPEN"),

    /**
     * Sent as BCAST_TURNOVER_EXCEEDED when a broker's turnover is about to exceed or has exceeded its limit
     */
    TURNOVER_LIMIT_EXCEEDED_MESSAGE((short) 9010, "Sent as BCAST_TURNOVER_EXCEEDED when a broker's turnover is about to exceed or has exceeded its limit"),

    /**
     * Sent as BROADCAST_BROKER_ACTIVATED when a deactivated broker is reactivated
     */
    BROKER_REACTIVATED_MESSAGE((short) 9011, "Sent as BROADCAST_BROKER_ACTIVATED when a deactivated broker is reactivated"),

    /**
     * Sent as BCAST_AUCTION_INQUIRY_OUT for any auction related activity in CM
     */
    AUCTION_ACTIVITY_MESSAGE((short) 6582, "Sent as BCAST_AUCTION_INQUIRY_OUT for any auction related activity in CM"),

    /**
     * Sent as BC_AUCTION_STATUS_CHANGE when the status of an auction in CM changes
     */
    CHANGE_OF_AUCTION_STATUS_MESSAGE((short) 6581, "Sent as BC_AUCTION_STATUS_CHANGE when the status of an auction in CM changes"),

    /**
     * Sent as BC_OPEN_MESSAGE when the market is opened
     */
    MARKET_OPEN_MESSAGE((short) 6511, "Sent as BC_OPEN_MESSAGE when the market is opened"),

    /**
     * Sent as BC_CLOSE_MESSAGE when the market is closed
     */
    MARKET_CLOSE_MESSAGE((short) 6521, "Sent as BC_CLOSE_MESSAGE when the market is closed"),

    /**
     * Sent as BC_PREOPEN_SHUTDOWN_MSG when the market is preopened
     */
    PREOPEN_SHUTDOWN_MESSAGE((short) 6531, "Sent as BC_PREOPEN_SHUTDOWN_MSG when the market is preopened"),

    /**
     * Sent as BC_NORMAL_MKT_PREOPEN_ENDED when the preopen period ends
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571, "Sent as BC_NORMAL_MKT_PREOPEN_ENDED when the preopen period ends"),

    /**
     * Sent as BCAST_TICKER_AND_MKT_INDEX with ticker and market index information
     */
    TICKER_AND_MARKET_INDEX_MESSAGE((short) 7202, "Sent as BCAST_TICKER_AND_MKT_INDEX with ticker and market index information"),

    /**
     * Sent as BCAST_MBO_MBP_UPDATE with the best buy and sell orders and prices
     */
    MARKET_BY_ORDER_MARKET_BY_PRICE_UPDATE_MESSAGE((short) 7200, "Sent as BCAST_MBO_MBP_UPDATE with the best buy and sell orders and prices"),

    /**
     * Sent as BCAST_ONLY_MBP with the best buy and sell prices
     */
    ONLY_MARKET_BY_PRICE_UPDATE_MESSAGE((short) 7208, "Sent as BCAST_ONLY_MBP with the best buy and sell prices"),

    /**
     * Sent as BCAST_MW_ROUND_ROBIN with the best buy and sell orders and the last trade
     */
    MARKET_WATCH_UPDATE_MESSAGE((short) 7201, "Sent as BCAST_MW_ROUND_ROBIN with the best buy and sell orders and the last trade"),

    /**
     * Sent as SECURITY_OPEN_PRICE with the open price of a security when the market opens
     */
    SECURITY_OPEN_MESSAGE((short) 6013, "Sent as SECURITY_OPEN_PRICE with the open price of a security when the market opens"),

    /**
     * Sent as BC_CIRCUIT_CHECK when the broadcast circuit has carried no data for nine seconds
     */
    BROADCAST_CIRCUIT_CHECK_MESSAGE((short) 6541, "Sent as BC_CIRCUIT_CHECK when the broadcast circuit has carried no data for nine seconds"),

    /**
     * Sent as BCAST_INDICES with the CM indices; SLBM itself broadcasts no index
     */
    MULTIPLE_INDEX_BROADCAST_MESSAGE((short) 7207, "Sent as BCAST_INDICES with the CM indices; SLBM itself broadcasts no index"),

    /**
     * Sent as BCAST_IND_INDICES with industry index values and names
     */
    BROADCAST_INDUSTRY_INDEX_MESSAGE((short) 7203, "Sent as BCAST_IND_INDICES with industry index values and names"),

    /**
     * Sent as BCAST_BUY_BACK every hour with the buy backs running that day; there is no buy back in SLBM
     */
    BROADCAST_BUY_BACK_INFORMATION_MESSAGE((short) 7211, "Sent as BCAST_BUY_BACK every hour with the buy backs running that day; there is no buy back in SLBM"),

    /**
     * Sent as MARKET_STATS_REPORT_DATA for the security bhav copy: header, records and trailer
     */
    MARKET_STATISTICS_REPORT_MESSAGE((short) 1833, "Sent as MARKET_STATS_REPORT_DATA for the security bhav copy: header, records and trailer"),

    /**
     * Sent as BCAST_CONTI_MSG at the start and the end of an outage of one or more streams
     */
    CONTINGENCY_BROADCAST_MESSAGE((short) 5294, "Sent as BCAST_CONTI_MSG at the start and the end of an outage of one or more streams");

    private final short wire;

    private final String description;

    TransactionCode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TransactionCode> fromWire(short wire) {
        return switch (wire) {
            case 6501 -> Optional.of(GENERAL_MESSAGE_BROADCAST_MESSAGE);
            case 7206 -> Optional.of(CHANGE_IN_SYSTEM_STATUS_PARAMETERS_MESSAGE);
            case 7305 -> Optional.of(CHANGE_IN_SECURITY_MASTER_MESSAGE);
            case 7306 -> Optional.of(CHANGE_PARTICIPANT_STATUS_MESSAGE);
            case 7320 -> Optional.of(CHANGE_OF_SECURITY_STATUS_MESSAGE);
            case 7210 -> Optional.of(CHANGE_OF_SECURITY_STATUS_PREOPEN_MESSAGE);
            case 9010 -> Optional.of(TURNOVER_LIMIT_EXCEEDED_MESSAGE);
            case 9011 -> Optional.of(BROKER_REACTIVATED_MESSAGE);
            case 6582 -> Optional.of(AUCTION_ACTIVITY_MESSAGE);
            case 6581 -> Optional.of(CHANGE_OF_AUCTION_STATUS_MESSAGE);
            case 6511 -> Optional.of(MARKET_OPEN_MESSAGE);
            case 6521 -> Optional.of(MARKET_CLOSE_MESSAGE);
            case 6531 -> Optional.of(PREOPEN_SHUTDOWN_MESSAGE);
            case 6571 -> Optional.of(NORMAL_MARKET_PREOPEN_ENDED_MESSAGE);
            case 7202 -> Optional.of(TICKER_AND_MARKET_INDEX_MESSAGE);
            case 7200 -> Optional.of(MARKET_BY_ORDER_MARKET_BY_PRICE_UPDATE_MESSAGE);
            case 7208 -> Optional.of(ONLY_MARKET_BY_PRICE_UPDATE_MESSAGE);
            case 7201 -> Optional.of(MARKET_WATCH_UPDATE_MESSAGE);
            case 6013 -> Optional.of(SECURITY_OPEN_MESSAGE);
            case 6541 -> Optional.of(BROADCAST_CIRCUIT_CHECK_MESSAGE);
            case 7207 -> Optional.of(MULTIPLE_INDEX_BROADCAST_MESSAGE);
            case 7203 -> Optional.of(BROADCAST_INDUSTRY_INDEX_MESSAGE);
            case 7211 -> Optional.of(BROADCAST_BUY_BACK_INFORMATION_MESSAGE);
            case 1833 -> Optional.of(MARKET_STATISTICS_REPORT_MESSAGE);
            case 5294 -> Optional.of(CONTINGENCY_BROADCAST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
