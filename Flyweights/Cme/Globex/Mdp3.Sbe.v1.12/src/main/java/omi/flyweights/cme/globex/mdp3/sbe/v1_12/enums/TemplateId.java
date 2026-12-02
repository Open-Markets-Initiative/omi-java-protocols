package omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * ChannelReset
     */
    CHANNEL_RESET(4),

    /**
     * AdminHeartbeat
     */
    ADMIN_HEARTBEAT(12),

    /**
     * AdminLogin
     */
    ADMIN_LOGIN(15),

    /**
     * AdminLogout
     */
    ADMIN_LOGOUT(16),

    /**
     * SecurityStatus
     */
    SECURITY_STATUS(30),

    /**
     * MDIncrementalRefreshVolume
     */
    MD_INCREMENTAL_REFRESH_VOLUME(37),

    /**
     * QuoteRequest
     */
    QUOTE_REQUEST(39),

    /**
     * MDIncrementalRefreshBook
     */
    MD_INCREMENTAL_REFRESH_BOOK(46),

    /**
     * MDIncrementalRefreshOrderBook
     */
    MD_INCREMENTAL_REFRESH_ORDER_BOOK(47),

    /**
     * MDIncrementalRefreshTradeSummary
     */
    MD_INCREMENTAL_REFRESH_TRADE_SUMMARY(48),

    /**
     * MDIncrementalRefreshDailyStatistics
     */
    MD_INCREMENTAL_REFRESH_DAILY_STATISTICS(49),

    /**
     * MDIncrementalRefreshLimitsBanding
     */
    MD_INCREMENTAL_REFRESH_LIMITS_BANDING(50),

    /**
     * MDIncrementalRefreshSessionStatistics
     */
    MD_INCREMENTAL_REFRESH_SESSION_STATISTICS(51),

    /**
     * SnapshotFullRefresh
     */
    SNAPSHOT_FULL_REFRESH(52),

    /**
     * SnapshotFullRefreshOrderBook
     */
    SNAPSHOT_FULL_REFRESH_ORDER_BOOK(53),

    /**
     * MDInstrumentDefinitionFuture
     */
    MD_INSTRUMENT_DEFINITION_FUTURE(54),

    /**
     * MDInstrumentDefinitionOption
     */
    MD_INSTRUMENT_DEFINITION_OPTION(55),

    /**
     * MDInstrumentDefinitionSpread
     */
    MD_INSTRUMENT_DEFINITION_SPREAD(56),

    /**
     * MDInstrumentDefinitionFixedIncome
     */
    MD_INSTRUMENT_DEFINITION_FIXED_INCOME(57),

    /**
     * MDInstrumentDefinitionRepo
     */
    MD_INSTRUMENT_DEFINITION_REPO(58),

    /**
     * SnapshotRefreshTopOrders
     */
    SNAPSHOT_REFRESH_TOP_ORDERS(59),

    /**
     * SecurityStatusWorkup
     */
    SECURITY_STATUS_WORKUP(60),

    /**
     * SnapshotFullRefreshTCP
     */
    SNAPSHOT_FULL_REFRESH_TCP(61),

    /**
     * CollateralMarketValue
     */
    COLLATERAL_MARKET_VALUE(62),

    /**
     * MDInstrumentDefinitionFX
     */
    MD_INSTRUMENT_DEFINITION_FX(63),

    /**
     * MDIncrementalRefreshBookLongQty
     */
    MD_INCREMENTAL_REFRESH_BOOK_LONG_QTY(64),

    /**
     * MDIncrementalRefreshTradeSummaryLongQty
     */
    MD_INCREMENTAL_REFRESH_TRADE_SUMMARY_LONG_QTY(65),

    /**
     * MDIncrementalRefreshVolumeLongQty
     */
    MD_INCREMENTAL_REFRESH_VOLUME_LONG_QTY(66),

    /**
     * MDIncrementalRefreshSessionStatisticsLongQty
     */
    MD_INCREMENTAL_REFRESH_SESSION_STATISTICS_LONG_QTY(67),

    /**
     * SnapshotFullRefreshTCPLongQty
     */
    SNAPSHOT_FULL_REFRESH_TCP_LONG_QTY(68),

    /**
     * SnapshotFullRefreshLongQty
     */
    SNAPSHOT_FULL_REFRESH_LONG_QTY(69),

    /**
     * Negotiate
     */
    NEGOTIATE(200),

    /**
     * NegotiationReject
     */
    NEGOTIATION_REJECT(201),

    /**
     * NegotiationResponse
     */
    NEGOTIATION_RESPONSE(202),

    /**
     * Terminate
     */
    TERMINATE(203),

    /**
     * MarketDataRequest
     */
    MARKET_DATA_REQUEST(205),

    /**
     * RequestAck
     */
    REQUEST_ACK(206),

    /**
     * RequestReject
     */
    REQUEST_REJECT(207),

    /**
     * SecurityListRequest
     */
    SECURITY_LIST_REQUEST(208),

    /**
     * SecurityStatusRequest
     */
    SECURITY_STATUS_REQUEST(209),

    /**
     * SubscriberHeartbeat
     */
    SUBSCRIBER_HEARTBEAT(210);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
