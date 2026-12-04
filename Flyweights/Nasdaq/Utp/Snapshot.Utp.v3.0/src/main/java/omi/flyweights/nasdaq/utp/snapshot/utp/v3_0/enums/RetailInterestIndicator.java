package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums;

/**
 * Retail Interest Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailInterestIndicator {

    /**
     * Retail Interest Not Applicable
     */
    RETAIL_INTEREST_NOT_APPLICABLE(' '),

    /**
     * Retail Interest On Bid Quote
     */
    RETAIL_INTEREST_ON_BID_QUOTE('A'),

    /**
     * Retail Interest On Ask Quote
     */
    RETAIL_INTEREST_ON_ASK_QUOTE('B'),

    /**
     * Retail Interest On Both Bid And Ask Quote
     */
    RETAIL_INTEREST_ON_BOTH_BID_AND_ASK_QUOTE('C');

    private static final RetailInterestIndicator[] BY_WIRE = new RetailInterestIndicator[256];

    static {
        for (RetailInterestIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetailInterestIndicator(char wire) {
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
    public static RetailInterestIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
