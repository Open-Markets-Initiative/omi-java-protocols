package omi.flyweights.siac.cqs.output.cta.v2_12_b.enums;

/**
 * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearPriorOddLotQuotes {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Clear All Previous Odd Lot Bids
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS('B'),

    /**
     * Clear All Previous Odd Lot Offers
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_OFFERS('S'),

    /**
     * Clear All Previous Odd Lot Bids And Offers
     */
    CLEAR_ALL_PREVIOUS_ODD_LOT_BIDS_AND_OFFERS('X');

    private static final ClearPriorOddLotQuotes[] BY_WIRE = new ClearPriorOddLotQuotes[256];

    static {
        for (ClearPriorOddLotQuotes value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClearPriorOddLotQuotes(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ClearPriorOddLotQuotes get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
