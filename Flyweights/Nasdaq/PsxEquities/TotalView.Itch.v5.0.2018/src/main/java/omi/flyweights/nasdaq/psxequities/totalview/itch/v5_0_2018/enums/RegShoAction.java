package omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.enums;

/**
 * Denotes the Reg SHO Short Sale Price Test Restriction status for the issue at the time of the message dissemination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RegShoAction {

    /**
     * No price test in place
     */
    NO_PRICE_TEST('0'),

    /**
     * Reg SHO Short Sale Price Test Restriction in effect due to an intra-day price drop in security
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTION('1'),

    /**
     * Reg SHO Short Sale Price Test Restriction remains in effect
     */
    TEST_RESTRICTION_REMAINS('2');

    private static final RegShoAction[] BY_WIRE = new RegShoAction[256];

    static {
        for (RegShoAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RegShoAction(char wire) {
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
    public static RegShoAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
