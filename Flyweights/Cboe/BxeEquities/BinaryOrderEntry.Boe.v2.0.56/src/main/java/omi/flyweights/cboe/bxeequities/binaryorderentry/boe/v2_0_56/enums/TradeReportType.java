package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_56.enums;

/**
 * Defines the TradeReportType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportType {

    /**
     * (Submit) for all new trade reports
     */
    SUBMIT_FOR_ALL_NEW_TRADE_REPORTS((short) 0),

    /**
     * (Trade Report Cancel) to cancel any acknowledged, but not confirmed trade reports entered where TradeHan- dlingInstruction = 2
     */
    TRADE_REPORT_CANCEL_TO_CANCEL_ANY_ACKNOWLEDGED_BUT((short) 6);

    private static final TradeReportType[] BY_WIRE = new TradeReportType[256];

    static {
        for (TradeReportType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeReportType(short wire) {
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
    public static TradeReportType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
