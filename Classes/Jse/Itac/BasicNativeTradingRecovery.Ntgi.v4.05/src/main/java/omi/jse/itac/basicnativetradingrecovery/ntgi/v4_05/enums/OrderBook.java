package omi.jse.itac.basicnativetradingrecovery.ntgi.v4_05.enums;

import java.util.Optional;

/**
 * Order book the order belongs to
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderBook {

    /**
     * Regular
     */
    REGULAR((short) 1, "Regular");

    private final short wire;

    private final String description;

    OrderBook(short wire, String description) {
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
    public static Optional<OrderBook> fromWire(short wire) {
        return wire == 1 ? Optional.of(REGULAR) : Optional.empty();
    }
}
