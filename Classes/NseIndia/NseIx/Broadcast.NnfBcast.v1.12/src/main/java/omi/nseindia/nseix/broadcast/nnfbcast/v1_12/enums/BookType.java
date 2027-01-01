package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

import java.util.Optional;

/**
 * Type of order of the underlying asset
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Regular Lot Order
     */
    REGULAR_LOT_ORDER((short) 1, "Regular Lot Order"),

    /**
     * Special Terms Order
     */
    SPECIAL_TERMS_ORDER((short) 2, "Special Terms Order"),

    /**
     * Stop Loss Or Mit Order
     */
    STOP_LOSS_OR_MIT_ORDER((short) 3, "Stop Loss Or Mit Order"),

    /**
     * Negotiated Order Or Nlt
     */
    NEGOTIATED_ORDER_OR_NLT((short) 4, "Negotiated Order Or Nlt"),

    /**
     * Not used
     */
    ODD_LOT_ORDER((short) 5, "Not used"),

    /**
     * Not used
     */
    SPOT_ORDER((short) 6, "Not used"),

    /**
     * Not used
     */
    AUCTION_ORDER((short) 7, "Not used");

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
            case 3 -> Optional.of(STOP_LOSS_OR_MIT_ORDER);
            case 4 -> Optional.of(NEGOTIATED_ORDER_OR_NLT);
            case 5 -> Optional.of(ODD_LOT_ORDER);
            case 6 -> Optional.of(SPOT_ORDER);
            case 7 -> Optional.of(AUCTION_ORDER);
            default -> Optional.empty();
        };
    }
}
