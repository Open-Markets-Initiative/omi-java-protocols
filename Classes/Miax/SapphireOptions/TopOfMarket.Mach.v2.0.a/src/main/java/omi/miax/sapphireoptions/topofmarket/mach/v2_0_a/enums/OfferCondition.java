package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

import java.util.Optional;

/**
 * Offer Condition Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferCondition {

    /**
     * Regular (Eligible for Automatic Execution)
     */
    REGULAR('A', "Regular (Eligible for Automatic Execution)"),

    /**
     * Quote contains Public Customer interest (Priority and Non-Priority Customer Interest)
     */
    PUBLIC_CUSTOMER_INTEREST('B', "Quote contains Public Customer interest (Priority and Non-Priority Customer Interest)"),

    /**
     * Quote is not firm on this side
     */
    NOT_FIRM('C', "Quote is not firm on this side"),

    /**
     * Reserved for future use
     */
    RESERVED('R', "Reserved for future use"),

    /**
     * Trading Halt
     */
    TRADING_HALT('T', "Trading Halt");

    private final char wire;

    private final String description;

    OfferCondition(char wire, String description) {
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
    public static Optional<OfferCondition> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(REGULAR);
            case 'B' -> Optional.of(PUBLIC_CUSTOMER_INTEREST);
            case 'C' -> Optional.of(NOT_FIRM);
            case 'R' -> Optional.of(RESERVED);
            case 'T' -> Optional.of(TRADING_HALT);
            default -> Optional.empty();
        };
    }
}
