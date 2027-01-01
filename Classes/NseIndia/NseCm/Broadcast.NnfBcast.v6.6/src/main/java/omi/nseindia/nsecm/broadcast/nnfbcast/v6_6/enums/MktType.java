package omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

import java.util.Optional;

/**
 * Market type, five for Call Auction 1 and six for Call Auction 2.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MktType {

    /**
     * Call Auction One
     */
    CALL_AUCTION_ONE((short) 5, "Call Auction One"),

    /**
     * Call Auction Two
     */
    CALL_AUCTION_TWO((short) 6, "Call Auction Two");

    private final short wire;

    private final String description;

    MktType(short wire, String description) {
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
    public static Optional<MktType> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(CALL_AUCTION_ONE);
            case 6 -> Optional.of(CALL_AUCTION_TWO);
            default -> Optional.empty();
        };
    }
}
