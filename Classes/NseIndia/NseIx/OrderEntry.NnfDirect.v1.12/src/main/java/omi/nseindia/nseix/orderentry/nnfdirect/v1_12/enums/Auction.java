package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Status of the auction market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Auction {

    /**
     * Preopen
     */
    PREOPEN((short) 0, "Preopen"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Closed
     */
    CLOSED((short) 2, "Closed"),

    /**
     * Preopen End
     */
    PREOPEN_END((short) 3, "Preopen End"),

    /**
     * Pre Close
     */
    PRE_CLOSE((short) 4, "Pre Close"),

    /**
     * Pre Close End
     */
    PRE_CLOSE_END((short) 5, "Pre Close End");

    private final short wire;

    private final String description;

    Auction(short wire, String description) {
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
    public static Optional<Auction> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PREOPEN);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSED);
            case 3 -> Optional.of(PREOPEN_END);
            case 4 -> Optional.of(PRE_CLOSE);
            case 5 -> Optional.of(PRE_CLOSE_END);
            default -> Optional.empty();
        };
    }
}
