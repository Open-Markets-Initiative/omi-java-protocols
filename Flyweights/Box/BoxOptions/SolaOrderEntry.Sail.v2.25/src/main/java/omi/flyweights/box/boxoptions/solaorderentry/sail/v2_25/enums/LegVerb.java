package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Identifies an order/quote side B: Buy S: Sell
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegVerb {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S');

    private static final LegVerb[] BY_WIRE = new LegVerb[256];

    static {
        for (LegVerb value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegVerb(char wire) {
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
    public static LegVerb get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
