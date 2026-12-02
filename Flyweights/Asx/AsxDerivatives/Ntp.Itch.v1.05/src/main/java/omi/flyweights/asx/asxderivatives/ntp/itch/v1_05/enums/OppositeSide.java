package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Type of order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OppositeSide {

    /**
     * Sell Order
     */
    SELL('S'),

    /**
     * Buy Order
     */
    BUY('B');

    private static final OppositeSide[] BY_WIRE = new OppositeSide[256];

    static {
        for (OppositeSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OppositeSide(char wire) {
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
    public static OppositeSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
