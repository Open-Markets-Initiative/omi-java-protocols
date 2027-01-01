package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Cancel on logout status to be set
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ColUserBit {

    /**
     * Disable Col Status
     */
    DISABLE_COL_STATUS('0', "Disable Col Status"),

    /**
     * Enable Col Status
     */
    ENABLE_COL_STATUS('1', "Enable Col Status");

    private final char wire;

    private final String description;

    ColUserBit(char wire, String description) {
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
    public static Optional<ColUserBit> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(DISABLE_COL_STATUS);
            case '1' -> Optional.of(ENABLE_COL_STATUS);
            default -> Optional.empty();
        };
    }
}
