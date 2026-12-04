package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

/**
 * Buy or Sell; blank if reference price update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderVerb {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Blank if reference price update
     */
    REFERENCE_PRICE_UPDATE(' ');

    private static final OrderVerb[] BY_WIRE = new OrderVerb[256];

    static {
        for (OrderVerb value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderVerb(char wire) {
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
    public static OrderVerb get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
