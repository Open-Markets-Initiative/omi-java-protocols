package omi.euronext.optiq.orderentrygateway.sbe.v6_70.enums;

import java.util.Optional;

/**
 * collarRejType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CollarRejType {

    /**
     * Low_dynamic_collar
     */
    LOW_DYNAMIC_COLLAR((short) 1, "Low_dynamic_collar"),

    /**
     * High_dynamic_collar
     */
    HIGH_DYNAMIC_COLLAR((short) 2, "High_dynamic_collar"),

    /**
     * Low_static_collar
     */
    LOW_STATIC_COLLAR((short) 3, "Low_static_collar"),

    /**
     * High_static_collar
     */
    HIGH_STATIC_COLLAR((short) 4, "High_static_collar"),

    /**
     * collarRejType
     */
    NO_VALUE((short) 255, "collarRejType");

    private final short wire;

    private final String description;

    CollarRejType(short wire, String description) {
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
    public static Optional<CollarRejType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LOW_DYNAMIC_COLLAR);
            case 2 -> Optional.of(HIGH_DYNAMIC_COLLAR);
            case 3 -> Optional.of(LOW_STATIC_COLLAR);
            case 4 -> Optional.of(HIGH_STATIC_COLLAR);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
