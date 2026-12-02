package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.enums;

/**
 * The side(s) where Retail Price Improvement orders (RPI orders) exist.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RpiIndicator {

    /**
     * No retail interest
     */
    NO_RETAIL_INTEREST(' '),

    /**
     * Retail interest on the bid side
     */
    RETAIL_INTEREST_ON_THE_BID_SIDE('A'),

    /**
     * Retail interest on the offer side
     */
    RETAIL_INTEREST_ON_THE_OFFER_SIDE('B'),

    /**
     * Retail interest on the bid and offer sides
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
