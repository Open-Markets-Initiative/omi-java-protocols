package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Whether the order is a client's, a broker's or a warehousing order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClient {

    /**
     * Client's order
     */
    CLIENT((short) 1, "Client's order"),

    /**
     * Broker's order
     */
    BROKER((short) 2, "Broker's order"),

    /**
     * Warehousing order
     */
    WAREHOUSING((short) 4, "Warehousing order");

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
            case 1 -> Optional.of(CLIENT);
            case 2 -> Optional.of(BROKER);
            case 4 -> Optional.of(WAREHOUSING);
            default -> Optional.empty();
        };
    }
}
