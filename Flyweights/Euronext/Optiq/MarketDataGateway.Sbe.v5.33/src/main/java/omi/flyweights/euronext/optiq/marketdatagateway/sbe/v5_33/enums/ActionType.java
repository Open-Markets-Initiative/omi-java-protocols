package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.enums;

/**
 * actionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ActionType {

    /**
     * NewOrder
     */
    NEW_ORDER((short) 1),

    /**
     * DeletionOfIdentifiedOrder
     */
    DELETION_OF_IDENTIFIED_ORDER((short) 2),

    /**
     * DeletionOfAllOrdersBySide
     */
    DELETION_OF_ALL_ORDERS_BY_SIDE((short) 3),

    /**
     * ModificationOfExistingOrderWithoutLossOfPriority
     */
    MODIFICATION_OF_EXISTING_ORDER_WITHOUT_LOSS_OF_PRIORITY((short) 4),

    /**
     * RetransmissionOfAllOrders
     */
    RETRANSMISSION_OF_ALL_ORDERS((short) 5),

    /**
     * ModificationOfExistingOrderWithLossOfPriority
     */
    MODIFICATION_OF_EXISTING_ORDER_WITH_LOSS_OF_PRIORITY((short) 6),

    /**
     * RFQ_Answer_creation
     */
    RFQ_ANSWER_CREATION((short) 7),

    /**
     * RFQ_Answer_deletion_
     */
    RFQ_ANSWER_DELETION((short) 8);

    private static final ActionType[] BY_WIRE = new ActionType[256];

    static {
        for (ActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ActionType(short wire) {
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
    public static ActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
