package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of account associated with the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccountType {

    /**
     * Account is missing. Account is expected to be filled with 0x00
     */
    MISSING((short) 1, "Account is missing. Account is expected to be filled with 0x00"),

    /**
     * Account is carried on customer side of the books
     */
    CUSTOMER((short) 2, "Account is carried on customer side of the books"),

    /**
     * House trader
     */
    HOUSE((short) 3, "House trader");

    private final short wire;

    private final String description;

    AccountType(short wire, String description) {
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
    public static Optional<AccountType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MISSING);
            case 2 -> Optional.of(CUSTOMER);
            case 3 -> Optional.of(HOUSE);
            default -> Optional.empty();
        };
    }
}
