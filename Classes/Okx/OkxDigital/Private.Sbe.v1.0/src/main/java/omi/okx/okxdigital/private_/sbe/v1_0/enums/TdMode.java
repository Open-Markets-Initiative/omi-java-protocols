package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * tdMode
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TdMode {

    /**
     * CASH
     */
    CASH((byte) 1, "CASH"),

    /**
     * CROSS
     */
    CROSS((byte) 2, "CROSS"),

    /**
     * ISOLATED
     */
    ISOLATED((byte) 3, "ISOLATED"),

    /**
     * SPOT_ISOLATED
     */
    SPOT_ISOLATED((byte) 4, "SPOT_ISOLATED");

    private final byte wire;

    private final String description;

    TdMode(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<TdMode> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(CASH);
            case 2 -> Optional.of(CROSS);
            case 3 -> Optional.of(ISOLATED);
            case 4 -> Optional.of(SPOT_ISOLATED);
            default -> Optional.empty();
        };
    }
}
