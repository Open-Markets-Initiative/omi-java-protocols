package omi.nasdaq.utp.input.utp.v4_0_c.enums;

import java.util.Optional;

/**
 * Reversal Indicator (Y/N)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reversal {

    /**
     * Transaction Represents A Reversal
     */
    TRANSACTION_REPRESENTS_A_REVERSAL('Y', "Transaction Represents A Reversal"),

    /**
     * Transaction Does Not Represent A Reversal
     */
    TRANSACTION_DOES_NOT_REPRESENT_A_REVERSAL('N', "Transaction Does Not Represent A Reversal");

    private final char wire;

    private final String description;

    Reversal(char wire, String description) {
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
    public static Optional<Reversal> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(TRANSACTION_REPRESENTS_A_REVERSAL);
            case 'N' -> Optional.of(TRANSACTION_DOES_NOT_REPRESENT_A_REVERSAL);
            default -> Optional.empty();
        };
    }
}
