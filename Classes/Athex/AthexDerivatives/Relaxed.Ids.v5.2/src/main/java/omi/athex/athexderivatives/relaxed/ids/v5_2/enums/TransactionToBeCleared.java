package omi.athex.athexderivatives.relaxed.ids.v5_2.enums;

import java.util.Optional;

/**
 * Whether the transaction is to be cleared
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionToBeCleared {

    /**
     * False
     */
    FALSE('0', "False"),

    /**
     * True
     */
    TRUE('1', "True");

    private final char wire;

    private final String description;

    TransactionToBeCleared(char wire, String description) {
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
    public static Optional<TransactionToBeCleared> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(FALSE);
            case '1' -> Optional.of(TRUE);
            default -> Optional.empty();
        };
    }
}
