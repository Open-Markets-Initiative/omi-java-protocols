package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Type of fixed income security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FixedIncomeType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Bill
     */
    BILL((short) 1, "Bill"),

    /**
     * Bond
     */
    BOND((short) 2, "Bond"),

    /**
     * Index Linked Bonds
     */
    INDEX_LINKED_BONDS((short) 3, "Index Linked Bonds"),

    /**
     * Bond Floating
     */
    BOND_FLOATING((short) 4, "Bond Floating"),

    /**
     * Lottery Bond
     */
    LOTTERY_BOND((short) 5, "Lottery Bond"),

    /**
     * Convertible Bond
     */
    CONVERTIBLE_BOND((short) 6, "Convertible Bond"),

    /**
     * Structured Bond
     */
    STRUCTURED_BOND((short) 7, "Structured Bond"),

    /**
     * Fixing
     */
    FIXING((short) 8, "Fixing"),

    /**
     * Credit Certificates
     */
    CREDIT_CERTIFICATES((short) 9, "Credit Certificates");

    private final short wire;

    private final String description;

    FixedIncomeType(short wire, String description) {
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
    public static Optional<FixedIncomeType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(BILL);
            case 2 -> Optional.of(BOND);
            case 3 -> Optional.of(INDEX_LINKED_BONDS);
            case 4 -> Optional.of(BOND_FLOATING);
            case 5 -> Optional.of(LOTTERY_BOND);
            case 6 -> Optional.of(CONVERTIBLE_BOND);
            case 7 -> Optional.of(STRUCTURED_BOND);
            case 8 -> Optional.of(FIXING);
            case 9 -> Optional.of(CREDIT_CERTIFICATES);
            default -> Optional.empty();
        };
    }
}
