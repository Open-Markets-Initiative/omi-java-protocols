package omi.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

import java.util.Optional;

/**
 * The instruction for permissioning for any incoming order to trade against mid-priced pegged orders. Value 1 entered for hidden orders is converted to 2.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewOrderPeggedExecInst {

    /**
     * Default
     */
    DEFAULT((short) 0, "Default"),

    /**
     * Where Any Incoming Order Is Permitted To Execute Against Mid Priced Pegged Orders In Addition To All Other Order Types
     */
    WHERE_ANY_INCOMING_ORDER_IS_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS_IN_ADDITION_TO_ALL_OTHER_ORDER_TYPES((short) 1, "Where Any Incoming Order Is Permitted To Execute Against Mid Priced Pegged Orders In Addition To All Other Order Types"),

    /**
     * Not Permitted To Execute Against Mid Priced Pegged Orders
     */
    NOT_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS((short) 2, "Not Permitted To Execute Against Mid Priced Pegged Orders");

    private final short wire;

    private final String description;

    NewOrderPeggedExecInst(short wire, String description) {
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
    public static Optional<NewOrderPeggedExecInst> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEFAULT);
            case 1 -> Optional.of(WHERE_ANY_INCOMING_ORDER_IS_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS_IN_ADDITION_TO_ALL_OTHER_ORDER_TYPES);
            case 2 -> Optional.of(NOT_PERMITTED_TO_EXECUTE_AGAINST_MID_PRICED_PEGGED_ORDERS);
            default -> Optional.empty();
        };
    }
}
