package omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.enums;

import java.util.Optional;

/**
 * Book the orders belong to
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Normal Market
     */
    REGULAR_LOT_ORDER((short) 1, "Normal Market"),

    /**
     * Normal Market
     */
    SPECIAL_TERMS_ORDER((short) 2, "Normal Market"),

    /**
     * Normal Market
     */
    STOP_LOSS_MIT_ORDER((short) 3, "Normal Market"),

    /**
     * Normal Market, not used
     */
    NEGOTIATED_ORDER((short) 4, "Normal Market, not used"),

    /**
     * Odd Lot Market, not used
     */
    ODD_LOT_ORDER((short) 5, "Odd Lot Market, not used"),

    /**
     * Spot Market, not used
     */
    SPOT_ORDER((short) 6, "Spot Market, not used"),

    /**
     * Auction Market, not used
     */
    AUCTION_ORDER((short) 7, "Auction Market, not used");

    private final short wire;

    private final String description;

    BookType(short wire, String description) {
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
    public static Optional<BookType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(REGULAR_LOT_ORDER);
            case 2 -> Optional.of(SPECIAL_TERMS_ORDER);
            case 3 -> Optional.of(STOP_LOSS_MIT_ORDER);
            case 4 -> Optional.of(NEGOTIATED_ORDER);
            case 5 -> Optional.of(ODD_LOT_ORDER);
            case 6 -> Optional.of(SPOT_ORDER);
            case 7 -> Optional.of(AUCTION_ORDER);
            default -> Optional.empty();
        };
    }
}
