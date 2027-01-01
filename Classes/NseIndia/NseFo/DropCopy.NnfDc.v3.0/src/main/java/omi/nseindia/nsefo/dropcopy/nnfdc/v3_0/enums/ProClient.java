package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Whether the order is a client, broker or warehousing order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClient {

    /**
     * Clients Order
     */
    CLIENTS_ORDER((short) 1, "Clients Order"),

    /**
     * Brokers Order
     */
    BROKERS_ORDER((short) 2, "Brokers Order"),

    /**
     * Warehousing Order
     */
    WAREHOUSING_ORDER((short) 4, "Warehousing Order");

    private final short wire;

    private final String description;

    ProClient(short wire, String description) {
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
    public static Optional<ProClient> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CLIENTS_ORDER);
            case 2 -> Optional.of(BROKERS_ORDER);
            case 4 -> Optional.of(WAREHOUSING_ORDER);
            default -> Optional.empty();
        };
    }
}
