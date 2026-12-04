package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums;

/**
 * Indicates if aggressor was a buyer or a seller
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S');

    private static final AggressorSide[] BY_WIRE = new AggressorSide[256];

    static {
        for (AggressorSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AggressorSide(char wire) {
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
    public static AggressorSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
