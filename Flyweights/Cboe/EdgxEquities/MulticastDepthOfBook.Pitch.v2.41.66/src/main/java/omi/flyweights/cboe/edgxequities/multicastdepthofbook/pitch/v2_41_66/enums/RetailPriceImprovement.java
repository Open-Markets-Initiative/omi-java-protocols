package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_66.enums;

/**
 * B = Buy Side RPI, S = Sell Side RPI, A = Buy &amp; Sell RPI, N = No RPI.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailPriceImprovement {

    /**
     * Buy Side Rpi
     */
    BUY_SIDE_RPI('B'),

    /**
     * Sell Side Rpi
     */
    SELL_SIDE_RPI('S'),

    /**
     * Buy And Sell Rpi
     */
    BUY_AND_SELL_RPI('A'),

    /**
     * No Rpi
     */
    NO_RPI('N');

    private static final RetailPriceImprovement[] BY_WIRE = new RetailPriceImprovement[256];

    static {
        for (RetailPriceImprovement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetailPriceImprovement(char wire) {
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
    public static RetailPriceImprovement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
