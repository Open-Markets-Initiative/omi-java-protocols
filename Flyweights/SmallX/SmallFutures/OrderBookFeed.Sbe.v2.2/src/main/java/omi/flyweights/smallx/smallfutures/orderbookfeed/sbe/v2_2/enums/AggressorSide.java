package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Trade aggressor side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * No aggressor
     */
    NO_AGGRESSOR('N'),

    /**
     * Buy side is a trade aggressor
     */
    BUY('B'),

    /**
     * Sell side is a trade aggressor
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
