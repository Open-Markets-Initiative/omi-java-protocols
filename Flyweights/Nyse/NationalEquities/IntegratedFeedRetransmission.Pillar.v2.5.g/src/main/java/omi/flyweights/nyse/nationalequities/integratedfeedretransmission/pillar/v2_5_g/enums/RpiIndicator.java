package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums;

/**
 * The side(s) where Retail Price Improvement orders (RPI orders) exist.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RpiIndicator {

    /**
     * No Retail Interest Default
     */
    NO_RETAIL_INTEREST_DEFAULT(' '),

    /**
     * Retail Interest On The Bid Side
     */
    RETAIL_INTEREST_ON_THE_BID_SIDE('A'),

    /**
     * Retail Interest On The Offer Side
     */
    RETAIL_INTEREST_ON_THE_OFFER_SIDE('B'),

    /**
     * Retail Interest On The Bid And Offer Sides
     */
    RETAIL_INTEREST_ON_THE_BID_AND_OFFER_SIDES('C');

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
