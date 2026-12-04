package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Defines the RfqExecutionReportOrderStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqExecutionReportOrderStatus {

    /**
     * P Fill
     */
    P_FILL((short) 1),

    /**
     * Fill
     */
    FILL((short) 2),

    /**
     * Cancelled
     */
    CANCELLED((short) 4),

    /**
     * Expired
     */
    EXPIRED((short) 6);

    private static final RfqExecutionReportOrderStatus[] BY_WIRE = new RfqExecutionReportOrderStatus[256];

    static {
        for (RfqExecutionReportOrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqExecutionReportOrderStatus(short wire) {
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
    public static RfqExecutionReportOrderStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
