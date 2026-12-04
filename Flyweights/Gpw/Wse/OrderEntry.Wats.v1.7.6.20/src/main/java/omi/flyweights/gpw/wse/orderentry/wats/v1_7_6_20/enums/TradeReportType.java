package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Type of Trade Report
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportType {

    /**
     * Submit
     */
    SUBMIT((short) 1),

    /**
     * Alleged
     */
    ALLEGED((short) 2),

    /**
     * Accept
     */
    ACCEPT((short) 3),

    /**
     * Decline
     */
    DECLINE((short) 4),

    /**
     * Trade Report Cancel
     */
    TRADE_REPORT_CANCEL((short) 7),

    /**
     * Trade Break
     */
    TRADE_BREAK((short) 8);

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
