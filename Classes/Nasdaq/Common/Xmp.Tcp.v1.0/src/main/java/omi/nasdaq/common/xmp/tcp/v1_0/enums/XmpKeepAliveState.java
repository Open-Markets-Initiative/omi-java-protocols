package omi.nasdaq.common.xmp.tcp.v1_0.enums;

import java.util.Optional;

/**
 * Turns keep alive handling on or off
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum XmpKeepAliveState {

    /**
     * Keep alive handling off
     */
    OFF((short) 0, "Keep alive handling off"),

    /**
     * Keep alive handling on
     */
    ON((short) 1, "Keep alive handling on");

    private final short wire;

    private final String description;

    XmpKeepAliveState(short wire, String description) {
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
    public static Optional<XmpKeepAliveState> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OFF);
            case 1 -> Optional.of(ON);
            default -> Optional.empty();
        };
    }
}
