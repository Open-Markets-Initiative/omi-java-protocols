package omi.flyweights.cme.globex.mdp3.sbe.v1_8.enums;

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
     * MDInstrumentDefinitionFuture
     */
    MD_INSTRUMENT_DEFINITION_FUTURE(27),

    /**
     * MDInstrumentDefinitionSpread
     */
    MD_INSTRUMENT_DEFINITION_SPREAD(29),

    /**
     * SecurityStatus
     */
    SECURITY_STATUS(30),

    /**
     * MDIncrementalRefreshBook
     */
    MD_INCREMENTAL_REFRESH_BOOK(32),

    /**
     * MDIncrementalRefreshDailyStatistics
     */
    MD_INCREMENTAL_REFRESH_DAILY_STATISTICS(33),

    /**
     * MDIncrementalRefreshLimitsBanding
     */
    MD_INCREMENTAL_REFRESH_LIMITS_BANDING(34),

    /**
     * MDIncrementalRefreshSessionStatistics
     */
    MD_INCREMENTAL_REFRESH_SESSION_STATISTICS(35),

    /**
     * MDIncrementalRefreshTrade
     */
    MD_INCREMENTAL_REFRESH_TRADE(36),

    /**
     * MDIncrementalRefreshVolume
     */
    MD_INCREMENTAL_REFRESH_VOLUME(37),

    /**
     * SnapshotFullRefresh
     */
    SNAPSHOT_FULL_REFRESH(38),

    /**
     * QuoteRequest
     */
    QUOTE_REQUEST(39),

    /**
     * MDInstrumentDefinitionOption
     */
    MD_INSTRUMENT_DEFINITION_OPTION(41),

    /**
     * MDIncrementalRefreshTradeSummary
     */
    MD_INCREMENTAL_REFRESH_TRADE_SUMMARY(42),

    /**
     * MDIncrementalRefreshOrderBook
     */
    MD_INCREMENTAL_REFRESH_ORDER_BOOK(43),

    /**
     * SnapshotFullRefreshOrderBook
     */
    SNAPSHOT_FULL_REFRESH_ORDER_BOOK(44),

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
