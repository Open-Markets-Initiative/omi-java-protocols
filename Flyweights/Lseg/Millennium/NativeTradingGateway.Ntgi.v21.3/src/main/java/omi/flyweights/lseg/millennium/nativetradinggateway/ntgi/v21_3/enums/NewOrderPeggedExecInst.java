package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * The instruction for permissioning for any incoming order to trade against mid-priced pegged orders. Value 1 entered for hidden orders is converted to 2.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewOrderPeggedExecInst {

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
