package omi.nasdaq.uqdf.output.utp.v4_1_a.enums;

import java.util.Optional;

/**
 * Exchange Traded Product (ETP) Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeTradedProductFlag {

    /**
     * Issue Is An Etp
     */
    ISSUE_IS_AN_ETP('Y', "Issue Is An Etp"),

    /**
     * Issue Not An Etp
     */
    ISSUE_NOT_AN_ETP('N', "Issue Not An Etp"),

    /**
     * No Value Provided
     */
    NO_VALUE_PROVIDED(' ', "No Value Provided");

    private final char wire;

    private final String description;

    ExchangeTradedProductFlag(char wire, String description) {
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
    public static Optional<ExchangeTradedProductFlag> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(ISSUE_IS_AN_ETP);
            case 'N' -> Optional.of(ISSUE_NOT_AN_ETP);
            case ' ' -> Optional.of(NO_VALUE_PROVIDED);
            default -> Optional.empty();
        };
    }
}
