package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_c.enums;

/**
 * Side of this eQuote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Bid (Buy); “B” = Bought in the execution notifications
     */
    BID('B'),

    /**
     * Ask (Sell)
     */
    ASK('A'),

    /**
     * Not Applicable (Single Side Liquidity Protection Reset Request when Security ID is 0)
     */
    NOT_APPLICABLE('N'),

    /**
     * Sold (execution notifications)
     */
    SOLD('S');

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Side(char wire) {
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
    public static Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
