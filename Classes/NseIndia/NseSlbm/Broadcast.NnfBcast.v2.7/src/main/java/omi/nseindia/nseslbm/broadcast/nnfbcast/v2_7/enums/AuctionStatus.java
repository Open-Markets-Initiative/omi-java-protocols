package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Status of the auction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * AUCTION_PENDING_APPROVAL
     */
    AUCTION_PENDING_APPROVAL((short) 1, "AUCTION_PENDING_APPROVAL"),

    /**
     * AUCTION_PENDING
     */
    AUCTION_PENDING((short) 2, "AUCTION_PENDING"),

    /**
     * OPEN_COMPETITIOR_PERIOD
     */
    OPEN_COMPETITOR_PERIOD((short) 3, "OPEN_COMPETITIOR_PERIOD"),

    /**
     * OPEN_SOLICITOR_PERIOD
     */
    OPEN_SOLICITOR_PERIOD((short) 4, "OPEN_SOLICITOR_PERIOD"),

    /**
     * AUCTION_MATCHING
     */
    AUCTION_MATCHING((short) 5, "AUCTION_MATCHING"),

    /**
     * AUCTION_FINISHED
     */
    AUCTION_FINISHED((short) 6, "AUCTION_FINISHED"),

    /**
     * AUCTION_CXLED
     */
    AUCTION_CANCELLED((short) 7, "AUCTION_CXLED");

    private final short wire;

    private final String description;

    AuctionStatus(short wire, String description) {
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
    public static Optional<AuctionStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(AUCTION_PENDING_APPROVAL);
            case 2 -> Optional.of(AUCTION_PENDING);
            case 3 -> Optional.of(OPEN_COMPETITOR_PERIOD);
            case 4 -> Optional.of(OPEN_SOLICITOR_PERIOD);
            case 5 -> Optional.of(AUCTION_MATCHING);
            case 6 -> Optional.of(AUCTION_FINISHED);
            case 7 -> Optional.of(AUCTION_CANCELLED);
            default -> Optional.empty();
        };
    }
}
