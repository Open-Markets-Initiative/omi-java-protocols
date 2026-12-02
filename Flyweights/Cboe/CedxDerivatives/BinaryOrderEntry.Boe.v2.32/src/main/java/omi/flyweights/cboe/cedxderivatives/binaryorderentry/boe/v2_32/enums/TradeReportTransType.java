package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Defines the TradeReportTransType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportTransType {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Cancel (only on return)
     */
    CANCEL((short) 1),

    /**
     * Replace (only on return)
     */
    REPLACE((short) 2),

    /**
     * Release
     */
    RELEASE((short) 3);

    private static final TradeReportTransType[] BY_WIRE = new TradeReportTransType[256];

    static {
        for (TradeReportTransType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeReportTransType(short wire) {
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
    public static TradeReportTransType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
