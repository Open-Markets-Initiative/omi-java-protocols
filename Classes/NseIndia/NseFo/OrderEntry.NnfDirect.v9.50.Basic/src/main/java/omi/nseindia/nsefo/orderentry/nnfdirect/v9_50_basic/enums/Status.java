package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

import java.util.Optional;

/**
 * Status of the security in this market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Only for Normal market
     */
    PRE_OPEN((short) 1, "Only for Normal market"),

    /**
     * Open
     */
    OPEN((short) 2, "Open"),

    /**
     * Suspended
     */
    SUSPENDED((short) 3, "Suspended"),

    /**
     * Pre Open Extended
     */
    PRE_OPEN_EXTENDED((short) 4, "Pre Open Extended"),

    /**
     * Stock Open With Market
     */
    STOCK_OPEN_WITH_MARKET((short) 5, "Stock Open With Market"),

    /**
     * Price Discovery
     */
    PRICE_DISCOVERY((short) 6, "Price Discovery");

    private final short wire;

    private final String description;

    Status(short wire, String description) {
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
    public static Optional<Status> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRE_OPEN);
            case 2 -> Optional.of(OPEN);
            case 3 -> Optional.of(SUSPENDED);
            case 4 -> Optional.of(PRE_OPEN_EXTENDED);
            case 5 -> Optional.of(STOCK_OPEN_WITH_MARKET);
            case 6 -> Optional.of(PRICE_DISCOVERY);
            default -> Optional.empty();
        };
    }
}
