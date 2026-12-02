package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Indicates the affect the Quote has on the Limit Up-Limit Down Price Band range.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Bid Price above Upper Limit Price Band – Bid is Non-Executable
     */
    BID_IS_NON_EXECUTABLE('A'),

    /**
     * Offer Price below Lower Limit Price Band - Offer is Non-Executable
     */
    OFFER_IS_NON_EXECUTABLE('B');

    private static final LuldIndicator[] BY_WIRE = new LuldIndicator[256];

    static {
        for (LuldIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldIndicator(char wire) {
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
    public static LuldIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
