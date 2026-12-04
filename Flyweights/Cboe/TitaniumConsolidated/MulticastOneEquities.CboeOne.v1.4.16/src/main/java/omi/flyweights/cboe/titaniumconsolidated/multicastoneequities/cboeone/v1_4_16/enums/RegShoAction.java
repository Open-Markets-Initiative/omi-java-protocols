package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.enums;

/**
 * 0=No price test in effect 1=Reg SHO price test restriction in effect
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RegShoAction {

    /**
     * No Price Test In Effect
     */
    NO_PRICE_TEST_IN_EFFECT('0'),

    /**
     * Reg Sho Price Test Restriction In Effect
     */
    REG_SHO_PRICE_TEST_RESTRICTION_IN_EFFECT('1');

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
