package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * Defines the BuySellIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuySellIndicator {

    /**
     * buy order
     */
    BUY('B'),

    /**
     * sell order
     */
    SELL('S'),

    /**
     * sell short, client affirms ability to borrow securities in good deliverable form for delivery within three business days
     */
    SELL_SHORT('T'),

    /**
     * sell short exempt, client affirms ability to borrow securities in good deliverable form for delivery within three business days
     */
    SELL_SHORT_EXEMPT('E');

    private static final BuySellIndicator[] BY_WIRE = new BuySellIndicator[256];

    static {
        for (BuySellIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuySellIndicator(char wire) {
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
    public static BuySellIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
