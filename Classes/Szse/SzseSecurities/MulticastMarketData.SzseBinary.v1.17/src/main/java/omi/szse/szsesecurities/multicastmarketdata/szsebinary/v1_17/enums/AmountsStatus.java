package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Status of the amount
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmountsStatus {

    /**
     * PosAmt is fixed at 0.0000
     */
    QUOTA_UNAVAILABLE('1', "PosAmt is fixed at 0.0000"),

    /**
     * The Quota Balance is less than 30% of the initial limit for the day and PosAmt carries the actual remaining credit limit
     */
    QUOTA_AVAILABLE('2', "The Quota Balance is less than 30% of the initial limit for the day and PosAmt carries the actual remaining credit limit"),

    /**
     * The Quota Balance is at or above 30% of the initial limit for the day and PosAmt is fixed at 0.0000
     */
    QUOTA_ADEQUATE('3', "The Quota Balance is at or above 30% of the initial limit for the day and PosAmt is fixed at 0.0000");

    private final char wire;

    private final String description;

    AmountsStatus(char wire, String description) {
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
    public static Optional<AmountsStatus> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(QUOTA_UNAVAILABLE);
            case '2' -> Optional.of(QUOTA_AVAILABLE);
            case '3' -> Optional.of(QUOTA_ADEQUATE);
            default -> Optional.empty();
        };
    }
}
