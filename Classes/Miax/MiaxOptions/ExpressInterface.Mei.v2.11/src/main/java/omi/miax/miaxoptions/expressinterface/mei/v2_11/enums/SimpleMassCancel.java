package omi.miax.miaxoptions.expressinterface.mei.v2_11.enums;

import java.util.Optional;

/**
 * Request to Mass Cancel all Simple liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassCancel {

    /**
     * Standard Mass Cancel Mass Cancel Simple Quotes And E Quotes
     */
    STANDARD_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('Y', "Standard Mass Cancel Mass Cancel Simple Quotes And E Quotes"),

    /**
     * Do Not Mass Cancel Simple Quotes And E Quotes
     */
    DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('N', "Do Not Mass Cancel Simple Quotes And E Quotes"),

    /**
     * (Hybrid Mass Cancel) Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones.
     */
    HYBRID_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION('Q', "(Hybrid Mass Cancel) Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones."),

    /**
     * Selective Liquidity Auto Purge Slap When Used Complex Mass Cancel Must Be N
     */
    SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP_WHEN_USED_COMPLEX_MASS_CANCEL_MUST_BE_N('S', "Selective Liquidity Auto Purge Slap When Used Complex Mass Cancel Must Be N");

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
            case 'Y' -> Optional.of(STANDARD_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES);
            case 'N' -> Optional.of(DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES);
            case 'Q' -> Optional.of(HYBRID_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION);
            case 'S' -> Optional.of(SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP_WHEN_USED_COMPLEX_MASS_CANCEL_MUST_BE_N);
            default -> Optional.empty();
        };
    }
}
