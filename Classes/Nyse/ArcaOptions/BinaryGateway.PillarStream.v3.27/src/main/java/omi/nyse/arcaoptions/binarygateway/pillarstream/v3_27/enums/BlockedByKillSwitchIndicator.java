package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Indicates kill-switch blocking status.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BlockedByKillSwitchIndicator {

    /**
     * Not Blocked by Kill Switch
     */
    NOT_BLOCKED_BY_KILL_SWITCH((short) 0, "Not Blocked by Kill Switch"),

    /**
     * Blocked by Kill Switch
     */
    BLOCKED_BY_KILL_SWITCH((short) 1, "Blocked by Kill Switch");

    private final short wire;

    private final String description;

    BlockedByKillSwitchIndicator(short wire, String description) {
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
    public static Optional<BlockedByKillSwitchIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_BLOCKED_BY_KILL_SWITCH);
            case 1 -> Optional.of(BLOCKED_BY_KILL_SWITCH);
            default -> Optional.empty();
        };
    }
}
