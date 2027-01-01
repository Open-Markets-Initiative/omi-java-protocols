package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Type of user; set to zero while sending to the host
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserType {

    /**
     * Dealer
     */
    DEALER((short) 0, "Dealer"),

    /**
     * Corporate manager
     */
    CORPORATE_MANAGER((short) 4, "Corporate manager"),

    /**
     * Branch manager
     */
    BRANCH_MANAGER((short) 5, "Branch manager");

    private final short wire;

    private final String description;

    UserType(short wire, String description) {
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
    public static Optional<UserType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEALER);
            case 4 -> Optional.of(CORPORATE_MANAGER);
            case 5 -> Optional.of(BRANCH_MANAGER);
            default -> Optional.empty();
        };
    }
}
