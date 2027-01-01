package omi.euronext.optiq.marketdatagateway.sbe.v5_19.enums;

import java.util.Optional;

/**
 * efficientMMTOffBookAutomatedIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtOffBookAutomatedIndicator {

    /**
     * Off_Book_Non_Automated
     */
    OFF_BOOK_NON_AUTOMATED('M', "Off_Book_Non_Automated"),

    /**
     * Off_Book_Automated
     */
    OFF_BOOK_AUTOMATED('Q', "Off_Book_Automated"),

    /**
     * Unspecified_or_does_not_apply
     */
    UNSPECIFIED_OR_DOES_NOT_APPLY('-', "Unspecified_or_does_not_apply"),

    /**
     * efficientMMTOffBookAutomatedIndicator
     */
    NO_VALUE('0', "efficientMMTOffBookAutomatedIndicator");

    private final char wire;

    private final String description;

    EfficientMmtOffBookAutomatedIndicator(char wire, String description) {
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
    public static Optional<EfficientMmtOffBookAutomatedIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(OFF_BOOK_NON_AUTOMATED);
            case 'Q' -> Optional.of(OFF_BOOK_AUTOMATED);
            case '-' -> Optional.of(UNSPECIFIED_OR_DOES_NOT_APPLY);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
