package omi.asx.asxsecurities.trade.ouch.v4_0.enums;

import java.util.Optional;

/**
 * The reason for the cancellation.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * Cancelled by user
     */
    CANCELLED_BY_USER((short) 1, "Cancelled by user"),

    /**
     * Order inactivated due to connection loss
     */
    ORDER_INACTIVATED_DUE_TO_CONNECTION_LOSS((short) 4, "Order inactivated due to connection loss"),

    /**
     * Fill and Kill order that was deleted in an auction
     */
    FILL_AND_KILL_ORDER_DELETED_IN_AUCTION((short) 9, "Fill and Kill order that was deleted in an auction"),

    /**
     * Order deleted by ASX on behalf of the customer
     */
    ORDER_DELETED_BY_ASX((short) 10, "Order deleted by ASX on behalf of the customer"),

    /**
     * Deleted by system due to instrument session change
     */
    DELETED_DUE_TO_SESSION_CHANGE((short) 20, "Deleted by system due to instrument session change"),

    /**
     * Inactivated by system due to instrument session change
     */
    INACTIVATED_DUE_TO_SESSION_CHANGE((short) 21, "Inactivated by system due to instrument session change"),

    /**
     * Inactivated Day order
     */
    INACTIVATED_DAY_ORDER((short) 24, "Inactivated Day order"),

    /**
     * Mass cancelled by user
     */
    MASS_CANCELLED_BY_USER((short) 101, "Mass cancelled by user");

    private final short wire;

    private final String description;

    Reason(short wire, String description) {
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
    public static Optional<Reason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CANCELLED_BY_USER);
            case 4 -> Optional.of(ORDER_INACTIVATED_DUE_TO_CONNECTION_LOSS);
            case 9 -> Optional.of(FILL_AND_KILL_ORDER_DELETED_IN_AUCTION);
            case 10 -> Optional.of(ORDER_DELETED_BY_ASX);
            case 20 -> Optional.of(DELETED_DUE_TO_SESSION_CHANGE);
            case 21 -> Optional.of(INACTIVATED_DUE_TO_SESSION_CHANGE);
            case 24 -> Optional.of(INACTIVATED_DAY_ORDER);
            case 101 -> Optional.of(MASS_CANCELLED_BY_USER);
            default -> Optional.empty();
        };
    }
}
