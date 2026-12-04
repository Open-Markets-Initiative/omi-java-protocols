package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * ListOrderStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ListOrderStatus {

    /**
     * Executing
     */
    EXECUTING((short) 3, "Executing"),

    /**
     * AllDone
     */
    ALL_DONE((short) 6, "AllDone"),

    /**
     * Reject
     */
    REJECT((short) 7, "Reject"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable");

    private final short wire;

    private final String description;

    ListOrderStatus(short wire, String description) {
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
    public static Optional<ListOrderStatus> fromWire(short wire) {
        return switch (wire) {
            case 3 -> Optional.of(EXECUTING);
            case 6 -> Optional.of(ALL_DONE);
            case 7 -> Optional.of(REJECT);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
