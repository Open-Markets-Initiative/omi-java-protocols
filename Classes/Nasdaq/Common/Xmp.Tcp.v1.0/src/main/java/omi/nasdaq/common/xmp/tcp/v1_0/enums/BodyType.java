package omi.nasdaq.common.xmp.tcp.v1_0.enums;

import java.util.Optional;

/**
 * Code identifying the body content carried by this frame
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BodyType {

    /**
     * Xmp frame body carrying one TIP tagged text message
     */
    TIP_DATA_PACKET((short) 5, "Xmp frame body carrying one TIP tagged text message");

    private final short wire;

    private final String description;

    BodyType(short wire, String description) {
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
    public static Optional<BodyType> fromWire(short wire) {
        return wire == 5 ? Optional.of(TIP_DATA_PACKET) : Optional.empty();
    }
}
