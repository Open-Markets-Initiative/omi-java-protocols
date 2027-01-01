package omi.cme.globex.streamlined.sbe.v5_9.enums;

import java.util.Optional;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * AdminHeartbeat
     */
    ADMIN_HEARTBEAT(312, "AdminHeartbeat"),

    /**
     * AdminLogin
     */
    ADMIN_LOGIN(315, "AdminLogin"),

    /**
     * AdminLogout
     */
    ADMIN_LOGOUT(316, "AdminLogout"),

    /**
     * MDIncrementalRefreshErisReferenceDataAndDailyStatistics
     */
    MD_INCREMENTAL_REFRESH_ERIS_REFERENCE_DATA_AND_DAILY_STATISTICS(333, "MDIncrementalRefreshErisReferenceDataAndDailyStatistics"),

    /**
     * MDNewsIndices
     */
    MD_NEWS_INDICES(339, "MDNewsIndices"),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_ORIGINAL(340, "MDIncrementalRefreshTradeBlocks"),

    /**
     * QuoteRequest
     */
    QUOTE_REQUEST(345, "QuoteRequest"),

    /**
     * MDInstrumentDefinitionIndices
     */
    MD_INSTRUMENT_DEFINITION_INDICES(347, "MDInstrumentDefinitionIndices"),

    /**
     * MDIncrementalRefreshIndices
     */
    MD_INCREMENTAL_REFRESH_INDICES(348, "MDIncrementalRefreshIndices"),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_LEGACY(349, "MDIncrementalRefreshTradeBlocks"),

    /**
     * MDIncrementalRefreshEris
     */
    MD_INCREMENTAL_REFRESH_ERIS_ORIGINAL(351, "MDIncrementalRefreshEris"),

    /**
     * MDIncrementalRefreshEris
     */
    MD_INCREMENTAL_REFRESH_ERIS(353, "MDIncrementalRefreshEris"),

    /**
     * MDIncrementalRefreshOTC
     */
    MD_INCREMENTAL_REFRESH_OTC_ORIGINAL(356, "MDIncrementalRefreshOTC"),

    /**
     * MDInstrumentDefinitionEris
     */
    MD_INSTRUMENT_DEFINITION_ERIS(363, "MDInstrumentDefinitionEris"),

    /**
     * MDIncrementalRefreshTradeBlocks
     */
    MD_INCREMENTAL_REFRESH_TRADE_BLOCKS(365, "MDIncrementalRefreshTradeBlocks"),

    /**
     * MDIncrementalRefreshOTC
     */
    MD_INCREMENTAL_REFRESH_OTC(366, "MDIncrementalRefreshOTC");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 312 -> Optional.of(ADMIN_HEARTBEAT);
            case 315 -> Optional.of(ADMIN_LOGIN);
            case 316 -> Optional.of(ADMIN_LOGOUT);
            case 333 -> Optional.of(MD_INCREMENTAL_REFRESH_ERIS_REFERENCE_DATA_AND_DAILY_STATISTICS);
            case 339 -> Optional.of(MD_NEWS_INDICES);
            case 340 -> Optional.of(MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_ORIGINAL);
            case 345 -> Optional.of(QUOTE_REQUEST);
            case 347 -> Optional.of(MD_INSTRUMENT_DEFINITION_INDICES);
            case 348 -> Optional.of(MD_INCREMENTAL_REFRESH_INDICES);
            case 349 -> Optional.of(MD_INCREMENTAL_REFRESH_TRADE_BLOCKS_LEGACY);
            case 351 -> Optional.of(MD_INCREMENTAL_REFRESH_ERIS_ORIGINAL);
            case 353 -> Optional.of(MD_INCREMENTAL_REFRESH_ERIS);
            case 356 -> Optional.of(MD_INCREMENTAL_REFRESH_OTC_ORIGINAL);
            case 363 -> Optional.of(MD_INSTRUMENT_DEFINITION_ERIS);
            case 365 -> Optional.of(MD_INCREMENTAL_REFRESH_TRADE_BLOCKS);
            case 366 -> Optional.of(MD_INCREMENTAL_REFRESH_OTC);
            default -> Optional.empty();
        };
    }
}
