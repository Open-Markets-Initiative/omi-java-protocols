package omi.flyweights.nyse.amexequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * The side(s) where Retail Price Improvement orders (RPI orders) exist.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RpiIndicator {

    /**
     * Space means no retail interest (default)
     */
    NO_RETAIL_INTEREST(' '),

    /**
     * Retail interest on the bid side
     */
    INTEREST_ON_BID('A'),

    /**
     * Retail interest on the offer side
     */
    INTEREST_ON_OFFER('B'),

    /**
     * Retail interest on the bid and offer sides
     */
    INTEREST_ON_BID_AND_OFFER('C');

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
