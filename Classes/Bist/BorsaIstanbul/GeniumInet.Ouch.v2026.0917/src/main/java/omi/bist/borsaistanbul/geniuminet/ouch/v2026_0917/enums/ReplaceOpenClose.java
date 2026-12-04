package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Position update for the account
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReplaceOpenClose {

    /**
     * No Change
     */
    NO_CHANGE((short) 0, "No Change"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Close Net
     */
    CLOSE_NET((short) 2, "Close Net"),

    /**
     * Default for the account
     */
    DEFAULT((short) 4, "Default for the account");

    private final short wire;

    private final String description;

    ReplaceOpenClose(short wire, String description) {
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
    public static Optional<ReplaceOpenClose> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_CHANGE);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSE_NET);
            case 4 -> Optional.of(DEFAULT);
            default -> Optional.empty();
        };
    }
}
