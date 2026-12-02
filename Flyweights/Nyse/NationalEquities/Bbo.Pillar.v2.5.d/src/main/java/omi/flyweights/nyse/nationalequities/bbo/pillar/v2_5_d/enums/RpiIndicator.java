package omi.flyweights.nyse.nationalequities.bbo.pillar.v2_5_d.enums;

/**
 * The side(s) where Retail Price Indication orders (RPI orders) exist. Values correspond to CQS values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RpiIndicator {

    /**
     * No Retail Interest Default
     */
    NO_RETAIL_INTEREST_DEFAULT(' '),

    /**
     * Retail Interest On Bid Side
     */
    RETAIL_INTEREST_ON_BID_SIDE('A'),

    /**
     * Retail Interest On Offer Side
     */
    RETAIL_INTEREST_ON_OFFER_SIDE('B'),

    /**
     * Retail Interest On The Bid And Offer Side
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
