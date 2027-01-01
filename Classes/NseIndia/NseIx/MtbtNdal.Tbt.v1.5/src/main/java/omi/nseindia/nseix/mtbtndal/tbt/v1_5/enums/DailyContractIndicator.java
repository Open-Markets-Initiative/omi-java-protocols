package omi.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

import java.util.Optional;

/**
 * Indicates whether the contract is categorized as a Daily contract
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DailyContractIndicator {

    /**
     * Daily Contract
     */
    DAILY_CONTRACT('D', "Daily Contract"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N', "Not Applicable");

    private final char wire;

    private final String description;

    DailyContractIndicator(char wire, String description) {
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
    public static Optional<DailyContractIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DAILY_CONTRACT);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
