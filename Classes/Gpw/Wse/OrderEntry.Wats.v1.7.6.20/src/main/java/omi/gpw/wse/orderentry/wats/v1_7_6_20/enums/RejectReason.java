package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reject reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * Not applicable
     */
    NA((short) 0, "Not applicable"),

    /**
     * Max throughput exceeded
     */
    MAX_THROUGHPUT_EXCEEDED((short) 1, "Max throughput exceeded"),

    /**
     * Invalid message type
     */
    INVALID_MSG_TYPE((short) 2, "Invalid message type"),

    /**
     * Invalid expire time precision
     */
    INVALID_EXPIRE_TIME_PRECISION((short) 3, "Invalid expire time precision"),

    /**
     * Invalid settlement date
     */
    INVALID_SETTLEMENT_DATE((short) 4, "Invalid settlement date"),

    /**
     * Settlement date required
     */
    SETTLEMENT_DATE_REQUIRED((short) 5, "Settlement date required"),

    /**
     * Trade report ID required
     */
    TRADE_REPORT_ID_REQUIRED((short) 6, "Trade report ID required"),

    /**
     * Missing report id (SecondaryTradeReportId or TradeReportRefId)
     */
    MISSING_REPORT_ID_SECONDARY_TRADE_REPORT_ID_OR_TRADE_REPORT_REF_ID((short) 7, "Missing report id (SecondaryTradeReportId or TradeReportRefId)"),

    /**
     * Invalid trade ID
     */
    INVALID_TRADE_ID((short) 8, "Invalid trade ID"),

    /**
     * Invalid algorithmic trade indicator
     */
    INVALID_ALGORITHMIC_TRADE_INDICATOR((short) 9, "Invalid algorithmic trade indicator"),

    /**
     * Invalid Trade report ID
     */
    INVALID_TRADE_REPORT_ID((short) 10, "Invalid Trade report ID"),

    /**
     * GapFill seqNum should be higher than current seqNum
     */
    INVALID_GAP_FILL_SEQ_NUM((short) 11, "GapFill seqNum should be higher than current seqNum");

    private final short wire;

    private final String description;

    RejectReason(short wire, String description) {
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
    public static Optional<RejectReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NA);
            case 1 -> Optional.of(MAX_THROUGHPUT_EXCEEDED);
            case 2 -> Optional.of(INVALID_MSG_TYPE);
            case 3 -> Optional.of(INVALID_EXPIRE_TIME_PRECISION);
            case 4 -> Optional.of(INVALID_SETTLEMENT_DATE);
            case 5 -> Optional.of(SETTLEMENT_DATE_REQUIRED);
            case 6 -> Optional.of(TRADE_REPORT_ID_REQUIRED);
            case 7 -> Optional.of(MISSING_REPORT_ID_SECONDARY_TRADE_REPORT_ID_OR_TRADE_REPORT_REF_ID);
            case 8 -> Optional.of(INVALID_TRADE_ID);
            case 9 -> Optional.of(INVALID_ALGORITHMIC_TRADE_INDICATOR);
            case 10 -> Optional.of(INVALID_TRADE_REPORT_ID);
            case 11 -> Optional.of(INVALID_GAP_FILL_SEQ_NUM);
            default -> Optional.empty();
        };
    }
}
