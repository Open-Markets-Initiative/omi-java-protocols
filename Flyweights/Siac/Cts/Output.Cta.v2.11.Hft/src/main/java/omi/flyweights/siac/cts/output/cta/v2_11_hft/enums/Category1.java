package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Settlement Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Category1 {

    /**
     * Regular Settlement
     */
    REGULAR_SETTLEMENT(' '),

    /**
     * Cash Trade Same Day Clearing
     */
    CASH_TRADE_SAME_DAY_CLEARING('C'),

    /**
     * Reserved
     */
    RESERVED('N'),

    /**
     * Seller
     */
    SELLER('R');

    private static final Category1[] BY_WIRE = new Category1[256];

    static {
        for (Category1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Category1(char wire) {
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
    public static Category1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
