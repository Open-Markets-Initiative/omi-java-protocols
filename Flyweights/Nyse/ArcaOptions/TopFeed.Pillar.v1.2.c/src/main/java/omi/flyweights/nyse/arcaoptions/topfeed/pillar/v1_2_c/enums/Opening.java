package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.enums;

/**
 * Reserved for future use
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Opening {

    /**
     * None
     */
    NONE(' '),

    /**
     * Market Center Opening Trade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * Reopening Trade
     */
    REOPENING_TRADE('5');

    private static final Opening[] BY_WIRE = new Opening[256];

    static {
        for (Opening value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Opening(char wire) {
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
    public static Opening get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
