package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reject reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * Not applicable
     */
    NA((short) 0),

    /**
     * Max throughput exceeded
     */
    MAX_THROUGHPUT_EXCEEDED((short) 1),

    /**
     * Invalid message type
     */
    INVALID_MSG_TYPE((short) 2),

    /**
     * Invalid expire time precision
     */
    INVALID_EXPIRE_TIME_PRECISION((short) 3),

    /**
     * Invalid settlement date
     */
    INVALID_SETTLEMENT_DATE((short) 4),

    /**
     * Settlement date required
     */
    SETTLEMENT_DATE_REQUIRED((short) 5),

    /**
     * Trade report ID required
     */
    TRADE_REPORT_ID_REQUIRED((short) 6),

    /**
     * Missing report id (SecondaryTradeReportId or TradeReportRefId)
     */
    MISSING_REPORT_ID_SECONDARY_TRADE_REPORT_ID_OR_TRADE_REPORT_REF_ID((short) 7),

    /**
     * Invalid trade ID
     */
    INVALID_TRADE_ID((short) 8),

    /**
     * Invalid algorithmic trade indicator
     */
    INVALID_ALGORITHMIC_TRADE_INDICATOR((short) 9),

    /**
     * Invalid Trade report ID
     */
    INVALID_TRADE_REPORT_ID((short) 10),

    /**
     * GapFill seqNum should be higher than current seqNum
     */
    INVALID_GAP_FILL_SEQ_NUM((short) 11);

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectReason(short wire) {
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
    public static RejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
