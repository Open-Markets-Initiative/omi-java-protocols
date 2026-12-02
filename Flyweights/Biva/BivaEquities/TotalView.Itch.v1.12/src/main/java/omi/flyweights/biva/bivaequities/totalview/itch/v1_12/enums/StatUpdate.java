package omi.flyweights.biva.bivaequities.totalview.itch.v1_12.enums;

/**
 * Indicates which stats are updated by this trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatUpdate {

    /**
     * All Stats
     */
    ALL_STATS('A'),

    /**
     * Last Traded Price And Volume
     */
    LAST_TRADED_PRICE_AND_VOLUME('V'),

    /**
     * Last Traded Price Only
     */
    LAST_TRADED_PRICE_ONLY('L'),

    /**
     * Volume Only
     */
    VOLUME_ONLY('C'),

    /**
     * None
     */
    NONE('N');

    private static final StatUpdate[] BY_WIRE = new StatUpdate[256];

    static {
        for (StatUpdate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StatUpdate(char wire) {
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
    public static StatUpdate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
