package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HealthStatusMessage
     */
    HEALTH_STATUS_MESSAGE(1103),

    /**
     * StartOfDayMessage
     */
    START_OF_DAY_MESSAGE(1101),

    /**
     * EndOfDayMessage
     */
    END_OF_DAY_MESSAGE(1102),

    /**
     * TechnicalNotificationMessage
     */
    TECHNICAL_NOTIFICATION_MESSAGE(1106),

    /**
     * MarketUpdateMessage
     */
    MARKET_UPDATE_MESSAGE(1001),

    /**
     * OrderUpdateMessage
     */
    ORDER_UPDATE_MESSAGE(1002),

    /**
     * PriceUpdateMessage
     */
    PRICE_UPDATE_MESSAGE(1003),

    /**
     * FullTradeInformationMessage
     */
    FULL_TRADE_INFORMATION_MESSAGE(1004),

    /**
     * MarketStatusChangeMessage
     */
    MARKET_STATUS_CHANGE_MESSAGE(1005),

    /**
     * TimetableMessage
     */
    TIMETABLE_MESSAGE(1006),

    /**
     * StandingDataMessage
     */
    STANDING_DATA_MESSAGE(1007),

    /**
     * RealTimeIndexMessage
     */
    REAL_TIME_INDEX_MESSAGE(1008),

    /**
     * StatisticsMessage
     */
    STATISTICS_MESSAGE(1009),

    /**
     * IndexSummaryMessage
     */
    INDEX_SUMMARY_MESSAGE(1011),

    /**
     * StrategyStandingDataMessage
     */
    STRATEGY_STANDING_DATA_MESSAGE(1012),

    /**
     * ContractStandingDataMessage
     */
    CONTRACT_STANDING_DATA_MESSAGE(1013),

    /**
     * OutrightStandingDataMessage
     */
    OUTRIGHT_STANDING_DATA_MESSAGE(1014),

    /**
     * LongOrderUpdateMessage
     */
    LONG_ORDER_UPDATE_MESSAGE(1015),

    /**
     * LISPackageStructureMessage
     */
    LIS_PACKAGE_STRUCTURE_MESSAGE(1016),

    /**
     * APAQuotesMessage
     */
    APA_QUOTES_MESSAGE(1026),

    /**
     * APAStandingDataMessage
     */
    APA_STANDING_DATA_MESSAGE(1027),

    /**
     * APAFullTradeInformationMessage
     */
    APA_FULL_TRADE_INFORMATION_MESSAGE(1028),

    /**
     * BFInstrumentReferenceMessage
     */
    BF_INSTRUMENT_REFERENCE_MESSAGE(1201),

    /**
     * BFTradeMessage
     */
    BF_TRADE_MESSAGE(1202),

    /**
     * BFNAVMessage
     */
    BFNAV_MESSAGE(1203),

    /**
     * BFInstrumentSuspensionMessage
     */
    BF_INSTRUMENT_SUSPENSION_MESSAGE(1204),

    /**
     * StartOfSnapshotMessage
     */
    START_OF_SNAPSHOT_MESSAGE(2101),

    /**
     * EndOfSnapshotMessage
     */
    END_OF_SNAPSHOT_MESSAGE(2102);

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
