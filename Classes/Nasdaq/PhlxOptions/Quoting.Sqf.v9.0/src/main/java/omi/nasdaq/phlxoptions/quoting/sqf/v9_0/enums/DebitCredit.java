package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * Indicates whether the specified sweep price is debit or credit: D=Sweep Price is Debit, C=Sweep Price is Credit, space=Sweep Price is 0.0
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DebitCredit {

    /**
     * Sweep Price is Debit
     */
    DEBIT('D', "Sweep Price is Debit"),

    /**
     * Sweep Price is Credit
     */
    CREDIT('C', "Sweep Price is Credit"),

    /**
     * Sweep Price is 0.0
     */
    ZERO(' ', "Sweep Price is 0.0");

    private final char wire;

    private final String description;

    DebitCredit(char wire, String description) {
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
    public static Optional<DebitCredit> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DEBIT);
            case 'C' -> Optional.of(CREDIT);
            case ' ' -> Optional.of(ZERO);
            default -> Optional.empty();
        };
    }
}
