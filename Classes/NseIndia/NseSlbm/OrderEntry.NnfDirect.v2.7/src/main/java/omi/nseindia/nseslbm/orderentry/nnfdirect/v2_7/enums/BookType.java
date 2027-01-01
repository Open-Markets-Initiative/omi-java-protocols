package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Type of order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Normal market
     */
    REGULAR_LOT_ORDER((short) 1, "Normal market"),

    /**
     * Normal market
     */
    SPECIAL_TERMS_ORDER((short) 2, "Normal market"),

    /**
     * Normal market
     */
    STOP_LOSS_ORDER((short) 3, "Normal market"),

    /**
     * Normal market
     */
    NEGOTIATED_ORDER((short) 4, "Normal market"),

    /**
     * Odd lot market
     */
    ODD_LOT_ORDER((short) 5, "Odd lot market"),

    /**
     * Spot market
     */
    SPOT_ORDER((short) 6, "Spot market"),

    /**
     * Auction market
     */
    AUCTION_ORDER((short) 7, "Auction market");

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
            case 4 -> Optional.of(NEGOTIATED_ORDER);
            case 5 -> Optional.of(ODD_LOT_ORDER);
            case 6 -> Optional.of(SPOT_ORDER);
            case 7 -> Optional.of(AUCTION_ORDER);
            default -> Optional.empty();
        };
    }
}
