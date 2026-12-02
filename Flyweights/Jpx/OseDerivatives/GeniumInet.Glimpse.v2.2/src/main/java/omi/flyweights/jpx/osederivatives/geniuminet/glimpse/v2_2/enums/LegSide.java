package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums;

/**
 * The buy or sell side of Leg is set
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSide {

    /**
     * Buy If On Buy Side Sell If On Sell Side
     */
    BUY_IF_ON_BUY_SIDE_SELL_IF_ON_SELL_SIDE('B'),

    /**
     * Sell If On Buy Side Buy If On Sell Side
     */
    SELL_IF_ON_BUY_SIDE_BUY_IF_ON_SELL_SIDE('C');

    private static final LegSide[] BY_WIRE = new LegSide[256];

    static {
        for (LegSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSide(char wire) {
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
    public static LegSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
