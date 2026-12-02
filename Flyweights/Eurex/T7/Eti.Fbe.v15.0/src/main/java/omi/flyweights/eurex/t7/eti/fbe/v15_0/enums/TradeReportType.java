package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

/**
 * Defines the TradeReportType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportType {

    /**
     * Submit
     */
    SUBMIT((short) 0),

    /**
     * Alleged
     */
    ALLEGED((short) 1),

    /**
     * Accept
     */
    ACCEPT((short) 2),

    /**
     * Decline
     */
    DECLINE((short) 3),

    /**
     * No/Was (Replaced)
     */
    NO_WAS_REPLACED((short) 5),

    /**
     * Trade Report Cancel
     */
    TRADE_REPORT_CANCEL((short) 6),

    /**
     * (Locked-In) Trade Break
     */
    TRADE_BREAK((short) 7),

    /**
     * Alleged New
     */
    ALLEGED_NEW((short) 11),

    /**
     * Alleged No/Was
     */
    ALLEGED_NO_WAS((short) 13),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
