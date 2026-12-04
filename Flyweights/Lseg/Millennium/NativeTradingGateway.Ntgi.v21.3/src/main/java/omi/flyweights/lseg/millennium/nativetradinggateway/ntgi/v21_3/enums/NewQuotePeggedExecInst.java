package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * The instruction for permissioning to trade against mid-priced pegged orders.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewQuotePeggedExecInst {

    /**
     * Default
     */
    DEFAULT((short) 0),

    /**
     * Where Any Incoming Order Is Permitted To Execute Against Mid Priced Pegged Orders In Addition To All Other Order Types
     */
    WHERE_ANY_INCOMING_ORDER_IS_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS_IN_ADDITION_TO_ALL_OTHER_ORDER_TYPES((short) 1),

    /**
     * Not Permitted To Execute Against Mid Priced Pegged Orders
     */
    NOT_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 2);

    private static final NewQuotePeggedExecInst[] BY_WIRE = new NewQuotePeggedExecInst[256];

    static {
        for (NewQuotePeggedExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewQuotePeggedExecInst(short wire) {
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
    public static NewQuotePeggedExecInst get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
