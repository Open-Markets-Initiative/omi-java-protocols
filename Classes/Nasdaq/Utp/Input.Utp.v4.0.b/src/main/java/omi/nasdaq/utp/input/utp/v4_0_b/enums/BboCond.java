package omi.nasdaq.utp.input.utp.v4_0_b.enums;

import java.util.Optional;

/**
 * BBO Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboCond {

    /**
     * Manual Ask Automated Bid
     */
    MANUAL_ASK_AUTOMATED_BID('A', "Manual Ask Automated Bid"),

    /**
     * Manual Bid Automated Ask
     */
    MANUAL_BID_AUTOMATED_ASK('B', "Manual Bid Automated Ask"),

    /**
     * Fast Trading
     */
    FAST_TRADING('F', "Fast Trading"),

    /**
     * Manual Bid And Ask
     */
    MANUAL_BID_AND_ASK('H', "Manual Bid And Ask"),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I', "Order Imbalance"),

    /**
     * Closed Quote
     */
    CLOSED_QUOTE('L', "Closed Quote"),

    /**
     * Non Firm Quote
     */
    NON_FIRM_QUOTE('N', "Non Firm Quote"),

    /**
     * Opening Quote Automated
     */
    OPENING_QUOTE_AUTOMATED('O', "Opening Quote Automated"),

    /**
     * Regular Two Sided Open Quote Automated
     */
    REGULAR_TWO_SIDED_OPEN_QUOTE_AUTOMATED('R', "Regular Two Sided Open Quote Automated");

    private final char wire;

    private final String description;

    BboCond(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<BboCond> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(MANUAL_ASK_AUTOMATED_BID);
            case 'B' -> Optional.of(MANUAL_BID_AUTOMATED_ASK);
            case 'F' -> Optional.of(FAST_TRADING);
            case 'H' -> Optional.of(MANUAL_BID_AND_ASK);
            case 'I' -> Optional.of(ORDER_IMBALANCE);
            case 'L' -> Optional.of(CLOSED_QUOTE);
            case 'N' -> Optional.of(NON_FIRM_QUOTE);
            case 'O' -> Optional.of(OPENING_QUOTE_AUTOMATED);
            case 'R' -> Optional.of(REGULAR_TWO_SIDED_OPEN_QUOTE_AUTOMATED);
            default -> Optional.empty();
        };
    }
}
