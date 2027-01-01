package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Whether the turnover limit is about to be exceeded or exceeded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WarningType {

    /**
     * Turnover limit is about to exceed
     */
    LIMIT_ABOUT_TO_EXCEED((short) 1, "Turnover limit is about to exceed"),

    /**
     * Turnover limit is exceeded and the broker is deactivated
     */
    LIMIT_EXCEEDED((short) 2, "Turnover limit is exceeded and the broker is deactivated");

    private final short wire;

    private final String description;

    WarningType(short wire, String description) {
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
    public static Optional<WarningType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIMIT_ABOUT_TO_EXCEED);
            case 2 -> Optional.of(LIMIT_EXCEEDED);
            default -> Optional.empty();
        };
    }
}
