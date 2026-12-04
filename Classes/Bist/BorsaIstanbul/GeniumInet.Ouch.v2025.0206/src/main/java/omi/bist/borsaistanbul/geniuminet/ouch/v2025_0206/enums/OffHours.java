package omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

import java.util.Optional;

/**
 * Off-hours indicator. Used by the derivatives market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OffHours {

    /**
     * Normal Hours
     */
    NORMAL_HOURS((short) 0, "Normal Hours"),

    /**
     * Off Hour Orders
     */
    OFF_HOUR_ORDERS((short) 1, "Off Hour Orders");

    private final short wire;

    private final String description;

    OffHours(short wire, String description) {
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
    public static Optional<OffHours> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL_HOURS);
            case 1 -> Optional.of(OFF_HOUR_ORDERS);
            default -> Optional.empty();
        };
    }
}
