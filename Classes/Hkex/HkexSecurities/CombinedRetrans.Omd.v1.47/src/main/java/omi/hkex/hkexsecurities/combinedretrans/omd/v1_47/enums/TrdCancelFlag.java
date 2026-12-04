package omi.hkex.hkexsecurities.combinedretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Indicates that a trade covered in the original Trade Ticker has been cancelled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrdCancelFlag {

    /**
     * Cancelled
     */
    CANCELLED('Y', "Cancelled"),

    /**
     * Not Cancelled
     */
    NOT_CANCELLED('N', "Not Cancelled");

    private final char wire;

    private final String description;

    TrdCancelFlag(char wire, String description) {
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
    public static Optional<TrdCancelFlag> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(CANCELLED);
            case 'N' -> Optional.of(NOT_CANCELLED);
            default -> Optional.empty();
        };
    }
}
