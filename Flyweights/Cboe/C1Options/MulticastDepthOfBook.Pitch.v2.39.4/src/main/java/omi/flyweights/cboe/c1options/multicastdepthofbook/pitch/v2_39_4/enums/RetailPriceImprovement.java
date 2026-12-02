package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.enums;

/**
 * Retail price improvement value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailPriceImprovement {

    /**
     * Buy Side RPI
     */
    BUY_SIDE('B'),

    /**
     * Sell Side RPI
     */
    SELL_SIDE('S'),

    /**
     * Buy and Sell RPI
     */
    BUY_AND_SELL('A'),

    /**
     * No RPI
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
