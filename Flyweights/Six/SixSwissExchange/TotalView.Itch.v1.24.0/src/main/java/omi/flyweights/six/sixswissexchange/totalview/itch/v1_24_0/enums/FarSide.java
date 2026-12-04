package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums;

/**
 * Indicates the side of the CLOB/QDM orderbook for Far Price and Far Quantity Remaining
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FarSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Space if Far Quantity Remaining is 0
     */
    NO_FAR_QUANTITY_REMAINING(' ');

    private static final FarSide[] BY_WIRE = new FarSide[256];

    static {
        for (FarSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FarSide(char wire) {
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
    public static FarSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
