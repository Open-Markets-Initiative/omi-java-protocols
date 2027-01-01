package omi.eurex.t7.eti.fbe.v14_1.enums;

import java.util.Optional;

/**
 * Defines the SessionSubMode values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionSubMode {

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION((short) 0, "Regular Trading Session"),

    /**
     * Regular Back Office Session
     */
    REGULAR_BACK_OFFICE_SESSION((short) 2, "Regular Back Office Session"),

    /**
     * Sponsored Access Trading Session
     */
    SPONSORED_ACCESS_TRADING_SESSION((short) 4, "Sponsored Access Trading Session"),

    /**
     * Sponsored Access Back Office Session
     */
    SPONSORED_ACCESS_BACK_OFFICE_SESSION((short) 5, "Sponsored Access Back Office Session"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    SessionSubMode(short wire, String description) {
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
    public static Optional<SessionSubMode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(REGULAR_TRADING_SESSION);
            case 2 -> Optional.of(REGULAR_BACK_OFFICE_SESSION);
            case 4 -> Optional.of(SPONSORED_ACCESS_TRADING_SESSION);
            case 5 -> Optional.of(SPONSORED_ACCESS_BACK_OFFICE_SESSION);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
