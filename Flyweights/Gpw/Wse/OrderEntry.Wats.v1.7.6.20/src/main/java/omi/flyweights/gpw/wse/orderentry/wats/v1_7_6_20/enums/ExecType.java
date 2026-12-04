package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Type of execution being reported. Uses subset of ExecType for trade capture reports
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecType {

    /**
     * Not applicable
     */
    NA((short) 1),

    /**
     * Rejected
     */
    REJECTED((short) 8),

    /**
     * Expired
     */
    EXPIRED((short) 12),

    /**
     * Trade
     */
    TRADE((short) 15),

    /**
     * Trade Correct
     */
    TRADE_CORRECT((short) 16),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL((short) 17);

    private static final ExecType[] BY_WIRE = new ExecType[256];

    static {
        for (ExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecType(short wire) {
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
    public static ExecType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
