package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * Trading state reason. Blank if not applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Normal Trading
     */
    NORMAL_TRADING('N'),

    /**
     * Halted Due To Extreme Trade Range
     */
    HALTED_DUE_TO_EXTREME_TRADE_RANGE('H'),

    /**
     * Supervisory
     */
    SUPERVISORY('S');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
