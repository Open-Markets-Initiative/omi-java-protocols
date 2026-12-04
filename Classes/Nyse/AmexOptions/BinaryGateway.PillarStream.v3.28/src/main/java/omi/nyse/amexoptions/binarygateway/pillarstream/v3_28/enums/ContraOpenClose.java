package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Contra side open/close indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraOpenClose {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Close
     */
    CLOSE((short) 2, "Close");

    private final short wire;

    private final String description;

    ContraOpenClose(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<ContraOpenClose> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSE);
            default -> Optional.empty();
        };
    }
}
