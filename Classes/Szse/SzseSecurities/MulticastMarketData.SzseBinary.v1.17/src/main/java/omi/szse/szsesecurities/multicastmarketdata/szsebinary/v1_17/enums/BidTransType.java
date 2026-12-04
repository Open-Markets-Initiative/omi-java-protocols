package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Bid transaction type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BidTransType {

    /**
     * Bid Reservation Declaration
     */
    BID_RESERVATION_DECLARATION(1, "Bid Reservation Declaration"),

    /**
     * Bid Initiation Declaration
     */
    BID_INITIATION_DECLARATION(2, "Bid Initiation Declaration"),

    /**
     * Bid Price Declaration
     */
    BID_PRICE_DECLARATION(3, "Bid Price Declaration");

    private final int wire;

    private final String description;

    BidTransType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<BidTransType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(BID_RESERVATION_DECLARATION);
            case 2 -> Optional.of(BID_INITIATION_DECLARATION);
            case 3 -> Optional.of(BID_PRICE_DECLARATION);
            default -> Optional.empty();
        };
    }
}
