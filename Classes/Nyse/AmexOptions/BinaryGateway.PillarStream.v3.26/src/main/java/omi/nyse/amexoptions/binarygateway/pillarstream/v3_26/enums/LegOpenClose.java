package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Per-leg open or close indicators for complex orders only
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum LegOpenClose {

    /**
     * Open
     */
    OPEN(0x0L, "Open"),

    /**
     * Close
     */
    CLOSE(0x1L, "Close");

    private final long wire;

    private final String description;

    LegOpenClose(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<LegOpenClose> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(OPEN);
        }
        if (wire == 1L) {
            return Optional.of(CLOSE);
        }
        return Optional.empty();
    }
}
