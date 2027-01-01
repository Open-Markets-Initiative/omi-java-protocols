package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

import java.util.Optional;

/**
 * Status of the auction market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PlMarketStatusAuction {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 0, "Pre Open"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Closed
     */
    CLOSED((short) 2, "Closed"),

    /**
     * Pre Open Ended
     */
    PRE_OPEN_ENDED((short) 3, "Pre Open Ended"),

    /**
     * Postclose
     */
    POSTCLOSE((short) 4, "Postclose");

    private final short wire;

    private final String description;

    PlMarketStatusAuction(short wire, String description) {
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
    public static Optional<PlMarketStatusAuction> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PRE_OPEN);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSED);
            case 3 -> Optional.of(PRE_OPEN_ENDED);
            case 4 -> Optional.of(POSTCLOSE);
            default -> Optional.empty();
        };
    }
}
