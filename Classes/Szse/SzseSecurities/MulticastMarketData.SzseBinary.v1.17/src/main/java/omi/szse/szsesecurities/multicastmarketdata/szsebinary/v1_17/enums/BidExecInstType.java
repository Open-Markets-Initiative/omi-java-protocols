package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Bid transaction method
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BidExecInstType {

    /**
     * Single Subject Winning The Bid
     */
    SINGLE_SUBJECT_WINNING_THE_BID(1, "Single Subject Winning The Bid"),

    /**
     * Multiple Subjects Single Price Winning The Bid
     */
    MULTIPLE_SUBJECTS_SINGLE_PRICE_WINNING_THE_BID(2, "Multiple Subjects Single Price Winning The Bid"),

    /**
     * Multiple Subjects Multiple Price Winning The Bid
     */
    MULTIPLE_SUBJECTS_MULTIPLE_PRICE_WINNING_THE_BID(3, "Multiple Subjects Multiple Price Winning The Bid");

    private final int wire;

    private final String description;

    BidExecInstType(int wire, String description) {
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
    public static Optional<BidExecInstType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(SINGLE_SUBJECT_WINNING_THE_BID);
            case 2 -> Optional.of(MULTIPLE_SUBJECTS_SINGLE_PRICE_WINNING_THE_BID);
            case 3 -> Optional.of(MULTIPLE_SUBJECTS_MULTIPLE_PRICE_WINNING_THE_BID);
            default -> Optional.empty();
        };
    }
}
