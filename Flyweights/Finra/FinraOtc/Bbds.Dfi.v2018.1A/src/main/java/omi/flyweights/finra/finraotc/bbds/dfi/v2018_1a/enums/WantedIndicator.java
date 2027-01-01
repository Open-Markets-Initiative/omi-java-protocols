package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The Offer Wanted/Bid Wanted Indicator field indicates a special, unpriced OTCBB quotation from a market participant
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WantedIndicator {

    /**
     * Bid
     */
    BID('B'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE('N'),

    /**
     * Offer
     */
    OFFER('O'),

    /**
     * Bid and Offer
     */
    BID_AND_OFFER('W');

    private static final WantedIndicator[] BY_WIRE = new WantedIndicator[256];

    static {
        for (WantedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WantedIndicator(char wire) {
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
    public static WantedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
