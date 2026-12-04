package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * state
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * CANCELED
     */
    CANCELED((byte) 2, "CANCELED"),

    /**
     * LIVE
     */
    LIVE((byte) 3, "LIVE"),

    /**
     * PARTIALLY_FILLED
     */
    PARTIALLY_FILLED((byte) 4, "PARTIALLY_FILLED"),

    /**
     * FILLED
     */
    FILLED((byte) 5, "FILLED"),

    /**
     * MMP_CANCELED
     */
    MMP_CANCELED((byte) 6, "MMP_CANCELED");

    private final byte wire;

    private final String description;

    State(byte wire, String description) {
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
    public static Optional<State> fromWire(byte wire) {
        return switch (wire) {
            case 2 -> Optional.of(CANCELED);
            case 3 -> Optional.of(LIVE);
            case 4 -> Optional.of(PARTIALLY_FILLED);
            case 5 -> Optional.of(FILLED);
            case 6 -> Optional.of(MMP_CANCELED);
            default -> Optional.empty();
        };
    }
}
