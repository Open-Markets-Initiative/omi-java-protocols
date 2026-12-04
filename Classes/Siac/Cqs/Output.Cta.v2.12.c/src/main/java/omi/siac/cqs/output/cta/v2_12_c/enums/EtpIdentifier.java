package omi.siac.cqs.output.cta.v2_12_c.enums;

import java.util.Optional;

/**
 * Identifies whether the symbol is an ETP
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtpIdentifier {

    /**
     * Symbol Is Not An Etp
     */
    SYMBOL_IS_NOT_AN_ETP('0', "Symbol Is Not An Etp"),

    /**
     * Symbol Is An Etp
     */
    SYMBOL_IS_AN_ETP('1', "Symbol Is An Etp");

    private final char wire;

    private final String description;

    EtpIdentifier(char wire, String description) {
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
    public static Optional<EtpIdentifier> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(SYMBOL_IS_NOT_AN_ETP);
            case '1' -> Optional.of(SYMBOL_IS_AN_ETP);
            default -> Optional.empty();
        };
    }
}
