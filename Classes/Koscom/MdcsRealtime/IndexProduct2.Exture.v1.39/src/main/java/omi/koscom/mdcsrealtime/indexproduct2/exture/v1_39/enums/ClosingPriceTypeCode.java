package omi.koscom.mdcsrealtime.indexproduct2.exture.v1_39.enums;

import java.util.Optional;

/**
 * Space during the regular session, 0 the day's closing price, 1 the previous day's closing price, 2 no calculation during the regular session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceTypeCode {

    /**
     * Regular Session
     */
    REGULAR_SESSION(' ', "Regular Session"),

    /**
     * Closing Price
     */
    CLOSING_PRICE('0', "Closing Price"),

    /**
     * Previous Days Closing Price
     */
    PREVIOUS_DAYS_CLOSING_PRICE('1', "Previous Days Closing Price"),

    /**
     * No Calculation During Regular Session
     */
    NO_CALCULATION_DURING_REGULAR_SESSION('2', "No Calculation During Regular Session");

    private final char wire;

    private final String description;

    ClosingPriceTypeCode(char wire, String description) {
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
    public static Optional<ClosingPriceTypeCode> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR_SESSION);
            case '0' -> Optional.of(CLOSING_PRICE);
            case '1' -> Optional.of(PREVIOUS_DAYS_CLOSING_PRICE);
            case '2' -> Optional.of(NO_CALCULATION_DURING_REGULAR_SESSION);
            default -> Optional.empty();
        };
    }
}
