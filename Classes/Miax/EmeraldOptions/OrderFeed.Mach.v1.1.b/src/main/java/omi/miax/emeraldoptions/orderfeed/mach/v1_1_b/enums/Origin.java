package omi.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums;

import java.util.Optional;

/**
 * Specifies the order origin type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('0', "Priority Customer"),

    /**
     * Firm
     */
    FIRM('1', "Firm"),

    /**
     * Broker/Dealer
     */
    BROKER_DEALER('2', "Broker/Dealer"),

    /**
     * Market Maker (MM)
     */
    MARKET_MAKER('4', "Market Maker (MM)"),

    /**
     * Non-Member Market Maker
     */
    NON_MEMBER_MARKET_MAKER('5', "Non-Member Market Maker"),

    /**
     * Non-Priority Customer
     */
    NON_PRIORITY_CUSTOMER('8', "Non-Priority Customer"),

    /**
     * Not Applicable (used for Derived Order)
     */
    NOT_APPLICABLE(' ', "Not Applicable (used for Derived Order)");

    private final char wire;

    private final String description;

    Origin(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<Origin> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(PRIORITY_CUSTOMER);
            case '1' -> Optional.of(FIRM);
            case '2' -> Optional.of(BROKER_DEALER);
            case '4' -> Optional.of(MARKET_MAKER);
            case '5' -> Optional.of(NON_MEMBER_MARKET_MAKER);
            case '8' -> Optional.of(NON_PRIORITY_CUSTOMER);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
