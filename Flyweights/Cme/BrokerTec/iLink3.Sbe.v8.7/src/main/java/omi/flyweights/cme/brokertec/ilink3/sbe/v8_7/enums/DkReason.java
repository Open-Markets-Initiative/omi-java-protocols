package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.enums;

/**
 * Reason for execution rejection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DkReason {

    /**
     * Unknown Security
     */
    UNKNOWN_SECURITY('A'),

    /**
     * Wrong Side
     */
    WRONG_SIDE('B'),

    /**
     * Quantity Exceeds Order
     */
    QUANTITY_EXCEEDS_ORDER('C'),

    /**
     * No Matching Order
     */
    NO_MATCHING_ORDER('D'),

    /**
     * Price Exceeds Limit
     */
    PRICE_EXCEEDS_LIMIT('E'),

    /**
     * Calculation Difference
     */
    CALCULATION_DIFFERENCE('F'),

    /**
     * No Matching Execution Report
     */
    NO_MATCHING_EXECUTION_REPORT('G'),

    /**
     * Other
     */
    OTHER('Z');

    private static final DkReason[] BY_WIRE = new DkReason[256];

    static {
        for (DkReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DkReason(char wire) {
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
    public static DkReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
