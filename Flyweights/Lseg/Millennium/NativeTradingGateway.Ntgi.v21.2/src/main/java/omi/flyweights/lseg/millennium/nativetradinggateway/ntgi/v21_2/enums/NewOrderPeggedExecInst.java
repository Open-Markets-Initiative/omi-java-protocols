package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums;

/**
 * The instruction for permissioning to trade against mid-priced pegged orders.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewOrderPeggedExecInst {

    /**
     * Default
     */
    DEFAULT((short) 0),

    /**
     * Permitted To Execute Against Mid Priced Pegged Orders
     */
    PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 1),

    /**
     * Not Permitted To Execute Against Mid Priced Pegged Orders
     */
    NOT_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 2);

    private static final NewOrderPeggedExecInst[] BY_WIRE = new NewOrderPeggedExecInst[256];

    static {
        for (NewOrderPeggedExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewOrderPeggedExecInst(short wire) {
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
    public static NewOrderPeggedExecInst get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
