package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums;

import java.util.Optional;

/**
 * This field should contain the type of order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Regular Lot Order, in the Normal Market
     */
    REGULAR_LOT_ORDER((short) 1, "Regular Lot Order, in the Normal Market"),

    /**
     * Special Terms Order, in the Normal Market
     */
    SPECIAL_TERMS_ORDER((short) 2, "Special Terms Order, in the Normal Market"),

    /**
     * Stop Loss Order, in the Normal Market
     */
    STOP_LOSS_ORDER((short) 3, "Stop Loss Order, in the Normal Market"),

    /**
     * Auction Order, in the Auction Market
     */
    AUCTION_ORDER((short) 7, "Auction Order, in the Auction Market");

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
            case 3 -> Optional.of(STOP_LOSS_ORDER);
            case 7 -> Optional.of(AUCTION_ORDER);
            default -> Optional.empty();
        };
    }
}
