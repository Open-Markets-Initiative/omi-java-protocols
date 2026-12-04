package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

import java.util.Optional;

/**
 * Request to Mass Cancel all Simple liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassCancel {

    /**
     * Mass Cancel Simple Quotes And E Quotes
     */
    MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('Y', "Mass Cancel Simple Quotes And E Quotes"),

    /**
     * Do Not Mass Cancel Simple Quotes And E Quotes
     */
    DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('N', "Do Not Mass Cancel Simple Quotes And E Quotes"),

    /**
     * Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones.
     */
    MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION('Q', "Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones.");

    private final char wire;

    private final String description;

    SimpleMassCancel(char wire, String description) {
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
    public static Optional<SimpleMassCancel> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES);
            case 'N' -> Optional.of(DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES);
            case 'Q' -> Optional.of(MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION);
            default -> Optional.empty();
        };
    }
}
