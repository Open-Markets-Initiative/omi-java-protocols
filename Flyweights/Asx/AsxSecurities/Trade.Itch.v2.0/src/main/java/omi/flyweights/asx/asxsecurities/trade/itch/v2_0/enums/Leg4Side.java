package omi.flyweights.asx.asxsecurities.trade.itch.v2_0.enums;

/**
 * Leg 4, Side value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Leg4Side {

    /**
     * Buy leg
     */
    BUY_LEG('B'),

    /**
     * Sell leg
     */
    SELL_LEG('C'),

    /**
     * No leg 4 present
     */
    NOT_DEFINED('?');

    private static final Leg4Side[] BY_WIRE = new Leg4Side[256];

    static {
        for (Leg4Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Leg4Side(char wire) {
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
    public static Leg4Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
