package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * The notification ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Notifid {

    /**
     * The retransmission with ID equal to retrID came to an end
     */
    RETRANSMISSION_ENDED((short) 6, "The retransmission with ID equal to retrID came to an end");

    private final short wire;

    private final String description;

    Notifid(short wire, String description) {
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
    public static Optional<Notifid> fromWire(short wire) {
        return wire == 6 ? Optional.of(RETRANSMISSION_ENDED) : Optional.empty();
    }
}
