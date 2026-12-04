package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * amendResult
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AmendResult {

    /**
     * FAILED
     */
    FAILED((byte) -1, "FAILED"),

    /**
     * SUCCESS
     */
    SUCCESS((byte) 0, "SUCCESS"),

    /**
     * AUTO_CANCELED
     */
    AUTO_CANCELED((byte) 1, "AUTO_CANCELED"),

    /**
     * AUTO_AMENDED
     */
    AUTO_AMENDED((byte) 2, "AUTO_AMENDED"),

    /**
     * amendResult
     */
    NO_VALUE((byte) -128, "amendResult");

    private final byte wire;

    private final String description;

    AmendResult(byte wire, String description) {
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
    public static Optional<AmendResult> fromWire(byte wire) {
        return switch (wire) {
            case -1 -> Optional.of(FAILED);
            case 0 -> Optional.of(SUCCESS);
            case 1 -> Optional.of(AUTO_CANCELED);
            case 2 -> Optional.of(AUTO_AMENDED);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
