package omi.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

import java.util.Optional;

/**
 * eQuote Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteAction {

    /**
     * New E Quote
     */
    NEW_E_QUOTE('N', "New E Quote"),

    /**
     * Cancel E Quote
     */
    CANCEL_E_QUOTE('C', "Cancel E Quote"),

    /**
     * Replace E Quote
     */
    REPLACE_E_QUOTE('R', "Replace E Quote");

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
