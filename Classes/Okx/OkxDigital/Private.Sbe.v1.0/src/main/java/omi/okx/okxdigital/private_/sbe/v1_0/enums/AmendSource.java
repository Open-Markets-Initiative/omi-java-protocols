package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * amendSource
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AmendSource {

    /**
     * USER_AMENDMENT
     */
    USER_AMENDMENT((byte) 1, "USER_AMENDMENT"),

    /**
     * USER_AMENDMENT_REDUCE_ONLY_ADJUSTED
     */
    USER_AMENDMENT_REDUCE_ONLY_ADJUSTED((byte) 2, "USER_AMENDMENT_REDUCE_ONLY_ADJUSTED"),

    /**
     * SYSTEM_REDUCE_ONLY_ADJUSTMENT
     */
    SYSTEM_REDUCE_ONLY_ADJUSTMENT((byte) 4, "SYSTEM_REDUCE_ONLY_ADJUSTMENT"),

    /**
     * OPTION_PX_FOLLOW_UP_AMENDMENT
     */
    OPTION_PX_FOLLOW_UP_AMENDMENT((byte) 5, "OPTION_PX_FOLLOW_UP_AMENDMENT"),

    /**
     * amendSource
     */
    NO_VALUE((byte) -128, "amendSource");

    private final byte wire;

    private final String description;

    AmendSource(byte wire, String description) {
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
    public static Optional<AmendSource> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(USER_AMENDMENT);
            case 2 -> Optional.of(USER_AMENDMENT_REDUCE_ONLY_ADJUSTED);
            case 4 -> Optional.of(SYSTEM_REDUCE_ONLY_ADJUSTMENT);
            case 5 -> Optional.of(OPTION_PX_FOLLOW_UP_AMENDMENT);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
