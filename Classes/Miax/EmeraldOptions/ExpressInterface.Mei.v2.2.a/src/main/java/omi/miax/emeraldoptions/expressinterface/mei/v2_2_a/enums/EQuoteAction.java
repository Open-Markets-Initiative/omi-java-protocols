package omi.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

import java.util.Optional;

/**
 * eQuote Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteAction {

    /**
     * New eQuote / New complex eQuote
     */
    NEW_E_QUOTE('N', "New eQuote / New complex eQuote"),

    /**
     * Cancel eQuote / Cancel pending complex eQuote
     */
    CANCEL_E_QUOTE('C', "Cancel eQuote / Cancel pending complex eQuote"),

    /**
     * Replace eQuote / Replace complex eQuote
     */
    REPLACE_E_QUOTE('R', "Replace eQuote / Replace complex eQuote");

    private final char wire;

    private final String description;

    EQuoteAction(char wire, String description) {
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
    public static Optional<EQuoteAction> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW_E_QUOTE);
            case 'C' -> Optional.of(CANCEL_E_QUOTE);
            case 'R' -> Optional.of(REPLACE_E_QUOTE);
            default -> Optional.empty();
        };
    }
}
