package omi.euronext.optiq.marketdatagateway.sbe.v5_38.enums;

import java.util.Optional;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HealthStatusMessage
     */
    HEALTH_STATUS_MESSAGE(1103, "HealthStatusMessage"),

    /**
     * StartOfDayMessage
     */
    START_OF_DAY_MESSAGE(1101, "StartOfDayMessage"),

    /**
     * EndOfDayMessage
     */
    END_OF_DAY_MESSAGE(1102, "EndOfDayMessage"),

    /**
     * TechnicalNotificationMessage
     */
    TECHNICAL_NOTIFICATION_MESSAGE(1106, "TechnicalNotificationMessage"),

    /**
     * MarketUpdateMessage
     */
    MARKET_UPDATE_MESSAGE(1001, "MarketUpdateMessage"),

    /**
     * OrderUpdateMessage
     */
    ORDER_UPDATE_MESSAGE(1002, "OrderUpdateMessage"),

    /**
     * PriceUpdateMessage
     */
    PRICE_UPDATE_MESSAGE(1003, "PriceUpdateMessage"),

    /**
     * FullTradeInformationMessage
     */
    FULL_TRADE_INFORMATION_MESSAGE(1004, "FullTradeInformationMessage"),

    /**
     * MarketStatusChangeMessage
     */
    MARKET_STATUS_CHANGE_MESSAGE(1005, "MarketStatusChangeMessage"),

    /**
     * TimetableMessage
     */
    TIMETABLE_MESSAGE(1006, "TimetableMessage"),

    /**
     * StandingDataMessage
     */
    STANDING_DATA_MESSAGE(1007, "StandingDataMessage"),

    /**
     * RealTimeIndexMessage
     */
    REAL_TIME_INDEX_MESSAGE(1008, "RealTimeIndexMessage"),

    /**
     * StatisticsMessage
     */
    STATISTICS_MESSAGE(1009, "StatisticsMessage"),

    /**
     * IndexSummaryMessage
     */
    INDEX_SUMMARY_MESSAGE(1011, "IndexSummaryMessage"),

    /**
     * StrategyStandingDataMessage
     */
    STRATEGY_STANDING_DATA_MESSAGE(1012, "StrategyStandingDataMessage"),

    /**
     * ContractStandingDataMessage
     */
    CONTRACT_STANDING_DATA_MESSAGE(1013, "ContractStandingDataMessage"),

    /**
     * OutrightStandingDataMessage
     */
    OUTRIGHT_STANDING_DATA_MESSAGE(1014, "OutrightStandingDataMessage"),

    /**
     * LongOrderUpdateMessage
     */
    LONG_ORDER_UPDATE_MESSAGE(1015, "LongOrderUpdateMessage"),

    /**
     * LISPackageStructureMessage
     */
    LIS_PACKAGE_STRUCTURE_MESSAGE(1016, "LISPackageStructureMessage"),

    /**
     * APAQuotesMessage
     */
    APA_QUOTES_MESSAGE(1026, "APAQuotesMessage"),

    /**
     * APAStandingDataMessage
     */
    APA_STANDING_DATA_MESSAGE(1027, "APAStandingDataMessage"),

    /**
     * APAFullTradeInformationMessage
     */
    APA_FULL_TRADE_INFORMATION_MESSAGE(1028, "APAFullTradeInformationMessage"),

    /**
     * BFInstrumentReferenceMessage
     */
    BF_INSTRUMENT_REFERENCE_MESSAGE(1201, "BFInstrumentReferenceMessage"),

    /**
     * BFTradeMessage
     */
    BF_TRADE_MESSAGE(1202, "BFTradeMessage"),

    /**
     * BFNAVMessage
     */
    BFNAV_MESSAGE(1203, "BFNAVMessage"),

    /**
     * BFInstrumentSuspensionMessage
     */
    BF_INSTRUMENT_SUSPENSION_MESSAGE(1204, "BFInstrumentSuspensionMessage"),

    /**
     * StartOfSnapshotMessage
     */
    START_OF_SNAPSHOT_MESSAGE(2101, "StartOfSnapshotMessage"),

    /**
     * EndOfSnapshotMessage
     */
    END_OF_SNAPSHOT_MESSAGE(2102, "EndOfSnapshotMessage");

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
            case 1103 -> Optional.of(HEALTH_STATUS_MESSAGE);
            case 1101 -> Optional.of(START_OF_DAY_MESSAGE);
            case 1102 -> Optional.of(END_OF_DAY_MESSAGE);
            case 1106 -> Optional.of(TECHNICAL_NOTIFICATION_MESSAGE);
            case 1001 -> Optional.of(MARKET_UPDATE_MESSAGE);
            case 1002 -> Optional.of(ORDER_UPDATE_MESSAGE);
            case 1003 -> Optional.of(PRICE_UPDATE_MESSAGE);
            case 1004 -> Optional.of(FULL_TRADE_INFORMATION_MESSAGE);
            case 1005 -> Optional.of(MARKET_STATUS_CHANGE_MESSAGE);
            case 1006 -> Optional.of(TIMETABLE_MESSAGE);
            case 1007 -> Optional.of(STANDING_DATA_MESSAGE);
            case 1008 -> Optional.of(REAL_TIME_INDEX_MESSAGE);
            case 1009 -> Optional.of(STATISTICS_MESSAGE);
            case 1011 -> Optional.of(INDEX_SUMMARY_MESSAGE);
            case 1012 -> Optional.of(STRATEGY_STANDING_DATA_MESSAGE);
            case 1013 -> Optional.of(CONTRACT_STANDING_DATA_MESSAGE);
            case 1014 -> Optional.of(OUTRIGHT_STANDING_DATA_MESSAGE);
            case 1015 -> Optional.of(LONG_ORDER_UPDATE_MESSAGE);
            case 1016 -> Optional.of(LIS_PACKAGE_STRUCTURE_MESSAGE);
            case 1026 -> Optional.of(APA_QUOTES_MESSAGE);
            case 1027 -> Optional.of(APA_STANDING_DATA_MESSAGE);
            case 1028 -> Optional.of(APA_FULL_TRADE_INFORMATION_MESSAGE);
            case 1201 -> Optional.of(BF_INSTRUMENT_REFERENCE_MESSAGE);
            case 1202 -> Optional.of(BF_TRADE_MESSAGE);
            case 1203 -> Optional.of(BFNAV_MESSAGE);
            case 1204 -> Optional.of(BF_INSTRUMENT_SUSPENSION_MESSAGE);
            case 2101 -> Optional.of(START_OF_SNAPSHOT_MESSAGE);
            case 2102 -> Optional.of(END_OF_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
