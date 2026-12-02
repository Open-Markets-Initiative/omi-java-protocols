package omi.flyweights.nyse.nyseequities.bbo.xdp.v2_4_g.enums;

/**
 * The side(s) where Retail Price Indication orders (RPI orders) exist.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RpiIndicator {

    /**
     * Space means no Retail Interest (Default)
     */
    NO_RETAIL_INTEREST(' '),

    /**
     * Retail Interest on Bid side
     */
    RETAIL_INTEREST_ON_BID_SIDE('A'),

    /**
     * Retail Interest on Offer side
     */
    RETAIL_INTEREST_ON_OFFER_SIDE('B'),

    /**
     * Retail Interest on the Bid and Offer side
     */
    RETAIL_INTEREST_ON_THE_BID_AND_OFFER_SIDE('C');

    private static final RpiIndicator[] BY_WIRE = new RpiIndicator[256];

    static {
        for (RpiIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RpiIndicator(char wire) {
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
    public static RpiIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
