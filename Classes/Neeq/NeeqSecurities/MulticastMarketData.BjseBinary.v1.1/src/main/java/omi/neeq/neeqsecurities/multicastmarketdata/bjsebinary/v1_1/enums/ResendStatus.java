package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Retransmission status, effective only on the gateway reply
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResendStatus {

    /**
     * Complete
     */
    COMPLETE((short) 1, "Complete"),

    /**
     * Some of the requested data was not returned
     */
    PARTIALLY_COMPLETE((short) 2, "Some of the requested data was not returned"),

    /**
     * No Permission
     */
    NO_PERMISSION((short) 3, "No Permission"),

    /**
     * Data Unavailable
     */
    DATA_UNAVAILABLE((short) 4, "Data Unavailable");

    private final short wire;

    private final String description;

    ResendStatus(short wire, String description) {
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
    public static Optional<ResendStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(COMPLETE);
            case 2 -> Optional.of(PARTIALLY_COMPLETE);
            case 3 -> Optional.of(NO_PERMISSION);
            case 4 -> Optional.of(DATA_UNAVAILABLE);
            default -> Optional.empty();
        };
    }
}
