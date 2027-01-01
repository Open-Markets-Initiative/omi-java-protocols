package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums;

import java.util.Optional;

/**
 * Status of the auction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * The auction was initiated by a trader and is pending approval
     */
    AUCTION_PENDING_APPROVAL((short) 1, "The auction was initiated by a trader and is pending approval"),

    /**
     * An auction in the security is already going on, so this one is pending
     */
    AUCTION_PENDING((short) 2, "An auction in the security is already going on, so this one is pending"),

    /**
     * The auction has been initiated
     */
    OPEN_COMPETITOR_PERIOD((short) 3, "The auction has been initiated"),

    /**
     * The auction has entered its solicitor period
     */
    OPEN_SOLICITOR_PERIOD((short) 4, "The auction has entered its solicitor period"),

    /**
     * The solicitor period has ended and auction orders are matching
     */
    AUCTION_MATCHING((short) 5, "The solicitor period has ended and auction orders are matching"),

    /**
     * Matching is done and auction trades are generated
     */
    AUCTION_FINISHED((short) 6, "Matching is done and auction trades are generated"),

    /**
     * The auction was cancelled by Nse Control
     */
    AUCTION_CANCELLED((short) 7, "The auction was cancelled by Nse Control");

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
