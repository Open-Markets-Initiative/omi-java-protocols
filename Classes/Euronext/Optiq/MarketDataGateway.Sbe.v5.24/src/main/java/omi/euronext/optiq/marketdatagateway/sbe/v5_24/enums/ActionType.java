package omi.euronext.optiq.marketdatagateway.sbe.v5_24.enums;

import java.util.Optional;

/**
 * actionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ActionType {

    /**
     * NewOrder
     */
    NEW_ORDER((short) 1, "NewOrder"),

    /**
     * DeletionOfIdentifiedOrder
     */
    DELETION_OF_IDENTIFIED_ORDER((short) 2, "DeletionOfIdentifiedOrder"),

    /**
     * DeletionOfAllOrdersBySide
     */
    DELETION_OF_ALL_ORDERS_BY_SIDE((short) 3, "DeletionOfAllOrdersBySide"),

    /**
     * ModificationOfExistingOrderWithoutLossOfPriority
     */
    MODIFICATION_OF_EXISTING_ORDER_WITHOUT_LOSS_OF_PRIORITY((short) 4, "ModificationOfExistingOrderWithoutLossOfPriority"),

    /**
     * RetransmissionOfAllOrders
     */
    RETRANSMISSION_OF_ALL_ORDERS((short) 5, "RetransmissionOfAllOrders"),

    /**
     * ModificationOfExistingOrderWithLossOfPriority
     */
    MODIFICATION_OF_EXISTING_ORDER_WITH_LOSS_OF_PRIORITY((short) 6, "ModificationOfExistingOrderWithLossOfPriority"),

    /**
     * RFQ_Answer_creation
     */
    RFQ_ANSWER_CREATION((short) 7, "RFQ_Answer_creation"),

    /**
     * RFQ_Answer_deletion_
     */
    RFQ_ANSWER_DELETION((short) 8, "RFQ_Answer_deletion_");

    private final short wire;

    private final String description;

    ActionType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ActionType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW_ORDER);
            case 2 -> Optional.of(DELETION_OF_IDENTIFIED_ORDER);
            case 3 -> Optional.of(DELETION_OF_ALL_ORDERS_BY_SIDE);
            case 4 -> Optional.of(MODIFICATION_OF_EXISTING_ORDER_WITHOUT_LOSS_OF_PRIORITY);
            case 5 -> Optional.of(RETRANSMISSION_OF_ALL_ORDERS);
            case 6 -> Optional.of(MODIFICATION_OF_EXISTING_ORDER_WITH_LOSS_OF_PRIORITY);
            case 7 -> Optional.of(RFQ_ANSWER_CREATION);
            case 8 -> Optional.of(RFQ_ANSWER_DELETION);
            default -> Optional.empty();
        };
    }
}
