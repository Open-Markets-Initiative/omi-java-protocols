package omi.siac.cqs.output.cta.v2_12_c.enums;

import java.util.Optional;

/**
 * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearPriorOddLotQuotes {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable"),

    /**
     * Clear All Previous Odd Lot Bids
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS('B', "Clear All Previous Odd Lot Bids"),

    /**
     * Clear All Previous Odd Lot Offers
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_OFFERS('S', "Clear All Previous Odd Lot Offers"),

    /**
     * Clear All Previous Odd Lot Bids And Offers
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS_AND_OFFERS('X', "Clear All Previous Odd Lot Bids And Offers");

    private final char wire;

    private final String description;

    ClearPriorOddLotQuotes(char wire, String description) {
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
    public static Optional<ClearPriorOddLotQuotes> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case 'B' -> Optional.of(CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS);
            case 'S' -> Optional.of(CLEAR_ALL_PREVIOUS_ODD_LOT_OFFERS);
            case 'X' -> Optional.of(CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS_AND_OFFERS);
            default -> Optional.empty();
        };
    }
}
