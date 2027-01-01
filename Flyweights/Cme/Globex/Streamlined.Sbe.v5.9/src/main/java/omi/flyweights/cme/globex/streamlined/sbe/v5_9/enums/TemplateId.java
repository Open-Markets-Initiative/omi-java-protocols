package omi.flyweights.cme.globex.streamlined.sbe.v5_9.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * AdminHeartbeat
     */
    ADMIN_HEARTBEAT(312),

    /**
     * AdminLogin
     */
    ADMIN_LOGIN(315),

    /**
     * AdminLogout
     */
    ADMIN_LOGOUT(316),

    /**
     * MDIncrementalRefreshErisReferenceDataAndDailyStatistics
     */
    MD_INCREMENTAL_REFRESH_ERIS_REFERENCE_DATA_AND_DAILY_STATISTICS(333),

    /**
     * MDNewsIndices
     */
    MD_NEWS_INDICES(339),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_ORIGINAL(340),

    /**
     * QuoteRequest
     */
    QUOTE_REQUEST(345),

    /**
     * MDInstrumentDefinitionIndices
     */
    MD_INSTRUMENT_DEFINITION_INDICES(347),

    /**
     * MDIncrementalRefreshIndices
     */
    MD_INCREMENTAL_REFRESH_INDICES(348),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_LEGACY(349),

    /**
     * MDIncrementalRefreshEris
     */
    MD_INCREMENTAL_REFRESH_ERIS_ORIGINAL(351),

    /**
     * MDIncrementalRefreshEris
     */
    MD_INCREMENTAL_REFRESH_ERIS(353),

    /**
     * MDIncrementalRefreshOTC
     */
    MD_INCREMENTAL_REFRESH_OTC_ORIGINAL(356),

    /**
     * MDInstrumentDefinitionEris
     */
    MD_INSTRUMENT_DEFINITION_ERIS(363),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS(365),

    /**
     * MDIncrementalRefreshOTC
     */
    MD_INCREMENTAL_REFRESH_OTC(366);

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
