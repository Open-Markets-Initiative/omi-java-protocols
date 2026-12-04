package omi.iex.iexoptions.marketdata.sbe.v1_04.enums;

import java.util.Optional;

/**
 * modFlag
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ModFlag {

    /**
     * ResetPriority
     */
    RESET_PRIORITY((byte) 0, "ResetPriority"),

    /**
     * MaintainPriority
     */
    MAINTAIN_PRIORITY((byte) 1, "MaintainPriority");

    private final byte wire;

    private final String description;

    ModFlag(byte wire, String description) {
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
    public static Optional<ModFlag> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(RESET_PRIORITY);
            case 1 -> Optional.of(MAINTAIN_PRIORITY);
            default -> Optional.empty();
        };
    }
}
