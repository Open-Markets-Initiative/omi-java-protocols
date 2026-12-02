package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

/**
 * Short Sell Eligible.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSellEligible {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final ShortSellEligible[] BY_WIRE = new ShortSellEligible[256];

    static {
        for (ShortSellEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSellEligible(char wire) {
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
    public static ShortSellEligible get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
