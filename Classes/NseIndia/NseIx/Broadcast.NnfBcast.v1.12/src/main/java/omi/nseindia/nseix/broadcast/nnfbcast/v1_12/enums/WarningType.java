package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

import java.util.Optional;

/**
 * Whether the turnover limit is about to exceed or has exceeded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WarningType {

    /**
     * Turnover Limit About To Exceed
     */
    TURNOVER_LIMIT_ABOUT_TO_EXCEED((short) 1, "Turnover Limit About To Exceed"),

    /**
     * The broker has been deactivated
     */
    TURNOVER_LIMIT_EXCEEDED((short) 2, "The broker has been deactivated");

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
            case 1 -> Optional.of(TURNOVER_LIMIT_ABOUT_TO_EXCEED);
            case 2 -> Optional.of(TURNOVER_LIMIT_EXCEEDED);
            default -> Optional.empty();
        };
    }
}
