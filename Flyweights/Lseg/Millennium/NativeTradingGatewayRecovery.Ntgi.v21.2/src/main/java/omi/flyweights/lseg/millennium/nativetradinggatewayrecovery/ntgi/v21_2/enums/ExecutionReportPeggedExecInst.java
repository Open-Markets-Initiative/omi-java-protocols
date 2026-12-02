package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * The instruction for permissioning to trade against mid-priced pegged orders.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionReportPeggedExecInst {

    /**
     * Permissioned For Execution Against Mid Priced Pegged Orders
     */
    PERMISSIONED_FOR_EXECUTION_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 1),

    /**
     * Not Permissioned For Execution Against Mid Priced Pegged Orders
     */
    NOT_PERMISSIONED_FOR_EXECUTION_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 2);

    private static final ExecutionReportPeggedExecInst[] BY_WIRE = new ExecutionReportPeggedExecInst[256];

    static {
        for (ExecutionReportPeggedExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecutionReportPeggedExecInst(short wire) {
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
    public static ExecutionReportPeggedExecInst get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
